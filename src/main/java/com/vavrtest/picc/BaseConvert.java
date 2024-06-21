package com.vavrtest.picc;

public abstract class BaseConvert {

    public abstract ModelTypeEnum getModelType();

    /**
     * 将核心字段以及衍生字段组装为AI中台请求参数
     */
    public Object buildAiParam(Object modelParam) {
        return null;
    }
}

