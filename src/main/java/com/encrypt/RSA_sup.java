package com.encrypt;

import java.lang.reflect.Array;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.X509EncodedKeySpec;

import javax.crypto.Cipher;
import java.util.Arrays;
import java.util.Base64;

//import org.bouncycastle.openssl.PEMReader;

public class RSA_sup {
    /**
     *私有数据成员，主要是公钥和私钥
     *由程序自己产生，公钥需传递给通信另一方
     */
    private static String publicKey;
    private static String privateKey;
    /**
     * 产生公钥和私钥
     */
    private static void genKeys() throws Exception{
        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");
        //密钥位数
        keyPairGen.initialize(1024);
        //密钥对
        KeyPair keyPair = keyPairGen.generateKeyPair();
        // 公钥
        PublicKey pubKey = (RSAPublicKey) keyPair.getPublic();
        // 私钥
        PrivateKey privKey = (RSAPrivateKey) keyPair.getPrivate();
        publicKey= getKeyString(pubKey);
        privateKey= getKeyString(privKey);


    }
    /**
     *获取程序自动生成的公钥
     * @return 返回公钥
     */
    public static String getPubKey()
    {
        return publicKey;
    }

    /**
     *获取程序自动生成的私钥
     * @return 返回私钥
     */
    public static String getPrivKey()
    {
        return privateKey;
    }


    /**
     * 得到公钥 
     * @param key 密钥字符串（经过base64编码） 
     * @throws Exception
     */
    public static PublicKey getPublicKey(String key) throws Exception {
        byte[] keyBytes;
        keyBytes = Base64.getDecoder().decode(key);

        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PublicKey publicKey = keyFactory.generatePublic(keySpec);
        return publicKey;
    }
    /**
     * 得到私钥 
     * @param key 密钥字符串（经过base64编码） 
     * @throws Exception
     */
    public static PrivateKey getPrivateKey(String key) throws Exception {
        byte[] keyBytes;
        keyBytes = Base64.getDecoder().decode(key);
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
        return privateKey;
    }

    /**
     * 得到密钥字符串（经过base64编码） 
     * @return
     */
    public static String getKeyString(Key key) throws Exception {
        byte[] keyBytes = key.getEncoded();
        String s = Base64.getEncoder().encodeToString(keyBytes);
        return s;
    }
    /**
     *利用Go语言产生的公钥加密
     * @param pubkey_from_go 从服务器（go语言实现）获取的公钥
     * @param plainText 需要加密的字符串
     */
    public static String encByGoPubKey(String pubkey_from_go,String plainText) throws Exception {
        //加解密类
        Cipher cipher = Cipher.getInstance("RSA");//Cipher.getInstance("RSA/ECB/PKCS1Padding");
        byte[] plainTextBytes = plainText.getBytes();
        //用Go语言产生的公钥加密  
        PublicKey pubkey_go=getPublicKey(pubkey_from_go);
        cipher.init(Cipher.ENCRYPT_MODE, pubkey_go);

        int cipLen = 2048 / 8 - 11; //245;
        int len = (int)Math.ceil(1.0* plainTextBytes.length/cipLen);
        byte[][] sliBytes = new byte[len][];
        for (int i=0; i< plainTextBytes.length; i=i+cipLen) {
            int e = (i < plainTextBytes.length - cipLen)? i+cipLen : plainTextBytes.length;
            byte[] enBytes = cipher.doFinal(Arrays.copyOfRange(plainTextBytes, i, e));
            sliBytes[i/cipLen] = enBytes;
        }
        String encryptString = Base64.getUrlEncoder().withoutPadding().encodeToString(mergeBytes(sliBytes));
        return encryptString;

    }

    public static byte[] mergeBytes(byte[]... d) {
        int t = 0;
        for (int i =0; i< d.length; i++) {
            t += d[i].length;
        }
        byte[] dest = new byte[t];
        int descPos = 0;
        for (int i =0; i< d.length; i++) {
            System.arraycopy(d[i], 0, dest, descPos, d[i].length);
            descPos += d[i].length;
        }
        return dest;
    }

    /**
     *用私钥解密Go语言用java公钥产生的密文 
     *
     */
    public static String decryptByJavaPrivKey(String privkey_from_java,String encryptedString) throws Exception{
        int cipLen = 2048 / 8;

        //加解密类
        Cipher cipher = Cipher.getInstance("RSA");//Cipher.getInstance("RSA/ECB/PKCS1Padding");
        // G0语言通过java产生的公钥加密得到的加密后的字符串
        byte[] enBytes=Base64.getUrlDecoder().decode(encryptedString);
        //通过密钥字符串得到密钥

        PrivateKey  privateKey = getPrivateKey(privkey_from_java);
        //解密
        cipher.init(Cipher.DECRYPT_MODE, privateKey);

        int len = (int)Math.ceil(enBytes.length/cipLen);
        byte[][] sliBytes = new byte[len][];
        for (int i=0; i< enBytes.length; i=i+cipLen) {
            int e = (i < enBytes.length - cipLen)? i+cipLen : enBytes.length;
            byte[] deBytes = cipher.doFinal(Arrays.copyOfRange(enBytes, i, e));
            sliBytes[i/cipLen] = deBytes;
        }
        String decryptString=new String(mergeBytes(sliBytes));
        return decryptString;
    }

    public static void main(String[] args) throws Exception {

        genKeys();
        String publicKeyString =getPubKey();
        System.out.println("public key:\n" + publicKeyString);
        String privateKeyString = getPrivKey();
        System.out.println("private key:\n" + privateKeyString);
        //java生成的公钥和私钥
        String pubKey_from_java="MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAlVdZA9l+kUaxwqsilNBN" +
                "dtjFE1wTYclI3z69vxxRm8f3PmZ5q8Q8gMq+1JWghdoVbo5TziL0szVVtwyVlzgX" +
                "YsXoqfCo4CaqE1NQUjZODrWigbceK2Gtv64Gj7hDWyqbHZuSwuAE9oSLQdD5rQjA" +
                "AbkWsDwR3ZaxJBMnbyN6+A5r7nTPAyq5b61De67H70Qx/Ktk47JtYZEg8oIMCoM/" +
                "hKSbYp5AP53pm9fXBdYHzsbN5XD1mIwNebLWg+hZzdGtCsBypVGk4CtgZ1qEBBun" +
                "oeypf4ddQRKlaoQ3Kxb+MkSbr+3o5qiufMVvS7Lok14FO4kKRc98ht9GXzhBNyyH" +
                "qQIDAQAB";

        String privKey_from_java= "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCVV1kD2X6RRrHC" +
                "qyKU0E122MUTXBNhyUjfPr2/HFGbx/c+ZnmrxDyAyr7UlaCF2hVujlPOIvSzNVW3" +
                "DJWXOBdixeip8KjgJqoTU1BSNk4OtaKBtx4rYa2/rgaPuENbKpsdm5LC4AT2hItB" +
                "0PmtCMABuRawPBHdlrEkEydvI3r4DmvudM8DKrlvrUN7rsfvRDH8q2Tjsm1hkSDy" +
                "ggwKgz+EpJtinkA/nemb19cF1gfOxs3lcPWYjA15staD6FnN0a0KwHKlUaTgK2Bn" +
                "WoQEG6eh7Kl/h11BEqVqhDcrFv4yRJuv7ejmqK58xW9LsuiTXgU7iQpFz3yG30Zf" +
                "OEE3LIepAgMBAAECggEACcI38F71fNPESOa670N/VF1M33t8Tr8C8oeciZD1qjrS" +
                "ZrL2j2lW1Mmq16RhZW2/ScamJkm1eMJq8/ewDL4fFRa+oeA2gNM1+OZQUNb4mdB3" +
                "qodHQulym5xpFFojmKD7mt8wI2jVGjDGEspvjkWMmnA4UdLTDgpLUAKqaIJGhk/9" +
                "Yn7KPAaDM4TgUquRO+c8FZGU03e/TGSzmSZH8wZB0WsOwi/Zu+9e0Fb1zHVwzKFC" +
                "WCi3afDyCFtfuDDxAniQZ6lts1IOdlCLs98gW10rhs1TeXxnKo+oPb0UcwwgUx8h" +
                "PfY44pGgw4hGW8UjtlZ1W79cKNMYJO+9QMaL6VMoSwKBgQDB1F6BSGhd2kz10PBA" +
                "NwQ9nKYtKSddvUx9fZA/JE9KoErFwuOaa8M6voy9VglFf+Ssir6sGlvHuD/G9BBZ" +
                "a8bP6OuwIq5VZSZQzgRAovCk0dXpzrz/LSUoKc1JaXGFo2A2zoAnIylEU7OZB+nc" +
                "EEfwWW0yjKLSKAoqYUou9eiHQwKBgQDFPfk1M52rmD2r3+TDlt2XIgVA/coNJwhp" +
                "mbcfSQEBULx1N48iTGuo/l08GAnliwvqsSlzVAYCyTnohdnnAyuKPHjjlSdfmTUP" +
                "0CnsjWb5m9JYlaDun6PLa0Hm2C2flBh4EFtTESYWEqaKrDAjK1oB+ySLw57X+rYD" +
                "bBVN8314owKBgQCoAdJgsUh1gVEQCSkWIBn25Z9Mqc1LfVedtoaflHN+Ne5Z+JGc" +
                "Oigg9SW8v6SNr0uhGyomtzoypUvywX6iY78SW8xfAdCmiGRrygb5l8KKuq92WBKO" +
                "BK2eYI1mQpV5xqERIHEIe3u7k+mqjadxblNMy9bQ6AIBs18MWQQaLGB/TQKBgDVq" +
                "/FQZP4laeNFUmKsT771fnFampRL80D1xQPP7HIeTqwZ/3obmdX3WLb/5rqx5BOgx" +
                "xM0UI3CbuNAtd/8lj6QnjoHsQjaU0pcOxFvpS8ssFUKie2xE1eJgkP+I6oo+XIYf" +
                "v+v2R/9QW8RQr9TGh+DjeFlVyG4r2yGAIyDyYbfLAoGBALj5wX7VPyojTlszqsbI" +
                "vVmVkiHOhizkrfN6NGi5al2wgk4yG5fL581qhKyWL+PkhwRFPs0DNSaZNZxOdAVC" +
                "6ikpu92q6vtLmGqkEUUhlVC9nOpVBgtV3bZ/tnEgid2CwiQEOkWvP2EGiiBDAO/l" +
                "q7RckwsGxU/w8J+D+fIgQngc";


        String beepublicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxu0TsLlY4m4CKfbjFg0mH9qFtAfw0wq3EcJ2iMvmh5dAjwzLpGIFb2cWSM1fhPYfAidOUZVXowvfu8tTnewjYPgpwX+fl2HMU12W40/s0Jhz98IF3rcIfk4jCSWJKQhS3Kf8idP0tHGN9BLTE1E4v9FO7G2jjG4fuZCbSt8WFnKJaBxccfTNAqdAZHGTaHj2VAFcEOMaowO/KfEDIAu0P/UdTjYIa/7JF73Dvo5fxbJJ1b3Ot3TYnc4LKXCa5xprj3etwU73Os4B334aQvPdJTnJN81nYBEODCzmhI5RoVWHm1YFveNhB3ttsMSWD/hkslF9jLaJKm8wvYeUMk12eQIDAQAB";

        String beeprivateKey = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDG7ROwuVjibgIp9uMWDSYf2oW0B/DTCrcRwnaIy+aHl0CPDMukYgVvZxZIzV+E9h8CJ05RlVejC9+7y1Od7CNg+CnBf5+XYcxTXZbjT+zQmHP3wgXetwh+TiMJJYkpCFLcp/yJ0/S0cY30EtMTUTi/0U7sbaOMbh+5kJtK3xYWcoloHFxx9M0Cp0BkcZNoePZUAVwQ4xqjA78p8QMgC7Q/9R1ONghr/skXvcO+jl/FsknVvc63dNidzgspcJrnGmuPd63BTvc6zgHffhpC890lOck3zWdgEQ4MLOaEjlGhVYebVgW942EHe22wxJYP+GSyUX2MtokqbzC9h5QyTXZ5AgMBAAECggEAPG7t2nSUokWVdrZAiwR3npm+oNEAwrywnT6c0DZR1MOIo2zZuRjmWc/Rn1B1QmmbRgY27uYV97y1vdGpl4KTxPPfi5+AFndpobH/ExPG+CA4qv5Q1jZ46BZI4pB6uPKEafDG8gBoiSEuZQYLBgVY3j1yYrV0SEd0b+WUqAxaI3sjJ+xiIeGoQOYwRK/xqREUIf1vItWv2N+NaKnm/YFm9rYK0l5wYiKOpJ8B4zRtYFqMuETiYx+2s3yiRKkMDlYqAvZgHyj8SWUdRxEcPiz6EhohHh8kbGSU4siTQriMTyQgI0XpnKSbA2i0mogMp/0JJVpfk3C9wj2pife61+202QKBgQDs91qEDyMvBhAfB1LOK+SCUhdHNZ3I4T2m71wAAcddGYdfdF3k9fVqBMoGFT2EPBPit6BHEgwOXoLwZyN8tNNdSH3+sZChObNNSVyaQ2dKoYCxssAxoPZ4Fijy071foszanhuECX4Qcu9OTAbnPgXElf9E9bj2amhXKnFZlMVJswKBgQDW54SxS3IonOwUfqADYOgd3y2SHUW/bWHtpA0VVSOmU83SULzRmb5f1JH9JplKkWlc+aE8wwhVJeumoshWpnvsPalIVUpQUPWWx5PDiXJj+x5YPjOSH5OJPWjByRgjjW45OYgAoV0DVH48aSFDvUa6Gq56JD4ucjfrF3sTWhKRIwKBgE5OeznyqqTKcx9d0y5QcOXj7M9aV3bff/kfVh6md9Q7MHIJyVF1OhE73eresAJ3u/aKyctSmmtRLiH1Y1O9ia9k2kYFNY8huy/KE3Di30pZTmbqc/qyf2A1qnh8IjNtYBbKcrtSS7dx08Ti+NEHvO42xzFppiLADRTo8KYytHNjAoGBAIqNl7pq5v4SNg78mJO1DdH8irfykX5aulFpfFntm19oFoHrNeF42wmT1k+9bAVsfN7Jvs+a+qtTGHxF5R4gljL4ikStYI0ptTzyDW17FzootCa2a69hFlDcO8b8rMh3LcJNOkcVwg8ckYrHSQAQbyIbg7QR29k8IJs8d0hBwUi7AoGBALV4xpcHHZK04wq0SONF17J/DrSxc/kd03/yfgVSKaXshBR2ojkXPI9XwNeB7OtLFXzjbHowGFvoWO04BpQbV25H4PHvpxzGk4egCoLofiLyKlX7RuIJlv10kMwMJsJ2aCmYD8OpxTjJivCGMdOreTdk+iwR83J3umcLiMR626QM";


        //用Go语言产生的公钥加密
        String plainText = "{\"uuid\":\"f0d9c476-75ab-4b34-9c45-86963607a948\"}";
        String encryptString2=encByGoPubKey(beepublicKey,plainText);
        System.out.println("加密后的字符串：\n"+encryptString2);

        //解密G0语言通过java公钥加密得到的字符串
        String enString_from_go="FAU4jyGiYqj6G2aK_4dfLi39m6xJh59RUvOWaQ9kEO9Xfo7BR64ecMeZD2p7ymHaOnDGukWuBnQ8T0zqH8pMCTME0zNmgy7qW4iYBN65aNQdoYx8eZNB8i2N_5iKmcAuCWZVV6zHOthd9Yo8HKS7jvZ_d9Awgf2i00YVR4pdJpH1t0AjDkVVoCkovVmYI4OFHO93j7fYrLS99EdzRIk25ZaMWf64NS9VPZfbQjQA1qZtj8p4QXBDj0SYkIZy02UgO-yNpknU6RDjeF8h2T1VGEk_q0vfSkMKGiWUKA-gk_jTSCOwv0t8OdAyCdzfuZQuKxdfKSbGOLoEwiS2zACdZYBTsCMtFVL00pc3azGkuYdi4BZ7XZjQQoAQOvx3NkUGPC4QMAg_iRJUrg4llqPRBFI6wD_HUGhXJ6yVj7H41jyLxkSmZFTDBnLwlYwUstq5rSWvWNz0ONNdHpQazca_iB-IfXraMoLUl55H4SzFXOV40cgjdrxMlNAJrEAUAqHS73-UuUqUKCjMFzfXgxc1bm9juEmXkwQeqfssnfFwD7CMTgcTeAGuvDCZL2F8C-4ACKNduX_mbkkCoHM_0lCjcHOf2oMoRMPMcHMSke6SXPigc9BXdneueoLVL0i2nnLP7f3dbtwas-2lDpSxjl9NKzucdG3hah0eEQlpWPqDZzE";
        String decryptString=decryptByJavaPrivKey(beeprivateKey,encryptString2);
        System.out.println("解密后的字符串：\n"+decryptString);
    }
}