package com.dsjson;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.util.JacksonUtil;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class JsonMap {
    public static void main(String[] args) {

        String json = "{\n" +
                "         \"Loading\": {\n" +
                "                   \"life\": null,\n" +
                "                   \"ci\": null,\n" +
                "                   \"accidentaldeath\": null,\n" +
                "                   \"medexhosp\": null,\n" +
                "                   \"medexnonhosp\": null\n" +
                "         },\n" +
                "         \"Details\": {\n" +
                "                   \"RUW\": {\n" +
                "                            \"enum\": [{\n" +
                "                                     \"Gynecology-TCT\": [\"(宫颈TCT)\", [\"低级别鳞状上皮内病变(LSIL)\", null]]\n" +
                "                            }],\n" +
                "                            \"Loading\": {\n" +
                "                                     \"life\": null,\n" +
                "                                     \"ci\": null,\n" +
                "                                     \"accidentaldeath\": null,\n" +
                "                                     \"medexhosp\": null,\n" +
                "                                     \"medexnonhosp\": null\n" +
                "                            }\n" +
                "                   },\n" +
                "                   \"Pass\": {\n" +
                "                            \"enum\": [{\n" +
                "                                     \"Stomatology-periodontal\": [\"(牙周)\", [\"舌侧牙结石II°牙龈萎缩龈缘上牙体表面可见淡黄色附着物,质地柔\", null]]\n" +
                "                            }],\n" +
                "                            \"Loading\": {\n" +
                "                                     \"life\": 0,\n" +
                "                                     \"ci\": 0,\n" +
                "                                     \"accidentaldeath\": 0,\n" +
                "                                     \"medexhosp\": 0,\n" +
                "                                     \"medexnonhosp\": 0\n" +
                "                            }\n" +
                "                   },\n" +
                "                   \"OtherImpairment\": {\n" +
                "                            \"enum\": [{\n" +
                "                                     \"Ophthalmology-nakedvision_l\": [\"(裸眼视力（左眼）)\", [\n" +
                "                                               [4.0, 0.1],\n" +
                "                                               [0.12, 2.0, 4.1, 5.3]\n" +
                "                                     ]]\n" +
                "                            }, {\n" +
                "                                     \"Ophthalmology-nakedvision_r\": [\"(裸眼视力（右眼）)\", [\n" +
                "                                               [0.08],\n" +
                "                                               [0.12, 2.0, 4.1, 5.3]\n" +
                "                                     ]]\n" +
                "                            }, {\n" +
                "                                     \"Ultrasonography-gallbladderconclusion\": [\"(胆囊彩超)\", \"胆囊结石\"]\n" +
                "                            }],\n" +
                "                            \"Loading\": {\n" +
                "                                     \"life\": null,\n" +
                "                                     \"ci\": null,\n" +
                "                                     \"accidentaldeath\": null,\n" +
                "                                     \"medexhosp\": null,\n" +
                "                                     \"medexnonhosp\": null\n" +
                "                            }\n" +
                "                   },\n" +
                "                   \"LiverImpairment\": {\n" +
                "                            \"enum\": [{\n" +
                "                                     \"Ultrasonography-liverconclusion\": [\"(肝脏彩超)\", \"脂肪肝（轻度）\\n\"]\n" +
                "                            }],\n" +
                "                            \"Loading\": {\n" +
                "                                     \"life\": 0,\n" +
                "                                     \"ci\": 0,\n" +
                "                                     \"accidentaldeath\": 0,\n" +
                "                                     \"medexhosp\": 0,\n" +
                "                                     \"medexnonhosp\": 0\n" +
                "                            }\n" +
                "                   }\n" +
                "         }\n" +
                "}\n";


        final Map resultDto = JacksonUtil.parseObject(json, Map.class);

        System.out.println(resultDto);

        final Map<String, Object> details = (Map<String, Object>) resultDto.get("Details");


        JSONArray exceptionArray = new JSONArray();
        for (String fKey : details.keySet()) {
            final Map<String, Object> exceptionMap = (Map<String, Object>) details.get(fKey);
            final List<Map<String, Object>> enums = (List<Map<String, Object>>) exceptionMap.get("enum");
            for (Map<String, Object> anEnum : enums) {
                final Collection<Object> values = anEnum.values();
                for (Object value : values) {
                    List vList = (List) value;
                    final String indicatorName = vList.stream().filter(v -> v instanceof String).map(Object::toString).collect(Collectors.joining("-")).toString().replaceAll("\n", "");
                    final String indicatorReason = vList.stream().filter(v -> v instanceof List).map(v -> {
                        List reasons = (List) v;
                        reasons.remove(null);
                        return reasons.toString();
                    }).collect(Collectors.joining("-")).toString();
                    JSONObject exceptionJson = new JSONObject();
                    exceptionJson.putOpt("name", indicatorName);
                    exceptionJson.putOpt("value", indicatorReason);
                    exceptionArray.add(exceptionJson);
                }
            }
        }

        System.out.println(exceptionArray.toString());

    }
}
