package com.aviator;

import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.datasource.DsUnifiedDetail;
import com.datasource.util.IcdCodeToName;
import com.datasource.util.IcdNameUtils;
import com.encrypt.AesDemoUtil;
import com.taiping.MedexDetailUtil;
import com.util.JacksonUtil;
import lombok.Data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HaslTest {
    public static void main(String[] args) {

        String path = "/Users/xiaofei.zhang/Downloads/恒安防癌医疗明细清单.xlsx";

        ExcelReader reader = ExcelUtil.getReader(path);

        List<Entity> list = reader.readAll(Entity.class);

        String aeskey = "aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo";


        List<Entity> all = new ArrayList<>();

        for (Entity entity : list) {

            String dsParamInput = entity.getDs_param_input();

             try {
                Map<String, Map<String, Object>>  outputMapScore = JacksonUtil.parseObject(dsParamInput,Map.class);

                 Map<String, Map<String, Object>> flatMedexRuleParam = MedexDetailUtil.flatMedexRuleParam(outputMapScore);

                 Map<String, Object> medicalSummary = flatMedexRuleParam.get("medicalSummary");

                 Object dsDetail = medicalSummary.get("DsDetail");

                 List<DsUnifiedDetail> dsUnifiedDetails = JacksonUtil.parseList(dsDetail, DsUnifiedDetail.class);

                 dsUnifiedDetails = dsUnifiedDetails.stream().sorted((o1, o2) -> o2.getClinicDate().compareTo(o1.getClinicDate())).collect(Collectors.toList());
                 for (DsUnifiedDetail dsUnifiedDetail : dsUnifiedDetails) {
                     Entity entity1 = new Entity();
                     entity1.setCompany_name(entity.getCompany_name());
                     entity1.setId_md5(entity.getId_md5());
                     entity1.setName_md5(entity.getName_md5());
                     entity1.setName(AesDemoUtil.decrypt(entity.getName_aes(),aeskey));
                     entity1.setIdCard(AesDemoUtil.decrypt(entity.getId_aes(),aeskey));
                     entity1.setClinicDate(dsUnifiedDetail.getClinicDate());
                     entity1.setDischDate(dsUnifiedDetail.getDischDate());
                     entity1.setMedicalType(dsUnifiedDetail.getMedicalType());

                     entity1.setDiagnosticName(dsUnifiedDetail.getDiagnosticName());
                     entity1.setDiagnosticCode(dsUnifiedDetail.getDiagnosticCode());

                     if (StrUtil.isBlank(dsUnifiedDetail.getDiagnosticName()) && StrUtil.isNotBlank(dsUnifiedDetail.getDiagnosticScore())){
                         String collect = Arrays.stream(dsUnifiedDetail.getDiagnosticScore().split("/")).
                                 map(IcdNameUtils::getIcdNameByScore).collect(Collectors.joining("/"));
                         entity1.setDiagnosticName(collect);
                     }

                     entity1.setHospitalName(dsUnifiedDetail.getHospitalName());
                     entity1.setDepartment(dsUnifiedDetail.getDepartment());
                     entity1.setCost(dsUnifiedDetail.getCost());
                     all.add(entity1);
                 }
             } catch (Exception e) {
                System.err.println("Exception");
                System.err.println(dsParamInput);
                break;
            }
        }

        System.out.println( all.size());
        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/Downloads/恒安防癌医疗明细清单_new.xlsx");
        writer.write(all);
        writer.close();
        System.out.println("over");

    }

    @Data
    public static class Entity {
        /**
         *company_name	id_md5	name_md5	id_aes	name_aes	score_info	ds_param_input
         */
        private String company_name;
        private String id_md5;
        private String name_md5;
        private String id_aes;
        private String name_aes;
        private String score_info;
        private String ds_param_input;

        private String name;
        private String idCard;

        /**
         * 就诊日期
         */
        private String clinicDate;

        /**
         * 出院日期 住院才有
         */
        private String dischDate;

        /**
         * 医疗类型 门诊/住院
         */
        private String medicalType;

        /**
         * 诊断名称 多个用 / 隔开
         */
        private String diagnosticName;

        /**
         * 诊断编码 多个用 / 隔开
         */
        private String diagnosticCode;


        /**
         * 医院名称
         */
        private String hospitalName;


        private String department;


        /**
         * 花费
         */
        private Double cost;
    }
}
