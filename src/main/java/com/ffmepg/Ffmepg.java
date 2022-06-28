package com.ffmepg;

import cn.hutool.core.io.FileUtil;
import com.util.JacksonUtil;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Ffmepg {


    public static Map<String, String> nameMap = new LinkedHashMap<>();


    static {
        nameMap.put("卢玮-儿童体质", "luweiChildrenBody");
        nameMap.put("卢玮-健康老年人的运动建议", "luweiHealthOldSportSuggestion");
        nameMap.put("卢玮-高血压安全运动", "luweiHypertensivePatientsSportSafe");
        nameMap.put("卢玮-肌肉痉挛的预防与治疗", "luweiMuscleSpasmPreventTreat");
        nameMap.put("卢玮-肥胖人群的科学运动", "luweiObesePeopleScienceRunning");
        nameMap.put("卢玮-运动中急性损伤的处理", "luweiRunningAcuteInjuryTreat");
        nameMap.put("卢玮-健身跑步的精良装备", "luweiRunningGoodEquipment");
        nameMap.put("卢玮-运动降糖-贵在坚持", "luweiRunningHypoglycemicInsist");
        nameMap.put("卢玮-运动中合理补水", "luweiRunningReplenishment");
        nameMap.put("卢玮-跑步虽简单，实则有门道", "luweiRunningSimpleButSkillful");
        nameMap.put("卢玮-力量速度项目营养建议", "luweiSpeedActivityNutritionSuggestion");
        nameMap.put("卢玮-运动安全与天气", "luweiSportsSafeAndWeather");


        nameMap.put("办公室里的运动小建议", "luweiExerciseTipsForTheOffice");
        nameMap.put("家有老人，预防跌倒", "luweioldManFallsPrevention");
        nameMap.put("心血管疾病的危险分层", "luweiCardiovascularDiseaseRiskStratification");
        nameMap.put("急性骨折与脱位的急救", "luweiAcuteFractureAndDislocationFirstAid");
        nameMap.put("滑雪装备样样通", "luweiSkiingEquipmentIsAllOpen");
        nameMap.put("科学康复，缓解腰痛", "luweiScienceRehabRelieveBackPain");
        nameMap.put("科学康复，缓解颈痛", "luweiScienceRehabRelieveNeckPain");
        nameMap.put("膝痛怎么办？", "luweiHowToDoWithKneePain");
        nameMap.put("跑步后，膝痛怎么办？", "luweiAfterRunningTheKneePain");
        nameMap.put("运动损伤的风险因素", "luweiRiskFactorForExerciseInjury");


        nameMap.put("骨科康复助力恢复", "luweiOrthopedicRecovery");
        nameMap.put("预防骨质疏松，从现在开始", "luweiPreventOsteoporosisStartingNow");
    }


    public static void main(String[] args) {


        nameMap.keySet().forEach(s -> System.out.println(nameMap.get(s)));

//
//
////      String videoPath = "E:\\BaiduNetdiskDownload\\sports\\";
//        String videoPath = "C:\\WorkSpace\\Beetech\\运动与健康logo\\";
//        String transVideoPath = "E:\\BaiduNetdiskDownload\\videotransresult\\";
//
//        List<File> videoFiles = FileUtil.loopFiles(videoPath);
//
//
//        /**
//         *
//         * ffmpeg -i E:\BaiduNetdiskDownload\sports\卢玮-儿童体质.mp4 -f segment -segment_time 15 -segment_list E:\BaiduNetdiskDownload\videotransresult\video1\luweiChildrenBody.m3u8
//         * -c copy -bsf:v h264_mp4toannexb,dump_extra=freq=keyframe -start_number 1 -map 0 E:\BaiduNetdiskDownload\videotransresult\video2\luweiChildrenBody-%04d.ts
//         *
//         *
//         */
//
//        StringBuilder stringBuilder = new StringBuilder();
//
//        for (int i = 0; i < videoFiles.size(); i++) {
//            File file = videoFiles.get(i);
//            String name = file.getName();
//            String newName = nameMap.get(name.replaceAll(".mp4", ""));
//
//            if (newName == null) {
//                continue;
//            }
//
//            FileUtil.mkdir(transVideoPath + newName);
//
//            stringBuilder.append("ffmpeg -i ").append(videoPath).append(name)
//                    .append(" -f segment -segment_time 15 -segment_list ")
//                    .append(transVideoPath).append(newName).append("\\").append(newName).append(".m3u8")
//                    .append(" -c copy -bsf:v h264_mp4toannexb,dump_extra=freq=keyframe -start_number 1 -map 0 ")
//                    .append(transVideoPath).append(newName).append("\\").append(newName).append("-%04d.ts").append("\n");
//
//
//        }
//
//        System.out.println(stringBuilder);
//
//    }

    }

}
