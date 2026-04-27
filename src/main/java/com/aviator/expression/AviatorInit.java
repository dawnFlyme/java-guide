package com.aviator.expression;

import com.aviator.V003002.icdconvert.ClaimConvertFunction;
import com.aviator.V003002.icdconvert.HospitalConvertFunction;
import com.googlecode.aviator.AviatorEvaluator;

public class AviatorInit {
    public static void Init() {
        System.out.println("*************** AviatorInit *********  ");
        //AviatorEvaluator.addFunction(new ConcatFunction());
        AviatorEvaluator.addFunction(new ContainsFunction());
        AviatorEvaluator.addFunction(new StartWithFunction());
        AviatorEvaluator.addFunction(new EndWithFunction());
        AviatorEvaluator.addFunction(new StrlengthFunction());
        AviatorEvaluator.addFunction(new SubstringFunction());
        AviatorEvaluator.addFunction(new ToStringFunction());
        AviatorEvaluator.addFunction(new IsStringFunction());
        AviatorEvaluator.addFunction(new MD5Function());
        AviatorEvaluator.addFunction(new UnixTimestampFunction());
        AviatorEvaluator.addFunction(new EqualsFunction());
        AviatorEvaluator.addFunction(new StripPrefix());
        AviatorEvaluator.addFunction(new StripSuffix());
        AviatorEvaluator.addFunction(new CeilFunction());
        AviatorEvaluator.addFunction(new FloorFunction());
        AviatorEvaluator.addFunction(new PlusFunction());
        AviatorEvaluator.addFunction(new MultiplyFunction());
        AviatorEvaluator.addFunction(new SubtractFunction());
        AviatorEvaluator.addFunction(new IcdConvertFunction());
        AviatorEvaluator.addFunction(new ClaimConvertFunction());
        AviatorEvaluator.addFunction(new HospitalConvertFunction());
        AviatorEvaluator.addFunction(new CostAmountConvertFunction());
        AviatorEvaluator.addFunction(new IcdNameConvertFunction());
        AviatorEvaluator.addFunction(new OccupationConvertFunction());
        AviatorEvaluator.addFunction(new DiffDateFunction());
        AviatorEvaluator.addFunction(new CancerConvertFunction());
        AviatorEvaluator.addFunction(new MappingConvertFunction());
        AviatorEvaluator.addFunction(new CostConvertFunction());
        AviatorEvaluator.addFunction(new DepartmentConvertFunction());
        AviatorEvaluator.addFunction(new DiseaseConvertFunction());
        AviatorEvaluator.addFunction(new HospitalConvertV2Function());
        AviatorEvaluator.addFunction(new OccupationConvertV2Function());
        AviatorEvaluator.addFunction(new Score2IcdConvertFunction());
//        AviatorEvaluator.addFunction(new PlusFunction());
//        AviatorEvaluator.addFunction(new MapFunction());
    }
}
