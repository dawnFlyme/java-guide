package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorBigInt;
import com.googlecode.aviator.runtime.type.AviatorLong;
import com.googlecode.aviator.runtime.type.AviatorObject;
import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;
import java.util.Date;
import java.util.Map;

public class DiffDateFunction extends AbstractFunction {
    public DiffDateFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {
        System.out.println("diff_date function call !");

        //格式 yyyy-MM-dd
        String dateStr1 = FunctionUtils.getStringValue(arg1, env);

        String dateStr2 = FunctionUtils.getStringValue(arg2, env);
        if (StringUtils.isBlank(dateStr1) || StringUtils.isBlank(dateStr2)){
            return new AviatorBigInt(-1);
        }
        try {
            final LocalDate date1 = LocalDate.parse(dateStr1);
            final LocalDate date2 = LocalDate.parse(dateStr2);

            long days = date2.toEpochDay() - date1.toEpochDay();

            System.out.println(date1+ "~" + date2 + "相差：" +days +"天");

            return new AviatorBigInt(days);
        }catch (Exception e) {

        }
        return new AviatorBigInt(-1);
    }

    public String getName() {
        return "diff_date";
    }
}
