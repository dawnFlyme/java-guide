package com.base64;

import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.lang.reflect.Field;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EncryptionRequest {
    private String requestParam;
    private String requestParam2;


    public String getEncryptionParam() {
        //不同保司对于包装的参数名称可能不一致，根据field获取有数据的值
        final Field[] fields = ReflectUtil.getFields(this.getClass());
        for (Field field : fields) {
            Object fileVal = ReflectUtil.getFieldValue(this, field);
            if (fileVal != null && StrUtil.isNotBlank(fileVal.toString())) {
                return fileVal.toString();
            }
        }
        return null;
    }

    public static void main(String[] args) {
        EncryptionRequest encryptionRequest = new EncryptionRequest();
        encryptionRequest.setRequestParam2("123");

        String encryptionParam = encryptionRequest.getEncryptionParam();

        System.out.println(encryptionParam);
    }

    public String getRequestParam2() {
        return requestParam2;
    }

    public void setRequestParam2(String requestParam2) {
        this.requestParam2 = requestParam2;
    }

    public String getRequestParam() {
        return requestParam;
    }

    public void setRequestParam(String requestParam) {
        this.requestParam = requestParam;
    }
}
