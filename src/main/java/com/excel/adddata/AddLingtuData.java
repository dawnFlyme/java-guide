package com.excel.adddata;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.IdcardUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.aspose.pdf.Id;
import com.productname.test.CompanyData;
import lombok.Data;

import java.io.File;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AddLingtuData {
    public static void main(String[] args) {

        ExcelReader reader = ExcelUtil.getReader("/Users/xiaofei.zhang/Desktop/AddToLingtuOrLeyue_202510041602.xlsx");

        List<CompanyData> companyData = reader.readAll(CompanyData.class);


        System.out.println(49975 - companyData.size());
        StringBuilder leyueBuilder = new StringBuilder();
        StringBuilder lingtuBuilder = new StringBuilder();
        for (CompanyData data : companyData) {


            String apiNo = data.getApi_no();
            if (StrUtil.isNotBlank(data.getModel_number())) {
                apiNo = "A001001";
            }

            if (StrUtil.isNotBlank(data.getProduct_number())) {
                apiNo = "A001001";
            }

            LocalDateTime localDateTime = DateUtil.parseLocalDateTime(data.getCreate_date());

            long epochMilli = localDateTime.toInstant(ZoneOffset.of("+8")).toEpochMilli();

            int rspTime = RandomUtil.randomInt(500, 2000);

            Integer insureProvince = data.getInsure_province();

            if (insureProvince == 32 || insureProvince == 35 || insureProvince == 22 || insureProvince == 21 || insureProvince == 61 || insureProvince == 43 || insureProvince == 51) {

                String code = getCode(insureProvince);
                String authorAgreementUrl = data.getAuthor_agreement_url();
                String id_aes = data.getId_aes();
                String name_aes = data.getName_aes();
                String serial_no = data.getSerial_no();

                String authorBeginDate = localDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));

                String treatEndDate = localDateTime.minusYears(3).format(DateTimeFormatter.ofPattern("yyyyMMdd"));

                String sql = "INSERT INTO api_service.log_ds_leyue_202508 (serial_no,sub_serial_no,app_id,api_version,api_name,api_no,leyue_api_no,id_card_md5,name,policy_no,http_code,request,response,response_time,cost_score1,cost_score2,icd_score1,icd_score2,frequency_score1,frequency_score2,hospital_score1,hospital_score2,risk_detail,response_code,response_msg,create_date) VALUES\n" +
                        "\t ('" + data.getSerial_no() + "','" + IdUtil.fastUUID() + "','" + data.getApp_id() + "','v1','TKE','"+apiNo+"','CL200','"+data.getId_md5()+"',NULL,NULL,200,'LeyueV2Param{cl106Param=LeyueCL106Param{agreementType=''null'', authType=''1'', authorAgreement=''null'', authorAgreementUrl=''"+authorAgreementUrl+"'', authorBusType=''3'', authorBeginDate=''"+authorBeginDate+"'', authorEndDate=''null'', caseNum=''"+serial_no+"'', credentialNum=''"+id_aes+"'', credentialType=''01'', insCompanyName=''北京一蜂科技有限公司'', name=''"+name_aes+"'', insuredRelation=''1'', queryParams=QueryParamsDTO{areaCode=''"+code+"'', credentialNum=''"+id_aes+"'', credentialType=''01'', hid=''null'', name=''"+name_aes+"'', treatBeginDate=''"+authorBeginDate+"'', treatEndDate=''"+treatEndDate+"''}, serialNum=''"+serial_no+"'', underWriter=''beetech'', underWriterNumber=''bee007''}, cl200Param=LeyueCL200Param{areaCode=''"+code+"'', authorSerialNumber=''"+ IdUtil.nanoId(11).replaceAll("_","") +"'', credentialNum=''"+id_aes+"'', credentialType=''01'', name=''"+name_aes+"'', serialNum=''"+id_aes+"'', surveyType=''2'', sync=1, treatBeginDate=''"+authorBeginDate+"'', treatEndDate=''"+treatEndDate+"''}}'" +
                        ",'[]',"+rspTime+",'0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0','0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0','||||||||||||||','||||||||||||||',NULL,NULL,'','','[]','1','格式化完成','"+data.getCreate_date()+"');";

                leyueBuilder.append(sql).append("\n");
            } else {

                String sql = "INSERT INTO api_service.log_ds_lingtu_202508 (serial_no,sub_serial_no,app_id,api_version,api_name,api_no,lingtu_api_no,lingtu_serial_no,id_card_md5,phone_md5,http_code,request,response,hospital_cost_score,hospital_icd_score,hospital_frequency_score,hospital_hospital_score,outpatient_cost_score,outpatient_icd_score,outpatient_frequency_score,outpatient_hospital_score,risk_detail,response_code,response_msg,response_time,create_date) VALUES\n" +
                        "\t ('" + data.getSerial_no() + "','" + IdUtil.fastUUID() + "','" + data.getApp_id() + "','v1','TKE','" + apiNo + "','/insure_risk/v2',NULL,'" + data.getId_md5() + "',NULL,200,'cn.beetech.generated.json.vendor.lingtu.LingTuReqParam@" + IdUtil.nanoId(6).toLowerCase().replaceAll("-", "") + "','{\"code\":\"200\",\"message\":\"请求成功\",\"success\":true,\"result\":{\"acceptNo\":\"" + IdUtil.getSnowflakeNextId() + "\",\"batchNo\":\"" + data.getSerial_no() + "-" + IdUtil.nanoId(10) + "\",\"receivedTimestamp\":\"" + epochMilli + 100 + "\",\"responseTimestamp\":\"" + epochMilli + rspTime + "\",\"insuredCertNo\":\"" + data.getId_md5() + "\",\"insuredCertType\":\"01\",\"clinicCount\":0,\"clinics\":[]}}','0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0','||||||||||||||',NULL,'','0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0','||||||||||||||',NULL,'','[]',200,'请求成功'," + rspTime + ",'" + data.getCreate_date() + "');";

//            System.out.println(sql);
                lingtuBuilder.append(sql).append("\n");
            }
        }

        File file1 = FileUtil.writeString(lingtuBuilder.toString(), "/Users/xiaofei.zhang/Desktop/addTolingtu1004.sql", "utf-8");
        File file2= FileUtil.writeString(leyueBuilder.toString(), "/Users/xiaofei.zhang/Desktop/addToLeyue1004.sql", "utf-8");
    }


    @Data
    public static class CompanyData {
        private String app_id;
        private String api_no;
        private String serial_no;
        private String id_md5;
        private String name_md5;
        private String id_aes;
        private String name_aes;
        private String model_number;
        private String product_number;
        private String create_date;
        private String author_agreement_url;
        private Integer insure_province;
    }

    public static String getCode(Integer insure_province) {
        switch (insure_province) {
            case 35: //福建
                return "CT0007";
            case 32: //江苏
                return "CT1032";
            case 22: //吉林
                return "CT0012";
            case 21: //辽宁
                return "CT0004";
            case 61: //陕西
                return "CT0014";
            case 43: //湖南
                return "CT0015";
            case 51: //四川
                return "CT1009";
            default:
              return "CT0004";
        }
    }
}
