package com.datasource.chechen;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpUtil;
import com.encrypt.AesUtils;
import com.util.JacksonUtil;

public class CheChenTest {
    public static void main(String[] args) throws Exception {

        /**
         * 接口名称	user	key
         * 偿还指数	5f75d45de62d20864e8bf73276c26f9a	e1597d983944d6c1be6c64a584357dfa
         * 违约风险指数(A）	1b9075d41b161d5025aa3983309e9222	c8351630e3e823125773dd77bc6ee885
         * 违约风险指数	6152e06b8c4826aaf0166e1bb4a0004f	cf0e0bed8be8959cc2d00cbffbc52cc4
         * 身份画像模型	c45822bb31e75e05a081470e8e00ce57	870d9cdcafb8493719f83769e97ea569
         * 多头行为验证	c302e768e0cead13ebee883381b23f70	f2cd4493c597ec6c28d0054239122b7d
         * 多头意向验证	9306791962590a7f5b2f963acda4cf63	8505b4db8d7fddbbb2275592310f7e7f
         * 靶向风险验证	5e8d6d14a7e84ea4f3e730a8c462d4b6	f748ddc2bf6ba730b269fe300bf3674f
         * 身份特殊资质分类	878fed8db8932a022e968583a0806d2c	598741f0c1dfd2c81800975d602b4264
         * 保险意向	8d63dc91d1dbd19e0f3aa040be18fdce	41eb4194329af014d240d2b3e0b0ab0d
         * 欺诈团伙查验	dfa9889f06134a0363be4a4a7174f920	eb9506876d9411466290bada71072198
         */

        String url = "http://60.204.229.84:10003";


        url += "/inf/api/v1/23";
        String user = "878fed8db8932a022e968583a0806d2c";
        String key = "598741f0c1dfd2c81800975d602b4264";

        String aesKey = "woniucsdnvip8888";


        System.out.println(url);

        CheChenBusinessParam cheChenBusinessParam = new CheChenBusinessParam();
//        cheChenBusinessParam.setName("张三");
//        cheChenBusinessParam.setPhone("12345678912");
//        cheChenBusinessParam.setIdentityCard("210181199209046813");
        cheChenBusinessParam.setIdentityCard(SecureUtil.md5("210181199209046813"));

        String params = JacksonUtil.toJsonStr(cheChenBusinessParam);
        System.out.println("明文参数："+params);

        String encryptedParam = AesUtils.encrypt(params, aesKey);

        CheChenReqParam cheChenReqParam = new CheChenReqParam();
        cheChenReqParam.setUser(user);
        cheChenReqParam.setParams(encryptedParam);
        cheChenReqParam.setSign(SecureUtil.md5(user  + key + params));


        String reqJson = JacksonUtil.toJsonStr(cheChenReqParam);

        System.out.println("加密参数："+reqJson);
        String post = HttpUtil.post(url, reqJson);

        System.out.println("结果："+ post);

    }
}
