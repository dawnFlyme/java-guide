//package com.taiping;
//
//import cn.hutool.core.lang.Validator;
//import cn.hutool.core.util.StrUtil;
//import cn.hutool.poi.excel.ExcelReader;
//import cn.hutool.poi.excel.ExcelUtil;
//import cn.hutool.poi.excel.ExcelWriter;
//import com.google.common.collect.Lists;
//import com.util.JacksonUtil;
//import javafx.util.Pair;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Slf4j
//public class TaiPingLifeV2 {
//
//    public static void main(String[] args) {
//
//
//        final ExcelReader reader = ExcelUtil.getReader("C:\\Users\\xiaof\\Desktop\\unmatch_data.xlsx");
//
//        ExcelWriter excelWriter = ExcelUtil.getWriter("C:\\Users\\xiaof\\Desktop\\unmatch_data0712.xlsx");
//
//        final List<Info> info = reader.readAll(Info.class);
//
//
//        List<TkeRiskInfoV2> newRiskInfoAll = new ArrayList<>();
//
//        for (Info inf : info) {
//            final String dsInput = inf.getDsInput();
//
//            final Map map = JacksonUtil.parseObject(dsInput, Map.class);
//
//            final List<TkeRiskInfo> riskInfo = MedexDetailUtil.buildMedexInfo(map);
//            System.out.println("++++++++++++++++++++++");
//            System.out.println(riskInfo);
//
//            //清空原始记录,按转化后的数据为主
//            //将数据平铺
//            final List<TkeRiskInfo> riskInfos = dealMedicalData(riskInfo);
//
//            //将疾病以及icdCode 按v2版本规则转为太平寿码表数据
//            final List<TkeRiskInfoV2> newRiskInfo = buildTkeRiskInfos(inf,riskInfos, "v2");
//            //判断映射完之后的结果有没有命中高风险名单
//            final List<String> icdList = newRiskInfo.stream().map(TkeRiskInfoV2::getConvertDiagnosticCode).filter(StrUtil::isNotBlank).collect(Collectors.toList());
//            if (icdList.stream().anyMatch(j -> TaiPingRejectIcdConfig.rejectIcdList.stream().anyMatch(j::contains))) {
//                newRiskInfoAll.addAll(newRiskInfo);
//            } else {
//                //按之前规则mapping一次
//                final List<TkeRiskInfoV2> newRiskInfoV1 = buildTkeRiskInfos(inf, riskInfos, "v1");
//                final List<String> icdListV1 = newRiskInfoV1.stream().map(TkeRiskInfoV2::getConvertDiagnosticCode).filter(StrUtil::isNotBlank).collect(Collectors.toList());
//                if (icdListV1.stream().anyMatch(j -> TaiPingRejectIcdConfig.rejectIcdList.stream().anyMatch(j::contains))) {
//                    newRiskInfoAll.addAll(newRiskInfoV1);
//                } else {
//                    newRiskInfoAll.addAll(newRiskInfo);
//                }
//            }
//        }
//
//        excelWriter.write(newRiskInfoAll);
//        excelWriter.close();
//
//    }
//
//
//    public static class Info {
//        private String flowId;
//        private String nameMd5;
//        private String dsInput;
//
//
//        public String getFlowId() {
//            return flowId;
//        }
//
//        public void setFlowId(String flowId) {
//            this.flowId = flowId;
//        }
//
//        public String getNameMd5() {
//            return nameMd5;
//        }
//
//        public void setNameMd5(String nameMd5) {
//            this.nameMd5 = nameMd5;
//        }
//
//        public String getDsInput() {
//            return dsInput;
//        }
//
//        public void setDsInput(String dsInput) {
//            this.dsInput = dsInput;
//        }
//    }
//
//    private static List<TkeRiskInfoV2> buildTkeRiskInfos(Info inf, List<TkeRiskInfo> riskInfos, String version) {
//        List<TkeRiskInfoV2> newRiskInfo = riskInfos.parallelStream().map(k -> {
//            TkeRiskInfoV2 tkeRiskInfo = new TkeRiskInfoV2();
//
//            tkeRiskInfo.setFlowId(inf.getFlowId());
//            tkeRiskInfo.setNameMd5(inf.getNameMd5().toUpperCase());
//
//            tkeRiskInfo.setClinicDate(k.getClinicDate());
//            tkeRiskInfo.setDischDate(k.getDischDate());
//            tkeRiskInfo.setMedicalType(k.getMedicalType());
//            tkeRiskInfo.setHospitalName(k.getHospitalName());
//            tkeRiskInfo.setCost(k.getCost());
//            final String diagnosticName = k.getDiagnosticName();
//            final String diagnosticCode = k.getDiagnosticCode();
//            tkeRiskInfo.setDiagnosticCode(diagnosticCode);
//            tkeRiskInfo.setDiagnosticName(diagnosticName);
//
//            Pair<String, String> icdPair = "v2".equals(version) ? convertToTaiPingCodeV2(diagnosticCode, diagnosticName) : convertToTaiPingCode(diagnosticCode, diagnosticName);
//
//            tkeRiskInfo.setConvertDiagnosticCode(icdPair.getKey());
//            tkeRiskInfo.setConvertDiagnosticName(icdPair.getValue());
//
//            return tkeRiskInfo;
//        }).collect(Collectors.toList());
//        newRiskInfo.removeIf(k -> StringUtils.isBlank(k.getConvertDiagnosticName()) && StringUtils.isBlank(k.getConvertDiagnosticName()));
//        newRiskInfo = newRiskInfo.stream().distinct().collect(Collectors.toList());
//        return newRiskInfo;
//    }
//
//
//    private static List<TkeRiskInfo> dealMedicalData(List<TkeRiskInfo> riskInfo) {
//        //移除诊断名称或者诊断编码为空的情况
//        riskInfo.removeIf(k -> StringUtils.isBlank(k.getDiagnosticName()) && StringUtils.isBlank(k.getDiagnosticCode()));
//
//        final List<String> specialIcds = Lists.newArrayList("+", "-", "*", "***");
//        final List<String> specialNames = Lists.newArrayList("未知", "未填写", "无", "未填");
//
//
//        /**
//         * 1、icd 空，名称空：【过滤】
//         * 2、icd 空，名称有：【a）名称近似匹配，返回近似匹配到的名称及icd；b）如果没有匹配到的，icd取值为000000，名字为原文】
//         * 3、icd有，名称空：【a）icd去匹配，返回icd匹配的名称；b）icd匹配不上的，icd返回000000】
//         * 4、icd有，名称有：【a）icd去匹配，返回icd匹配的名称；b）icd匹配不上的，名称近似匹配，返回近似匹配到的名称及icd；c ）icd和名称皆匹配不上的，icd为000000，名称按原文】
//         */
//
//        List<TkeRiskInfo> newRiskInfo = new ArrayList<>();
//        riskInfo.forEach(k -> {
//            final String[] codeArray = StrUtil.isNotBlank(k.getDiagnosticCode()) ? k.getDiagnosticCode().split("/") : new String[]{};
//            final String[] nameArray = StrUtil.isNotBlank(k.getDiagnosticName()) ? k.getDiagnosticName().split("/") : new String[]{};
//            final int nameCount = nameArray.length;
//            final int codeCount = codeArray.length;
//            int forCount = Math.max(nameCount, codeCount);
//            for (int i = 0; i < forCount; i++) {
//                final String icd = i < codeCount ? codeArray[i] : "";
//                final String name = i < nameCount ? nameArray[i] : "";
//                TkeRiskInfo tkeRiskInfo = new TkeRiskInfo();
//                tkeRiskInfo.setMedicalType(k.getMedicalType());
//                tkeRiskInfo.setClinicDate(k.getClinicDate());
//                tkeRiskInfo.setDischDate(k.getDischDate());
//                tkeRiskInfo.setDiagnosticName(name);
//                tkeRiskInfo.setDiagnosticCode(icd);
//                tkeRiskInfo.setHospitalName(k.getHospitalName());
//                tkeRiskInfo.setCost(k.getCost());
//                newRiskInfo.add(tkeRiskInfo);
//            }
//        });
//
//        List<TkeRiskInfo> finalRiskInfo = newRiskInfo.stream().peek(k -> {
//            if (Validator.isNumber(k.getDiagnosticCode()) || Validator.isChinese(k.getDiagnosticCode()) || specialIcds.contains(k.getDiagnosticCode())) {
//                k.setDiagnosticCode("");
//            }
//            if (!Validator.hasChinese(k.getDiagnosticName()) || specialNames.contains(k.getDiagnosticName())) {
//                k.setDiagnosticName("");
//            }
//        }).distinct().collect(Collectors.toList());
//        finalRiskInfo.removeIf(k -> StringUtils.isBlank(k.getDiagnosticName()) && StringUtils.isBlank(k.getDiagnosticCode()));
//        finalRiskInfo = finalRiskInfo.stream().distinct().collect(Collectors.toList());
//        return finalRiskInfo;
//    }
//
//    /**
//     * @param diagnosticCode
//     * @param diagnosticName
//     * @return {@code Pair<String, String>}
//     */
//    private static Pair<String, String> convertToTaiPingCode(String diagnosticCode, String diagnosticName) {
//        try {
//            //根据icd code匹配
//            String diaCode = StringUtils.isBlank(diagnosticCode) ? "000000" : diagnosticCode;
//            //ICD匹配
//            final String cateName = TaiPingLifeMapping.getDiseaseIcdMap().getOrDefault(diaCode, null);
//            if (cateName != null) {
//                return new Pair<>(diaCode, cateName);
//            } else if (StringUtils.isNotBlank(diagnosticName)) {
//                //根据icd name 进行模糊匹配
//                final Pair<String, String> pair = findMostSimilarKeyVal(diagnosticName);
//                return new Pair<>(pair.getKey(), pair.getValue());
//            } else {
//                return new Pair<>("", "");
//            }
//        } catch (Exception e) {
//
//        }
//        return new Pair<>(diagnosticCode, diagnosticName);
//    }
//
//    /**
//     * @param diagnosticCode
//     * @param diagnosticName
//     * @return {@code Pair<String, String>}
//     * 增加了前置规则
//     * 数据源ICD取前三位匹配	数据源ICD前三位+数据源疾病名
//     * 疾病名称匹配	太平ICD+数据源疾病名
//     * 太平疾病名的文字全部出现在数据源中	太平ICD+数据源疾病名
//     */
//    private static Pair<String, String> convertToTaiPingCodeV2(String diagnosticCode, String diagnosticName) {
//        try {
//            //根据icd code匹配
//            String diaCode = StringUtils.isBlank(diagnosticCode) ? "000000" : diagnosticCode;
//            //ICD匹配
//            final String cateName = TaiPingLifeMapping.getDiseaseIcdMap().getOrDefault(diaCode, null);
//            if (cateName != null) {
//                return new Pair<>(diaCode, cateName);
//            } else {
//                //ICD取前三位匹配
//                final String icdCode = diaCode.length() > 3 ? diaCode.substring(0, 3) : diaCode;
//                final String icdName = TaiPingLifeMapping.getDiseaseIcdMap().getOrDefault(icdCode, null);
//                if (icdName != null) {
//                    return new Pair<>(icdCode, icdName);
//                }
//            }
//            if (StringUtils.isNotBlank(diagnosticName)) {
//                //太平疾病名的文字全部出现在数据源中
//                final Pair<String, String> nameContainsKeyVal = findNameContainsKeyVal(diagnosticName);
//                if (nameContainsKeyVal != null) {
//                    return nameContainsKeyVal;
//                }
//                //根据icd name 进行模糊匹配
//                final Pair<String, String> pair = findMostSimilarKeyVal(diagnosticName);
//                return new Pair<>(pair.getKey(), pair.getValue());
//            } else {
//                return new Pair<>("", "");
//            }
//        } catch (Exception e) {
//             e.printStackTrace();
//        }
//        return new Pair<>(diagnosticCode, diagnosticName);
//    }
//
//
//    private static Pair<String, String> findMostSimilarKeyVal(String name) {
//        double maxSimilarity = 0.8;
//        String mostSimilarCode = null;
//        String mostSimilarName = null;
//        //获取最相似的value
//        for (Map.Entry<String, String> entry : TaiPingLifeMapping.getDiseaseIcdMap().entrySet()) {
//            String key = entry.getKey();
//            String value = entry.getValue();
//            // 处理key和value
//            double similarity = StrUtil.similar(name, value);
//            if (similarity >= maxSimilarity) {
//                maxSimilarity = similarity;
//                mostSimilarCode = key;
//                mostSimilarName = value;
//            }
//        }
//        if (mostSimilarCode != null) {
//            return new Pair<>(mostSimilarCode, mostSimilarName);
//
//        } else {
//            return new Pair<>("000000", name);
//        }
//    }
//
//
//    private static Pair<String, String> findNameContainsKeyVal(String name) {
//        String icdCode = null;
//        String icdName = null;
//        //获取最相似的value
//        for (Map.Entry<String, String> entry : TaiPingLifeMapping.getDiseaseIcdMap().entrySet()) {
//            String key = entry.getKey();
//            String value = entry.getValue();
//            // 处理key和value
//            if (name.contains(value)) {
//                icdCode = key;
//                icdName = value;
//                break;
//            }
//        }
//        if (icdCode != null) {
//            return new Pair<>(icdCode, icdName);
//
//        } else {
//            return null;
//        }
//    }
//
//
//}
