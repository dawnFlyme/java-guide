package com.flyme;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.taiping.MedexDetailUtil;
import com.util.JacksonUtil;

import java.util.List;
import java.util.Map;

public class ChinaPostTest {
    /**
     * name_md5	id_md5	insure_type	result	score	operator	create_date
     */


    public static void main(String[] args) {
        List<TestCase> testCases = ExcelUtil.getReader("/Users/xiaofei.zhang/Downloads/中邮网页端25年查询记录.xlsx").readAll(TestCase.class);


        String insure_typeStr = "[\n" +
                "        {name: '一般寿险', code: 'L', value: '1'},\n" +
                "        {name: '定期寿险', code: 'LT', value: '101'},\n" +
                "        {name: '终生寿险', code: 'LW', value: '102'},\n" +
                "        {name: '两全寿险', code: 'LE', value: '103'},\n" +
                "        {name: '年金', code: 'LA', value: '104'},\n" +
                "        {name: '重疾', code: 'CI', value: '3'},\n" +
                "        {name: '特定疾病', code: 'CIS', value: '301'},\n" +
                "        {name: '次标重疾', code: 'SubCI', value: '10'},\n" +
                "        {name: '免健告重疾', code: 'CIE', value: '302'},\n" +
                "        {name: '长期重疾', code: 'CI_L', value: '303'},\n" +
                "        {name: '一般意外', code: 'PA', value: '2'},\n" +
                "        {name: '综合意外', code: 'APA', value: '7'},\n" +
                "        {name: '高频意外', code: 'HPA', value: '8'},\n" +
                "        {name: '高倍意外', code: 'PAH', value: '201'},\n" +
                "        {name: '综合意外-M', code: 'PAM', value: '202'},\n" +
                "        {name: '团体意外', code: 'GPA', value: '203'},\n" +
                "        {name: '一般医疗', code: 'M', value: '4'},\n" +
                "        {name: '百万医疗', code: 'MB', value: '401'},\n" +
                "        {name: '高端医疗', code: 'MH', value: '402'},\n" +
                "        {name: '中端医疗', code: 'MM', value: '403'},\n" +
                "        {name: '低端医疗', code: 'ML', value: '404'},\n" +
                "        {name: '免健告医疗', code: 'ME', value: '405'},\n" +
                "        {name: '津贴医疗', code: 'MA', value: '406'},\n" +
                "        {name: '门诊医疗', code: 'MO', value: '407'},\n" +
                "        {name: '意外医疗', code: 'MPA', value: '408'},\n" +
                "        {name: '次标医疗', code: 'SubMed', value: '13'},\n" +
                "        {name: '零免赔医疗', code: 'MZ', value: '9'},\n" +
                "        {name: '防癌', code: 'CA', value: '5'},\n" +
                "        {name: '理赔', code: 'CL', value: '0'},\n" +
                "        {name: '肾疾病', code: 'KI', value: '6'},\n" +
                "        {name: '长期护理险', code: 'LTC', value: '11'},\n" +
                "        {name: '财务', code: 'FIN', value: '12'},\n" +
                "        {name: '少儿门急诊', code: 'O_CH', value: '13'},\n" +
                "        {name: '训练', code: 'TR'}]";
        insure_typeStr = insure_typeStr.replaceAll("'", "\"");
        JSONArray objects = JSONUtil.parseArray(insure_typeStr);



        for (TestCase testCase : testCases) {
            String result = testCase.getResult();

            List list = MedexDetailUtil.buildMedexInfo(JacksonUtil.parseObject(result, Map.class));
            System.out.println(list);

            String jsonStr = JacksonUtil.toJsonStr(list);

            if (!"[]".equals(jsonStr)) {
                testCase.setMedical(jsonStr);
            }else {
                testCase.setMedical("");
            }

            objects.stream().map(map -> (JSONObject)map).filter(map -> map.get("value").equals(testCase.getInsure_type())).findFirst().ifPresent(map -> testCase.setInsure_type(map.getStr("name")));
         }

        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/Downloads/中邮网页端25年查询记录-处理.xlsx");
        writer.write(testCases);
        writer.close();

    }

    public static class TestCase {
        public String name_md5;
        public String id_md5;
        public String insure_type;
        public String result;
        public String medical;
        public String score;
        public String operator;
        public String create_date;


        public String getName_md5() {
            return name_md5;
        }

        public void setName_md5(String name_md5) {
            this.name_md5 = name_md5;
        }

        public String getId_md5() {
            return id_md5;
        }

        public void setId_md5(String id_md5) {
            this.id_md5 = id_md5;
        }

        public String getInsure_type() {
            return insure_type;
        }

        public void setInsure_type(String insure_type) {
            this.insure_type = insure_type;
        }

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }

        public String getMedical() {
            return medical;
        }

        public void setMedical(String medical) {
            this.medical = medical;
        }

        public String getScore() {
            return score;
        }

        public void setScore(String score) {
            this.score = score;
        }

        public String getOperator() {
            return operator;
        }

        public void setOperator(String operator) {
            this.operator = operator;
        }

        public String getCreate_date() {
            return create_date;
        }

        public void setCreate_date(String create_date) {
            this.create_date = create_date;
        }
    }
}
