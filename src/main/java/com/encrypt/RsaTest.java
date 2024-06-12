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
        
        
        String beepublicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxu0TsLlY4m4CKfbjFg0mH9qFtAfw0wq3EcJ2iMvmh5dAjwzLpGIFb2cWSM1fhPYfAidOUZVXowvfu8tTnewjYPgpwX+fl2HMU12W40/s0Jhz98IF3rcIfk4jCSWJKQhS3Kf8idP0tHGN9BLTE1E4v9FO7G2jjG4fuZCbSt8WFnKJaBxccfTNAqdAZHGTaHj2VAFcEOMaowO/KfEDIAu0P/UdTjYIa/7JF73Dvo5fxbJJ1b3Ot3TYnc4LKXCa5xprj3etwU73Os4B334aQvPdJTnJN81nYBEODCzmhI5RoVWHm1YFveNhB3ttsMSWD/hkslF9jLaJKm8wvYeUMk12eQIDAQAB";

        String beeprivateKey = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDG7ROwuVjibgIp9uMWDSYf2oW0B/DTCrcRwnaIy+aHl0CPDMukYgVvZxZIzV+E9h8CJ05RlVejC9+7y1Od7CNg+CnBf5+XYcxTXZbjT+zQmHP3wgXetwh+TiMJJYkpCFLcp/yJ0/S0cY30EtMTUTi/0U7sbaOMbh+5kJtK3xYWcoloHFxx9M0Cp0BkcZNoePZUAVwQ4xqjA78p8QMgC7Q/9R1ONghr/skXvcO+jl/FsknVvc63dNidzgspcJrnGmuPd63BTvc6zgHffhpC890lOck3zWdgEQ4MLOaEjlGhVYebVgW942EHe22wxJYP+GSyUX2MtokqbzC9h5QyTXZ5AgMBAAECggEAPG7t2nSUokWVdrZAiwR3npm+oNEAwrywnT6c0DZR1MOIo2zZuRjmWc/Rn1B1QmmbRgY27uYV97y1vdGpl4KTxPPfi5+AFndpobH/ExPG+CA4qv5Q1jZ46BZI4pB6uPKEafDG8gBoiSEuZQYLBgVY3j1yYrV0SEd0b+WUqAxaI3sjJ+xiIeGoQOYwRK/xqREUIf1vItWv2N+NaKnm/YFm9rYK0l5wYiKOpJ8B4zRtYFqMuETiYx+2s3yiRKkMDlYqAvZgHyj8SWUdRxEcPiz6EhohHh8kbGSU4siTQriMTyQgI0XpnKSbA2i0mogMp/0JJVpfk3C9wj2pife61+202QKBgQDs91qEDyMvBhAfB1LOK+SCUhdHNZ3I4T2m71wAAcddGYdfdF3k9fVqBMoGFT2EPBPit6BHEgwOXoLwZyN8tNNdSH3+sZChObNNSVyaQ2dKoYCxssAxoPZ4Fijy071foszanhuECX4Qcu9OTAbnPgXElf9E9bj2amhXKnFZlMVJswKBgQDW54SxS3IonOwUfqADYOgd3y2SHUW/bWHtpA0VVSOmU83SULzRmb5f1JH9JplKkWlc+aE8wwhVJeumoshWpnvsPalIVUpQUPWWx5PDiXJj+x5YPjOSH5OJPWjByRgjjW45OYgAoV0DVH48aSFDvUa6Gq56JD4ucjfrF3sTWhKRIwKBgE5OeznyqqTKcx9d0y5QcOXj7M9aV3bff/kfVh6md9Q7MHIJyVF1OhE73eresAJ3u/aKyctSmmtRLiH1Y1O9ia9k2kYFNY8huy/KE3Di30pZTmbqc/qyf2A1qnh8IjNtYBbKcrtSS7dx08Ti+NEHvO42xzFppiLADRTo8KYytHNjAoGBAIqNl7pq5v4SNg78mJO1DdH8irfykX5aulFpfFntm19oFoHrNeF42wmT1k+9bAVsfN7Jvs+a+qtTGHxF5R4gljL4ikStYI0ptTzyDW17FzootCa2a69hFlDcO8b8rMh3LcJNOkcVwg8ckYrHSQAQbyIbg7QR29k8IJs8d0hBwUi7AoGBALV4xpcHHZK04wq0SONF17J/DrSxc/kd03/yfgVSKaXshBR2ojkXPI9XwNeB7OtLFXzjbHowGFvoWO04BpQbV25H4PHvpxzGk4egCoLofiLyKlX7RuIJlv10kMwMJsJ2aCmYD8OpxTjJivCGMdOreTdk+iwR83J3umcLiMR626QM";


        String jindoupublicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCQVtG5zdrKn5bDopowUu/i1boSo7Lz40ZbZbxPEFQ/b+TsGIqcAENAslbxdc3D8c9Gy1sSE7UigRw+drGHjuOTk8BtulMtJdMRBS7TOwdCtqc7/0pV5uJmjX4ZHiR2BUcbE+QOjdAtLEeLMaYK/NZ1511Ai6y85IkTW4RIwJ4wFQIDAQAB";


        String jindouprivateKey = "MIICeAIBADANBgkqhkiG9w0BAQEFAASCAmIwggJeAgEAAoGBAKHW5cLTPp2kcEHPYCIJmvglZlV5cqCz7oT/8X6u5Bxr8IcloNiNsZNelsYFZEirWi5+WII3WSRG43Lbp2ReGm+nUewyzktICb30/8eVzgs0adaoDjq3qmnOyVX88xhyU6Mw9H/Ag3p3VIZn0hlN1Ggu4Sanc4ejdMM9Rmyw9SmNAgMBAAECgYEAjwUWLsH4B+AVxFK7JdlPNhP3B3o4LoRUOPzmMYnk1Kke+o/qQPWXBCEHJSAGq6GiJIxLM2guQrzSq+IpX605th6NNmaexgthK5Bf9aThze/6+UMe5HNY4s4TiJyxHeQi5eanXBZ4hEuMg6vJicVp7IBvf3cPImSmXJ10IeHw6ZECQQDroB09L5YLc/IxXsk4X2yP+zyp4KNFOiOK0u23vs6+DMnqf4VIhv2FpHi7/6XGm715x2pD98Kwn/4TfEiWcyLDAkEAr9VuVbEuclIMQb976ZcPlEkT0mZZSgg2rPVVpsbeKgb6DGxNfVK9iBy5ETvSY+WBcp7s9s5QgP+6l0iLOfMdbwJAUMH6A4SRyq8crWstUFL0ZIzZh+fkTc/VarlMnJObTGwZsHOwfOE3d1ydvOGsMdwjHuAIPe9nHR5Y+Ni6EEa5/QJBAJbC6VeQE8LxlpDJHfWrEDCUd+pu1yAi6r5hnI7i9JoUYVFFiytpRhjuh7+/CyWcIuGkYok7XMs+eT49dSK60QECQQCP6iudSmVcWE0pMJUz3KOvyA7rcYvQ2UegkgDHiGROC6tSIPYLIfimaI5nzH3A4ULWkIkaRqLLMdYbkpbdhN2q";

        Map<String,Object> params = new HashMap<>();

        params.put("id","d2c94b4a4cb092fb3d61f1ebf902aaeb");
        params.put("encType",0);

        final RSA rsa = SecureUtil.rsa(beeprivateKey, beepublicKey);

        final String encipher = rsa.encryptBase64(JacksonUtil.toJsonStr(params),KeyType.PublicKey);

        System.out.println(encipher);
        System.out.println(rsa.decryptStr("P6pNY6uPotONTqjGZ9aWGV9Rwz3acheir73B0kApqoZaveExhpZNRnO5uMIMc5APyJI6kLke8JS6fVrHhIP7ETCxEgOLekuOm1tJTKXb4ZBlDQ/azfxTteLNGZIZsxNNr4hH3UCACvdBFLh4r//J7skKOyT5AAp2i7eaUugp53mG631IjPULO0ZjxEkDxDKBo/AQyjTYrwLlMcbfovHN9iEoy19wv3IlT3x8cZwFIn50Xzd+UzFySUTMpIP70ZLgF/v63ENkfNXToOaFL/HIx2qAFrio/O3hM+En77G/0frDS6YEK1c8BCxXK40F2W1HQZWkZjTVqpX6qh8hgpMHVaNpBYawsYY+ecGLUZusDZNQWN/LKlX00YTWivsejH4TuaZV9TZBmDkCZ5fzj9tX4lNg5lfWCOhELup7c9nHirvugcvly8rj5p3Be1uvZIVyJ9XbVfVBKVMaHyMqrS5G5Ehg5Zw5mBx64ikx344FhryswWQmriywTVka6bcWKc9bKLEp999rv8vmobKDW7vlZtsn3l1bPV90WlPAgeCaJQRPhfNytPpnRs59IDFclN9Jy/MJ7QUNr06Z8zat57IQtSXEMcJcqNQqTtvPhZ8DFJRC/dwC85NZsaBmwK6OZp0nkf8Xoc+i2vqkIRTrBFBCVLBAVJlZ6jYD7hB3QjPUPLg=",KeyType.PrivateKey));



////        String str = "{\"status\":200,\"message\":\"操作成功\",\"data\":[{\"name\":\"汤原县中心医院\",\"indate\":\"2019-07-08\",\"sdate\":\"2019-07-18\",\"icd\":\"G51\",\"fee\":3473.36,\"vtype\":\"住院\",\"city\":\"黑龙江省\",\"icdname\":\"面神经炎(G51.800x002)\"}]}";
////        final String encipher2 = LongRSA.encipher(str, jindoupublicKey);
//
////        System.out.println(encipher2);
//
//
//        String result = "JMG34FriYUZxHdwVSeUCAmOEqfNONwPL1hrXa5d3kCX2pQsh6DKrmEJ7ZKcXUp3klc3G9TCbvGVydmI8gjC0LUxYE2N/kS9KLRhHbSE7kCAO4JjVJJxVjaQEzpMhp8F+hag8QoAF42+NLf/+7VDiRxw3r9PAorE4nHgUwBAmWV4=";
//
//
//
//
//        System.out.println(LongRSA.decipher(result,beeprivateKey));

    }
    
}
