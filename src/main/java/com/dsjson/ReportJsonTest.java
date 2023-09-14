package com.dsjson;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ReportJsonTest {
    public static void main(String[] args) {

        String json  = "{\"thyroid\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"TI-RADS\":\"TI-RADS分级\",\"position\":\"位置\",\"alias\":\"别名\",\"echo_strength\":\"回声强弱\",\"size\":\"大小\",\"features\":\"性状特征\",\"number\":\"数目\",\"outline\":\"轮廓\",\"boundary\":\"边界\",\"form\":\"形态\",\"cross_section\":\"横断面状态\"},\"viscera\":{\"echo\":\"内部回声\",\"diolame\":\"包膜\",\"organ_size\":\"脏器大小\",\"isthmus_size\":\"峡部大小\",\"form\":\"脏器形态\",\"surface\":\"表面\"}},\"mammary\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"BI-RADS\":\"BI-RADS分级\",\"position\":\"位置\",\"echo\":\"内部回声\",\"alias\":\"别名\",\"posterior_echo\":\"后方回声\",\"echo_strength\":\"回声强弱\",\"size\":\"大小\",\"shape\":\"形状\",\"features\":\"性状特征\",\"number\":\"数目\",\"outline\":\"轮廓\",\"border\":\"边缘\"},\"viscera\":{\"organ_echo\":\"脏器内部回声\",\"catheter\":\"导管\",\"thickness\":\"层厚\",\"level\":\"层次\",\"form\":\"形态\",\"structure\":\"结构\",\"organ_outline\":\"脏器轮廓构\",\"boundary\":\"边界\"}},\"liver\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"position\":\"位置\",\"echo\":\"内部回声\",\"alias\":\"别名\",\"diolame\":\"包膜\",\"posterior_echo\":\"后方回声\",\"echo_strength\":\"回声强弱\",\"size\":\"大小\",\"shape\":\"形状\",\"features\":\"性状特征\",\"number\":\"数目\",\"boundary\":\"边界\"},\"viscera\":{\"organ_diolame\":\"脏器包膜\",\"organ_size\":\"脏器大小\",\"substance\":\"实质\",\"form\":\"形态\",\"pipeline\":\"管道\",\"liver_right_size\":\"肝右叶大小\",\"liver_left_size\":\"肝左叶大小\",\"bile_duct\":\"胆管\",\"blood_vessel\":\"血管\",\"surface\":\"表面\",\"outline\":\"轮廓\",\"portal_vein\":\"门静脉\"}},\"gallbladder\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"alias\":\"别名\",\"echo_strength\":\"回声强弱\",\"sound_shadow\":\"声影\",\"size\":\"大小\",\"shape\":\"形状\",\"number\":\"数目\",\"shift\":\"移动\"},\"viscera\":{\"cyst_wall\":\"囊壁\",\"organ_size\":\"脏器大小\",\"common_bile_duct\":\"胆总管\",\"bile\":\"胆汁\",\"bile_duct\":\"胆管\"}},\"pancreas\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"position\":\"位置\",\"alias\":\"别名\",\"echo_strength\":\"回声强弱\",\"size\":\"大小\",\"features\":\"性状特征\",\"number\":\"数目\",\"boundary\":\"边界\"},\"viscera\":{\"organ_size\":\"脏器大小\",\"substance\":\"实质\",\"form\":\"形态\",\"pancreas_body\":\"胰体\",\"pancreas_head\":\"胰头\",\"pancreas_tail\":\"胰尾\",\"pancreas_duct\":\"胰管\",\"outline\":\"轮廓\"}},\"spleen\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"position\":\"位置\",\"alias\":\"别名\",\"echo\":\"回声\",\"size\":\"大小\",\"features\":\"性状特征\",\"number\":\"数目\",\"boundary\":\"边界\"},\"viscera\":{\"lower_boundary\":\"下界\",\"diolame\":\"包膜\",\"thickness\":\"厚度\",\"organ_size\":\"脏器大小\",\"substance\":\"实质\",\"form\":\"形态\",\"splenic_portal_vein\":\"脾门静脉\",\"outline\":\"轮廓\",\"long_diameter\":\"长径\"}},\"kidney\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"position\":\"位置\",\"alias\":\"别名\",\"echo_strength\":\"回声强弱\",\"sound_shadow\":\"声影\",\"size\":\"大小\",\"features\":\"性状特征\",\"number\":\"数目\",\"outline\":\"轮廓\"},\"viscera\":{\"diolame\":\"包膜\",\"thickness\":\"厚度\",\"organ_size\":\"脏器大小\",\"substance\":\"实质\",\"form\":\"形态\",\"surface\":\"表面\",\"organ_outline\":\"脏器轮廓构\",\"collective_system\":\"集合系统\"}},\"uterus\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"position\":\"位置\",\"alias\":\"别名\",\"echo_strength\":\"回声强弱\",\"size\":\"大小\",\"features\":\"性状特征\",\"number\":\"数目\",\"boundary\":\"边界\"},\"viscera\":{\"organ_position\":\"脏器位置\",\"intimal_thickness\":\"内膜厚度\",\"diolame\":\"包膜\",\"organ_size\":\"脏器大小\",\"substance\":\"实质\",\"uterine_body\":\"宫体\",\"uterine_iud\":\"宫内节育器\",\"uterine_interior\":\"宫腔内\",\"uterine_neck\":\"宫颈\",\"form\":\"形态\",\"outline\":\"轮廓\"}},\"appendage\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"position\":\"位置\",\"alias\":\"别名\",\"echo_strength\":\"回声强弱\",\"size\":\"大小\",\"features\":\"性状特征\",\"number\":\"数目\",\"boundary\":\"边界\"},\"viscera\":{\"organ_size\":\"脏器大小\",\"organ_boundary\":\"脏器边界\"}},\"bladder\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"position\":\"位置\",\"alias\":\"别名\",\"echo_strength\":\"回声强弱\",\"size\":\"大小\",\"features\":\"性状特征\",\"number\":\"数目\",\"boundary\":\"边界\"},\"viscera\":{\"plentiful\":\"充盈\",\"residual_urine\":\"残余尿\",\"bladder_wall\":\"膀胱壁\"}},\"ureter\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"position\":\"位置\",\"alias\":\"别名\",\"echo_strength\":\"回声强弱\",\"size\":\"大小\",\"features\":\"性状特征\",\"number\":\"数目\",\"boundary\":\"边界\"},\"viscera\":{\"right_ureter\":\"右输尿管\",\"organ_size\":\"脏器大小\",\"left_ureter\":\"左输尿管\"}},\"prostate\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"position\":\"位置\",\"alias\":\"别名\",\"posterior_echo\":\"后方回声\",\"echo_strength\":\"回声强弱\",\"sound_shadow\":\"声影\",\"size\":\"大小\",\"features\":\"性状特征\",\"number\":\"数目\",\"boundary\":\"边界\"},\"viscera\":{\"internal_gland\":\"内腺\",\"diolame\":\"包膜\",\"external_gland\":\"外腺\",\"organ_size\":\"脏器大小\",\"substance\":\"实质\",\"left_right\":\"左右\",\"form\":\"形态\",\"outline\":\"轮廓\"}},\"chest\":{\"desc\":\"描述\",\"presentation\":\"结论\"},\"TCT\":{\"desc\":\"描述\",\"presentation\":\"结论\"},\"EKG\":{\"desc\":\"描述\",\"presentation\":\"结论\"},\"exe_EKG\":{\"desc\":\"描述\",\"presentation\":\"结论\"},\"ult_EKG\":{\"desc\":\"描述\",\"presentation\":\"结论\"},\"colon\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"位置\":\"position\",\"别名\":\"alias\",\"回声强弱\":\"echo_strength\",\"大小\":\"size\",\"性状特征\":\"features\",\"数目\":\"number\",\"边界\":\"boundary\",\"形态\":\"form\"},\"viscera\":{\"内部回声\":\"echo\",\"形态\":\"form\",\"表面\":\"surface\"}},\"rectum\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"位置\":\"position\",\"别名\":\"alias\",\"回声强弱\":\"echo_strength\",\"大小\":\"size\",\"性状特征\":\"features\",\"数目\":\"number\",\"边界\":\"boundary\",\"形态\":\"form\"},\"viscera\":{\"内部回声\":\"echo\",\"形态\":\"form\",\"表面\":\"surface\"}},\"stomach\":{\"desc\":\"描述\",\"presentation\":\"结论\",\"CDFI\":\"CDFI\",\"occ_lesion\":{\"位置\":\"position\",\"别名\":\"alias\",\"回声强弱\":\"echo_strength\",\"大小\":\"size\",\"性状特征\":\"features\",\"数目\":\"number\",\"边界\":\"boundary\",\"形态\":\"form\"},\"viscera\":{\"内部回声\":\"echo\",\"形态\":\"form\",\"表面\":\"surface\"}},\"intestine_s\":{\"occ_lesion\":{\"位置\":\"position\",\"别名\":\"alias\",\"回声强弱\":\"echo_strength\",\"大小\":\"size\",\"性状特征\":\"features\",\"数目\":\"number\",\"边界\":\"boundary\",\"形态\":\"form\"},\"viscera\":{\"内部回声\":\"echo\",\"形态\":\"form\",\"表面\":\"surface\"}},\"esophagus\":{\"occ_lesion\":{\"位置\":\"position\",\"别名\":\"alias\",\"回声强弱\":\"echo_strength\",\"大小\":\"size\",\"性状特征\":\"features\",\"数目\":\"number\",\"边界\":\"boundary\",\"形态\":\"form\"},\"viscera\":{\"内部回声\":\"echo\",\"形态\":\"form\",\"表面\":\"surface\"}},\"lymph\":{\"occ_lesion\":{\"位置\":\"position\",\"别名\":\"alias\",\"回声强弱\":\"echo_strength\",\"大小\":\"size\",\"性状特征\":\"features\",\"数目\":\"number\",\"边界\":\"boundary\",\"形态\":\"form\"},\"viscera\":{\"内部回声\":\"echo\",\"形态\":\"form\",\"表面\":\"surface\"}}}";

        final JSONObject jsonObject = JSONUtil.parseObj(json);

        Map<String,String> occ_lesionMap = new HashMap<>();
        Map<String,String> visceraMap = new HashMap<>();

        jsonObject.keySet().forEach(x ->{

            final JSONObject occ_lesion = jsonObject.getJSONObject(x).getJSONObject("occ_lesion");
            final JSONObject viscera = jsonObject.getJSONObject(x).getJSONObject("viscera");

            if (occ_lesion !=null){
                occ_lesion.keySet().forEach(occ_lesionKey -> occ_lesionMap.put(occ_lesionKey, occ_lesion.getStr(occ_lesionKey)));
                occ_lesion.keySet().forEach(occ_lesionKey -> occ_lesionMap.put( occ_lesion.getStr(occ_lesionKey),occ_lesionKey));
            }
            if (viscera !=null){
                viscera.keySet().forEach(visceraKey -> visceraMap.put(visceraKey, viscera.getStr(visceraKey)));
                viscera.keySet().forEach(visceraKey -> visceraMap.put(viscera.getStr(visceraKey),visceraKey));
            }

        });

        occ_lesionMap.keySet().removeIf(key -> key.matches(".*[\\u4E00-\\u9FA5]+.*"));
        visceraMap.keySet().removeIf(key -> key.matches(".*[\\u4E00-\\u9FA5]+.*"));

        System.out.println(JacksonUtil.toJsonStr(occ_lesionMap));
        System.out.println(JacksonUtil.toJsonStr(visceraMap));

    }
}
