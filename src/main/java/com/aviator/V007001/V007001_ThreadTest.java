package com.aviator.V007001;

import cn.hutool.core.io.FileUtil;
import com.aspose.pdf.operators.EX;
import com.aviator.V003002.TkeScoreInfo;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class V007001_ThreadTest {

    public static int corePoolSize = 100;
    public static int maximumPoolSize = 100;
    public static int queues = 3000;

    public static void main(String[] args) {

        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(corePoolSize,
                maximumPoolSize,
                60L,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue(queues));

        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V007001/life_v006001_v2.av";


        AviatorInit.Init();

        try {
            Expression expression = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));
            CountDownLatch countDownLatch = new CountDownLatch(2);

            List<String> tagList = new ArrayList<>();
            tagList.add("lingtu_v2");
            tagList.add("jingdou_v3");
            for (int k = 0; k < 200; ++k) {
                List<Future<Map<String, Object>>> futureList = new ArrayList<>();
                for (int i = 0; i < 2; i++) {
                    Future<Map<String, Object>> future = poolExecutor.submit(() -> {
                        try {
                            String syr = "{\"DsDetail\":[{\"cost\":5888.34,\"dischDate\":\"2022-09-12\",\"clinicDate\":\"2022-09-04\",\"medicalType\":\"住院\",\"hospitalName\":\"鄂州市中心医院\",\"diagnosticCode\":\"O36.303/O36.303\",\"diagnosticName\":\"慢性胎心型胎儿宫内窘迫/慢性胎心型胎儿宫内窘迫\",\"diagnosticScore\":\"38.032/38.032\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2024-05-09\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":2328.58,\"dischDate\":\"2024-08-30\",\"clinicDate\":\"2024-08-25\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-22\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":337.68,\"dischDate\":\"\",\"clinicDate\":\"2024-05-21\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":255.72,\"dischDate\":\"\",\"clinicDate\":\"2024-03-26\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":2.38,\"dischDate\":\"\",\"clinicDate\":\"2023-12-01\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":4.5,\"dischDate\":\"\",\"clinicDate\":\"2023-12-04\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-13\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":31.38,\"dischDate\":\"\",\"clinicDate\":\"2024-07-16\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-08\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-12-29\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":250.71,\"dischDate\":\"\",\"clinicDate\":\"2024-01-09\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":27458.71,\"dischDate\":\"2024-08-14\",\"clinicDate\":\"2024-08-04\",\"medicalType\":\"住院\",\"hospitalName\":\"武汉大学中南医院\"}],\"hospitalIcdScore\":\"39|41|45||||||38.032/38.032|38.032/38.032\",\"hospitalCostScore\":\"\",\"outpatientIcdScore\":\"|||||||||\",\"outpatientCostScore\":\"3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45\",\"hospitalHospitalScore\":\"武汉大学中南医院/鄂州市中心医院\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/2/2\",\"outpatientHospitalScore\":\"武汉大学中南医院/鄂州市中心医院\",\"outpatientFrequencyScore\":\"12/12/12/12/12/12/12/12/12/12\"}";
                            Map map = JacksonUtil.parseObject(syr, Map.class);
                            System.out.println( map);
                            return map;

                        } catch (Exception e) {
                            System.out.println(e);
                            return new HashMap<>();
                        } finally {
                            countDownLatch.countDown();
                        }
                    });
                    futureList.add(future);
                }

                countDownLatch.await(5000, TimeUnit.MILLISECONDS);

                Map<String, Map<String, Object>> outputMap = new HashMap<>();

                for (int i = 0; i < futureList.size(); i++) {
                    if (futureList.get(i) != null
                            && futureList.get(i).isDone()) {
                        try {
                            outputMap.put(tagList.get(i), futureList.get(i).get());
                        } catch (Exception e) {
                            outputMap.put(tagList.get(i), null);
                            e.printStackTrace();
                        }
                    } else if (futureList.get(i) == null) {
                        Map<String, Object> result = new HashMap<>();
                        result.put("error", "线程异常");
                        outputMap.put(tagList.get(i), result);
                    } else if (!futureList.get(i).isDone()) {
                        Map<String, Object> result = new HashMap<>();
                        result.put("error", "请求超时");
                        outputMap.put(tagList.get(i), result);
                    }
                }
                System.out.println( outputMap);
                Object execute = expression.execute(toEnvMap(outputMap));

                Thread.sleep(10);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
