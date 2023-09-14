package com.invoke;

import java.lang.reflect.Method;
import java.util.function.ToIntFunction;

public class TestBean {
    int id;
    public int getId() {
        return id;
    }


    public static void main(String[] args) throws Exception {
        Method methodGetId = TestBean.class.getMethod("getId");
        final TestBean testBean = new TestBean();
        int value = (Integer) methodGetId.invoke(testBean);

        System.out.println(value);


        ToIntFunction<TestBean> function = TestBean::getId;
        int i = function.applyAsInt(testBean);

        System.out.println(value);
    }
}
