package com.aviator.V007001;

import cn.hutool.core.io.FileUtil;
import com.aviator.V003002.TkeScoreInfo;
import com.aviator.expression.AviatorInit;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class GroupV007001_Test {
    public static void main(String[] args) {


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V007001/apa_group_v006001_v2.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

//        String syr = "{\"lingtu_v2\":{\"DsDetail\":[{\"cost\":5888.34,\"dischDate\":\"2022-09-12\",\"clinicDate\":\"2022-09-04\",\"medicalType\":\"住院\",\"hospitalName\":\"鄂州市中心医院\",\"diagnosticCode\":\"O36.303/O36.303\",\"diagnosticName\":\"慢性胎心型胎儿宫内窘迫/慢性胎心型胎儿宫内窘迫\",\"diagnosticScore\":\"38.032/38.032\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2024-05-09\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":2328.58,\"dischDate\":\"2024-08-30\",\"clinicDate\":\"2024-08-25\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-22\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":337.68,\"dischDate\":\"\",\"clinicDate\":\"2024-05-21\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":255.72,\"dischDate\":\"\",\"clinicDate\":\"2024-03-26\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":2.38,\"dischDate\":\"\",\"clinicDate\":\"2023-12-01\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":4.5,\"dischDate\":\"\",\"clinicDate\":\"2023-12-04\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-13\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":31.38,\"dischDate\":\"\",\"clinicDate\":\"2024-07-16\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-08\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-12-29\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":250.71,\"dischDate\":\"\",\"clinicDate\":\"2024-01-09\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":27458.71,\"dischDate\":\"2024-08-14\",\"clinicDate\":\"2024-08-04\",\"medicalType\":\"住院\",\"hospitalName\":\"武汉大学中南医院\"}],\"hospitalIcdScore\":\"39|41|45||||||38.032/38.032|38.032/38.032\",\"hospitalCostScore\":\"\",\"outpatientIcdScore\":\"|||||||||\",\"outpatientCostScore\":\"3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45\",\"hospitalHospitalScore\":\"武汉大学中南医院/鄂州市中心医院\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/2/2\",\"outpatientHospitalScore\":\"武汉大学中南医院/鄂州市中心医院\",\"outpatientFrequencyScore\":\"12/12/12/12/12/12/12/12/12/12\"},\"bairong_v2\":{\"cpusereva_insA1\":\"36\",\"cpusereva_insA2\":\"25\",\"cpusereva_insA3\":\"0.00\",\"cpusereva_insA4\":\"0.00\",\"cpusereva_insA5\":\"7266\",\"cpusereva_insA6\":\"121\",\"cpusereva_insA7\":\"0\",\"cpusereva_insA8\":\"0\",\"cpusereva_insA9\":\"144\",\"id_check_result\":\"1\",\"cpusereva_insA10\":\"0\",\"cpusereva_insA11\":\"178084020\",\"cpusereva_insA12\":\"\",\"cpusereva_insA13\":\"74\",\"cpusereva_insA14\":\"4356\",\"cpusereva_insA15\":\"9.00\",\"cpusereva_insA16\":\"9\",\"cpusereva_insA17\":\"4\",\"cpusereva_insA18\":\"16\",\"cpusereva_insA19\":\"36\",\"cpusereva_insA20\":\"36\",\"cpusereva_insA21\":\"25\",\"bfscoreintegrated\":\"0\",\"Flag_custportrait_fz\":\"1\"}}";



        String syr ="{\"brcorp_BizOpException\":{\"exceptionFlag\":\"0\"},\"brcorp_BizAdminPenaltySea\":{\"adminPenaltyFlag\":\"1\"},\"brcorp_BizTaxExceptionHc\":{\"taxExceptionHcFlag\":\"1\",\"taxExceptionHcList\":[{\"Status\":\"正常\",\"Department\":\"国家税务总局常州市武进区税务局\",\"RelieveDate\":\"\",\"CognizanceDate\":\"\",\"PubDate\":\"\",\"EntName\":\"常州市鼎嘉建筑工程有限公司\",\"Code\":\"91320412MAD68P2D7N\",\"Province\":\"江苏\"}]},\"brcorp_BizSeriousViolation\":{\"violationFlag\":\"0\"},\"brcorp_BizBaseInfo\":{\"OperId\":\"pe9mkyr05pl3lbbjre9vsklbpphbe35mss\",\"CreditCode\":\"91320412MAD68P2D7N\",\"PersonScope\":\"\",\"EconKind\":\"有限责任公司（自然人投资或控股）\",\"Address\":\"江苏省常州市武进区洛阳镇阳光路132号\",\"UpdatedDate\":\"2025-08-13 23:10:34\",\"Name\":\"常州市鼎嘉建筑工程有限公司\",\"Industry\":{\"Industry\":\"建筑业\",\"SubIndustryCode\":\"47\",\"IndustryCode\":\"E\",\"MiddleCategory\":\"\",\"SmallCategoryCode\":\"\",\"SmallCategory\":\"\",\"SubIndustry\":\"房屋建筑业\",\"MiddleCategoryCode\":\"\"},\"StartDate\":\"2023-11-22 00:00:00\",\"DesignatedRepresentativeList\":[],\"ChangeRecords\":[],\"ContactInfo\":{\"Email\":\"\",\"PhoneNumber\":\"18094421168\"},\"CheckDate\":\"2023-11-22 00:00:00\",\"Status\":\"存续（在营、开业、在册）\",\"QccCode\":\"QCNUEVB83Y\",\"Branches\":[],\"OrgNo\":\"MAD68P2D-7\",\"OriginalName\":[],\"Province\":\"JS\",\"TermStart\":\"2023-11-22 00:00:00\",\"InsuredCount\":\"0\",\"KeyNo\":\"bsrrkyp95lmmhmijh5lrbmmaipr55jmvkm\",\"Area\":{\"City\":\"常州市\",\"County\":\"武进区\",\"Province\":\"江苏省\"},\"IXCode\":\"\",\"AreaCode\":\"320412\",\"EnglishName\":\"Changzhou Dingjia Construction Engineering Co., Ltd.\",\"RegistCapi\":\"218万元\",\"BelongOrg\":\"常州市武进区行政审批局\",\"EconKindCodeList\":[\"10\"],\"PaidUpCapitalUnit\":\"万\",\"Employees\":[{\"KeyNo\":\"pe9mkyr05pl3lbbjre9vsklbpphbe35mss\",\"Job\":\"执行董事\",\"Name\":\"刘广军\"},{\"KeyNo\":\"pves9y309e55s3ljrkmsplr9eahb5lha5l\",\"Job\":\"监事\",\"Name\":\"杨树卫\"}],\"StockType\":\"\",\"TagList\":[{\"Type\":\"505\",\"Name\":\"小微企业\"}],\"PaidUpCapital\":\"218\",\"No\":\"320483001183999\",\"OperName\":\"刘广军\",\"PaidUpCapitalCCY\":\"CNY\",\"EntType\":\"0\",\"RecCap\":\"218万元\",\"RegisteredCapitalCCY\":\"CNY\",\"ARContactList\":[{\"ContactNo\":\"18094421168\",\"Address\":\"江苏省常州市武进区洛阳镇阳光路132号\",\"EmailAddress\":\"\"}],\"EndDate\":\"\",\"TeamEnd\":\"\",\"RegisteredCapital\":\"218\",\"RegisteredCapitalUnit\":\"万\",\"Partners\":[{\"PaidUpCapitalCCY\":\"CNY\",\"StockName\":\"刘广军\",\"SubscribedCapital\":\"68\",\"PaidUpCapitalUnit\":\"万\",\"StockPercent\":\"31.1927%\",\"FinalBenefitPercent\":\"31.1927%\",\"TagsList\":[\"实际控制人\",\"最终受益人\",\"大股东\"],\"SubscribedCapitalUnit\":\"万\",\"ShouldCapi\":\"68\",\"InvestType\":\"\",\"KeyNo\":\"pe9mkyr05pl3lbbjre9vsklbpphbe35mss\",\"ShoudDate\":\"2053-12-31\",\"Area\":\"\",\"CapiDate\":\"\",\"StockType\":\"自然人股东\",\"SubscribedCapitalCCY\":\"CNY\",\"RealCapi\":\"68\",\"InvestName\":\"\",\"PaidUpCapital\":\"68\"},{\"PaidUpCapitalCCY\":\"CNY\",\"StockName\":\"杨树卫\",\"SubscribedCapital\":\"50\",\"PaidUpCapitalUnit\":\"万\",\"StockPercent\":\"22.9358%\",\"FinalBenefitPercent\":\"22.9358%\",\"TagsList\":[],\"SubscribedCapitalUnit\":\"万\",\"ShouldCapi\":\"50\",\"InvestType\":\"\",\"KeyNo\":\"pves9y309e55s3ljrkmsplr9eahb5lha5l\",\"ShoudDate\":\"2053-12-31\",\"Area\":\"\",\"CapiDate\":\"\",\"StockType\":\"自然人股东\",\"SubscribedCapitalCCY\":\"CNY\",\"RealCapi\":\"50\",\"InvestName\":\"\",\"PaidUpCapital\":\"50\"},{\"PaidUpCapitalCCY\":\"CNY\",\"StockName\":\"龙华\",\"SubscribedCapital\":\"50\",\"PaidUpCapitalUnit\":\"万\",\"StockPercent\":\"22.9358%\",\"FinalBenefitPercent\":\"22.9358%\",\"TagsList\":[],\"SubscribedCapitalUnit\":\"万\",\"ShouldCapi\":\"50\",\"InvestType\":\"\",\"KeyNo\":\"pmkkeys0lbbhlvajvkmv55ihh55em3rraa\",\"ShoudDate\":\"2053-12-31\",\"Area\":\"\",\"CapiDate\":\"\",\"StockType\":\"自然人股东\",\"SubscribedCapitalCCY\":\"CNY\",\"RealCapi\":\"50\",\"InvestName\":\"\",\"PaidUpCapital\":\"50\"},{\"PaidUpCapitalCCY\":\"CNY\",\"StockName\":\"王成庄\",\"SubscribedCapital\":\"50\",\"PaidUpCapitalUnit\":\"万\",\"StockPercent\":\"22.9358%\",\"FinalBenefitPercent\":\"22.9358%\",\"TagsList\":[],\"SubscribedCapitalUnit\":\"万\",\"ShouldCapi\":\"50\",\"InvestType\":\"\",\"KeyNo\":\"pvkvbyj0salslehjl3b9ara9eebp3jsp59\",\"ShoudDate\":\"2053-12-31\",\"Area\":\"\",\"CapiDate\":\"\",\"StockType\":\"自然人股东\",\"SubscribedCapitalCCY\":\"CNY\",\"RealCapi\":\"50\",\"InvestName\":\"\",\"PaidUpCapital\":\"50\"}],\"TermEnd\":\"\",\"Scope\":\"许可项目：建设工程施工；建筑劳务分包；建设工程设计；水利工程建设监理；建筑物拆除作业（爆破作业除外）；道路货物运输（不含危险货物）；职业中介活动（依法须经批准的项目，经相关部门批准后方可开展经营活动，具体经营项目以审批结果为准）一般项目：土石方工程施工；园林绿化工程施工；体育场地设施工程施工；机械设备租赁；建筑装饰材料销售；建筑防水卷材产品销售；防腐材料销售；五金产品零售；塑料制品销售（除依法须经批准的项目外，凭营业执照依法自主开展经营活动）\",\"IsOnStock\":\"0\",\"StockNumber\":\"\"},\"brcorp_BizHxResExecutor\":{\"limitHxFlag\":\"0\"},\"customCorp\":{\"insureProvince\":\"32\",\"insuredNum\":\"3\",\"insureCity\":\"3204\",\"insuredQueryNum\":\"3\"},\"source\":{\"type\":\"corp\"},\"brcorp_BizUncreditExecutor\":{\"uncreditedExecutorFlag\":\"0\"},\"brcorp_BizJudicialAuctionSea\":{\"judicialAuctionFlag\":\"0\"},\"brcorp_BizExecutor\":{\"executorFlag\":\"0\"}}";
        insuredMap  = JacksonUtil.parseObject(syr,Map.class);

        Map<String, Object> insuredSourceMap = Maps.newHashMap();
        insuredSourceMap.put("type", "corp");
        insuredMap.put("source", insuredSourceMap);

//        insuredMap  = new HashMap<>();
//
//        HashMap<String, Object> finalParamMap = new HashMap<>();
//
//        finalParamMap.put("corpScore",92.0);
//        finalParamMap.put("corpRiskLabel","经营异常,疑似空壳企业,企业严重违法失信名单,企业被执行人名单,企业失信名单,企业失信被执行人名单,企业限制高消费名单,存在非正常纳税记录,存在重大税收违法记录,存在行政处罚记录,存在司法拍卖记录,存在财务问题,存在财务问题,不属于工商登记企业,企业成立时间较短，仅16天,投保地与经营地不符,高风险地区：河南省-信阳市,注册资本较低，为50000,高风险行业：中药材仓储,参保人数比例低于20%,参保人数低于2人");
//        finalParamMap.put("insuredScoreList", Lists.newArrayList(10.0,20.0,30.0,40.0,10.0,20.0,30.0,10.0,10.0,20.0,30.0,40.0,10.0,20.0,30.0,10.0,10.0,20.0,30.0,40.0,10.0,20.0,30.0,10.0,20.0,30.0,40.0,10.0,20.0,30.0,10.0,20.0,30.0,40.0,30.0,10.0,20.0,30.0,40.0,30.0,10.0,20.0,30.0,40.0,10.0,20.0,30.0,10.0,20.0,30.0,40.0,10.0,20.0,30.0,40.0,10.0,20.0,30.0,40.0,10.0));
//
//
//        insuredMap.put("summary", finalParamMap);
//
//        Map<String, Object> insuredSourceMap = Maps.newHashMap();
//        insuredSourceMap.put("type", "summary");
//        insuredMap.put("source", insuredSourceMap);

//        String sum = "{\"summary\":{\"corpRiskLabel\":\"\",\"insuredScoreList\":[80.4459,80.4459,80.4459]},\"source\":{\"type\":\"summary\"}}";
//        insuredMap  = JacksonUtil.parseObject(sum,Map.class);
//
//        System.out.println(JacksonUtil.toJsonStrWithFormat(insuredMap));


        Object execute1 = compile1.execute(toEnvMap(insuredMap));

        System.out.println(JacksonUtil.toJsonStrWithFormat(execute1));
    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
