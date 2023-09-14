package com.encrypt;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;
import com.util.JacksonUtil;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.RSAUtil;

import java.util.HashMap;
import java.util.Map;

public class RsaTest {

    public static void main(String[] args) {
        
        
        String beepublicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCnDfLAwpJsMvgw3qpI9SfMD34mGJrG1zg969Ql7hpbQFkwTK0N61wVWBBjYeJd+N3Gyr/l/rq3cFKXqqZl2K6zB97ri3H8ZL0Z/foJMhkO1omKf1I2s/sKXL0+XjqdXbCTQvX0HrFgdk4/f86aHCF5gFVkgXWC7JqyAtOj7BlqhwIDAQAB";

        String beeprivateKey = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAKcN8sDCkmwy+DDeqkj1J8wPfiYYmsbXOD3r1CXuGltAWTBMrQ3rXBVYEGNh4l343cbKv+X+urdwUpeqpmXYrrMH3uuLcfxkvRn9+gkyGQ7WiYp/Ujaz+wpcvT5eOp1dsJNC9fQesWB2Tj9/zpocIXmAVWSBdYLsmrIC06PsGWqHAgMBAAECgYEAhIPxA+2UnxXTgViwNc2a8yl7BRdRd9fzulLfZ/M3nxktZr38LOV9l0TTQzK7kZW/v1jH3tcxICCOs9bfxjybXwokoslDZdA9ki53oQe0FqtQguMYeFN30wjHh5fXaAbCOKCfeDa9B2S+QKWqVOpvNNHE//PED2oe3u2RwD1eymkCQQDe6QoKdgfgGuHNiuQUK6WfEIjKPYvUVMEoNGGfmudSj4v8PJs0vZE12UQxD3LfGfQ6Q4cscvXB7Ic7TbzyXvTdAkEAv9pLlXLfM9p6RfHI0GTBM8YNKIZCY9T+1xudW2s0MEvlxaSEr13fpBje3X4ddbotnH4GAMoaa2s3SjX6C/fEswJABFAV9aXa+ScL/2IUj59YkP9M5jzSm8UYB6Mb0G660wob90Fk71xLlvMhMqHN4yspYocz8lQ3FQ1ygF88rKPRsQJAOJ5mwgM1perrPOsfFYk2j136kiQVQbshPkBTDyCzNTGg7NQhqFNu5dHFK97FOPIp9c4nXWJHq73ngkotsgx8CwJAYV8oE6n1IQUsDHY4B/Ha4WmNWKEPoWRjYOvOZehjH3I0aw42kVky4Ff8DWMtz3NSmIKf0CtyKUNryE0lYn/EuQ==";


        String jindoupublicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCQVtG5zdrKn5bDopowUu/i1boSo7Lz40ZbZbxPEFQ/b+TsGIqcAENAslbxdc3D8c9Gy1sSE7UigRw+drGHjuOTk8BtulMtJdMRBS7TOwdCtqc7/0pV5uJmjX4ZHiR2BUcbE+QOjdAtLEeLMaYK/NZ1511Ai6y85IkTW4RIwJ4wFQIDAQAB";


        String jindouprivateKey = "MIICeAIBADANBgkqhkiG9w0BAQEFAASCAmIwggJeAgEAAoGBAKHW5cLTPp2kcEHPYCIJmvglZlV5cqCz7oT/8X6u5Bxr8IcloNiNsZNelsYFZEirWi5+WII3WSRG43Lbp2ReGm+nUewyzktICb30/8eVzgs0adaoDjq3qmnOyVX88xhyU6Mw9H/Ag3p3VIZn0hlN1Ggu4Sanc4ejdMM9Rmyw9SmNAgMBAAECgYEAjwUWLsH4B+AVxFK7JdlPNhP3B3o4LoRUOPzmMYnk1Kke+o/qQPWXBCEHJSAGq6GiJIxLM2guQrzSq+IpX605th6NNmaexgthK5Bf9aThze/6+UMe5HNY4s4TiJyxHeQi5eanXBZ4hEuMg6vJicVp7IBvf3cPImSmXJ10IeHw6ZECQQDroB09L5YLc/IxXsk4X2yP+zyp4KNFOiOK0u23vs6+DMnqf4VIhv2FpHi7/6XGm715x2pD98Kwn/4TfEiWcyLDAkEAr9VuVbEuclIMQb976ZcPlEkT0mZZSgg2rPVVpsbeKgb6DGxNfVK9iBy5ETvSY+WBcp7s9s5QgP+6l0iLOfMdbwJAUMH6A4SRyq8crWstUFL0ZIzZh+fkTc/VarlMnJObTGwZsHOwfOE3d1ydvOGsMdwjHuAIPe9nHR5Y+Ni6EEa5/QJBAJbC6VeQE8LxlpDJHfWrEDCUd+pu1yAi6r5hnI7i9JoUYVFFiytpRhjuh7+/CyWcIuGkYok7XMs+eT49dSK60QECQQCP6iudSmVcWE0pMJUz3KOvyA7rcYvQ2UegkgDHiGROC6tSIPYLIfimaI5nzH3A4ULWkIkaRqLLMdYbkpbdhN2q";

        Map<String,Object> params = new HashMap<>();

        params.put("id","d2c94b4a4cb092fb3d61f1ebf902aaeb");
        params.put("encType",0);

        final String encipher = LongRSA.encipher(JacksonUtil.toJsonStr(params), beepublicKey);

//        System.out.println(encipher);
//        System.out.println(LongRSA.decipher(encipher,beeprivateKey));



//        String str = "{\"status\":200,\"message\":\"操作成功\",\"data\":[{\"name\":\"汤原县中心医院\",\"indate\":\"2019-07-08\",\"sdate\":\"2019-07-18\",\"icd\":\"G51\",\"fee\":3473.36,\"vtype\":\"住院\",\"city\":\"黑龙江省\",\"icdname\":\"面神经炎(G51.800x002)\"}]}";
//        final String encipher2 = LongRSA.encipher(str, jindoupublicKey);

//        System.out.println(encipher2);


        String result = "JMG34FriYUZxHdwVSeUCAmOEqfNONwPL1hrXa5d3kCX2pQsh6DKrmEJ7ZKcXUp3klc3G9TCbvGVydmI8gjC0LUxYE2N/kS9KLRhHbSE7kCAO4JjVJJxVjaQEzpMhp8F+hag8QoAF42+NLf/+7VDiRxw3r9PAorE4nHgUwBAmWV4=";






        System.out.println(LongRSA.decipher(result,beeprivateKey));

    }
    
}
