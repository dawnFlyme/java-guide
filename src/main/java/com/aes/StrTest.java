package com.aes;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StrTest {
    public static void main(String[] args){
        String getScoreUrl="http://IP:PORT/ylzbigdata/rs/data?resourceId=findScorInfos&access_token=${token}";


        getScoreUrl = getScoreUrl.replace("${token}","ada");

        System.out.println(getScoreUrl);

        ObjectMapper objectMapper = new ObjectMapper();

        Map<String, Map<String, String>> param = new HashMap<>(3);
        Map<String, String> paramSecond = new HashMap<>(3);
        paramSecond.put("cardno", "qweq");
        paramSecond.put("name", "qeq");
        paramSecond.put("startTime", "");
        param.put("params",paramSecond);

        try {
            System.out.println(objectMapper.writeValueAsString(param));


            //language=JSON
            String jsonArray = "[{\"score1\": \"64.8894\",\"score2\": \"95.9994\"}]";
            List<YiLianZhongScore> scores = objectMapper.readValue(jsonArray,new TypeReference<List<YiLianZhongScore>>() {});


            System.out.println(scores);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
