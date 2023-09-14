package com.datasource.leyue;

import com.aviator.V003002.icdconvert.DsIcdCodeAndScoreConvert;
import com.datasource.DsUnifiedDetail;
import com.datasource.util.DsDetailDealUtil;
import com.datasource.util.IcdCodeAndScoreConvertUtils;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LeyueDeal {

    public static void main(String[] args) {
//        String leyueStr = "[{\"medicalNum\":\"202159001_1\",\"medicalType\":\"21\",\"treatDate\":\"20210824\",\"credentialType\":\"01\",\"credentialNum\":\"A6oXWgFkz8GQob9Dkat1Pnt8M2+xbhRDTgsvH1qAS1Q=\",\"name\":\"y8EBp9ikUfFb9V8iqP8bLg==\",\"dischDate\":\"20210901\",\"normInHosDiagnosisCode\":\"S22.000x003\",\"normInHosDiagnosisName\":\"胸9、12椎压缩性骨折\",\"diagnosisList\":[{\"diseaseCode\":\"M81.900\",\"diseaseName\":\"骨质疏松\"}],\"hid\":\"2w0D2E9noO6\",\"hospitalizedNum\":null,\"sumMoney\":\"37998.98\",\"hName\":\"长春骨伤医院（经开区）\"}]";
        String leyueStr = "[{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20220221\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_12\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":26699.62,\"normInHosDiagnosisCode\":\"Z51.103\",\"normInHosDiagnosisName\":\"恶性肿瘤维持性化学治疗\",\"treatDate\":\"20220207\",\"diagnosisList\":[{\"diseaseCode\":\"Z51.801\",\"diseaseName\":\"恶性肿瘤靶向治疗\"},{\"diseaseCode\":\"C22.900\",\"diseaseName\":\"肝恶性肿瘤\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.608\",\"diseaseName\":\"肝炎后肝硬化\"},{\"diseaseCode\":\"C77.205\",\"diseaseName\":\"腹膜后淋巴结继发恶性肿瘤\"},{\"diseaseCode\":\"K72.100\",\"diseaseName\":\"慢性肝衰竭\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20210402\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_8\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":23532.47,\"normInHosDiagnosisCode\":\"Z51.801\",\"normInHosDiagnosisName\":\"恶性肿瘤靶向治疗\",\"treatDate\":\"20210329\",\"diagnosisList\":[{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20201104\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_4\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":29949.71,\"normInHosDiagnosisCode\":\"Z51.800x095\",\"normInHosDiagnosisName\":\"恶性肿瘤免疫治疗\",\"treatDate\":\"20201101\",\"diagnosisList\":[{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20200731\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_1\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":21402.47,\"normInHosDiagnosisCode\":\"Z51.800x095\",\"normInHosDiagnosisName\":\"恶性肿瘤免疫治疗\",\"treatDate\":\"20200729\",\"diagnosisList\":[{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"松原市中心医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20200706\",\"hName\":\"松原市中心医院\",\"hid\":\"k7Ll920uD5x\",\"hospitalizedNum\":null,\"medicalNum\":\"0415639_1\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":7571.0,\"normInHosDiagnosisCode\":\"K74.602\",\"normInHosDiagnosisName\":\"肝炎后肝硬化 乙型\",\"treatDate\":\"20200627\",\"diagnosisList\":[{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"肝功能失代偿期\"},{\"diseaseCode\":\"R18.x00\",\"diseaseName\":\"肝细胞癌术后\"},{\"diseaseCode\":\"Z54.001\",\"diseaseName\":\"肝细胞癌术后\"},{\"diseaseCode\":\"Z98.800\",\"diseaseName\":\"胆管癌术后\"},{\"diseaseCode\":\"K72.100\",\"diseaseName\":\"慢性肝衰竭\"},{\"diseaseCode\":\"K76.804\",\"diseaseName\":\"肝内实性结节\"},{\"diseaseCode\":\"Z98.800\",\"diseaseName\":null},{\"diseaseCode\":\"D64.900\",\"diseaseName\":\"贫血\"}]},{\"hname\":\"松原市中心医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20220801\",\"hName\":\"松原市中心医院\",\"hid\":\"k7Ll920uD5x\",\"hospitalizedNum\":null,\"medicalNum\":\"6104204_3\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":8793.0,\"normInHosDiagnosisCode\":\"K74.600\",\"normInHosDiagnosisName\":\"肝炎后肝硬化 乙型 肝功能代偿期\",\"treatDate\":\"20220722\",\"diagnosisList\":[{\"diseaseCode\":\"E87.102\",\"diseaseName\":null},{\"diseaseCode\":\"E77.801\",\"diseaseName\":\"低蛋白血症\"},{\"diseaseCode\":\"Z85.000\",\"diseaseName\":\"肝细胞癌、胆管癌术后\"},{\"diseaseCode\":\"C77.200\",\"diseaseName\":\"腹腔多发淋巴结转移\"},{\"diseaseCode\":\"K31.904\",\"diseaseName\":\"急性胃黏膜病变\"},{\"diseaseCode\":\"E87.600\",\"diseaseName\":\"电解质紊乱-低钾 低铁 低磷 低钠血症\"},{\"diseaseCode\":\"E83.100\",\"diseaseName\":null},{\"diseaseCode\":\"E83.304\",\"diseaseName\":null}]},{\"hname\":\"吉林大学第一医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20200624\",\"hName\":\"吉林大学第一医院\",\"hid\":\"3uv76tsfsqI\",\"hospitalizedNum\":null,\"medicalNum\":\"02145123_1\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":77044.18,\"normInHosDiagnosisCode\":\"C22.001\",\"normInHosDiagnosisName\":\"肝恶性细胞瘤\",\"treatDate\":\"20200608\",\"diagnosisList\":[{\"diseaseCode\":\"C77.900x001\",\"diseaseName\":\"淋巴结继发恶性肿瘤\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"N20.000\",\"diseaseName\":\"肾结石\"},{\"diseaseCode\":\"K74.100\",\"diseaseName\":\"肝硬化\"},{\"diseaseCode\":\"K76.602\",\"diseaseName\":\"特发性门脉高压\"},{\"diseaseCode\":\"R18.x00x005\",\"diseaseName\":\"腹腔积液\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20201204\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_5\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":62234.2,\"normInHosDiagnosisCode\":\"Z51.800x095\",\"normInHosDiagnosisName\":\"恶性肿瘤免疫治疗\",\"treatDate\":\"20201201\",\"diagnosisList\":[{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20210205\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_7\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":77628.75,\"normInHosDiagnosisCode\":\"Z51.801\",\"normInHosDiagnosisName\":\"恶性肿瘤靶向治疗\",\"treatDate\":\"20210131\",\"diagnosisList\":[{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20221012\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_15\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":166595.55,\"normInHosDiagnosisCode\":\"Z51.003\",\"normInHosDiagnosisName\":\"恶性肿瘤放射治疗\",\"treatDate\":\"20220824\",\"diagnosisList\":[{\"diseaseCode\":\"E79.001\",\"diseaseName\":\"高尿酸血症\"},{\"diseaseCode\":\"J32.000x001\",\"diseaseName\":\"低蛋白血症\"},{\"diseaseCode\":\"E77.801\",\"diseaseName\":\"低蛋白血症\"},{\"diseaseCode\":\"D75.800x008\",\"diseaseName\":\"放疗后骨髓抑制\"},{\"diseaseCode\":\"Z51.801\",\"diseaseName\":\"恶性肿瘤靶向治疗\"},{\"diseaseCode\":\"C77.205\",\"diseaseName\":\"腹膜后淋巴结继发恶性肿瘤\"},{\"diseaseCode\":\"C22.900\",\"diseaseName\":\"肝恶性肿瘤\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.608\",\"diseaseName\":\"肝炎后肝硬化\"},{\"diseaseCode\":\"K72.100\",\"diseaseName\":\"慢性肝衰竭\"},{\"diseaseCode\":\"D73.100\",\"diseaseName\":\"脾功能亢进\"}]},{\"hname\":\"松原市中心医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20200605\",\"hName\":\"松原市中心医院\",\"hid\":\"k7Ll920uD5x\",\"hospitalizedNum\":null,\"medicalNum\":\"0413968_1\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":5058.0,\"normInHosDiagnosisCode\":\"K74.602\",\"normInHosDiagnosisName\":\"肝炎后肝硬化 乙型\",\"treatDate\":\"20200602\",\"diagnosisList\":[{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"肝功能失代偿期\"},{\"diseaseCode\":\"R93.203\",\"diseaseName\":\"占位性病变\"},{\"diseaseCode\":\"R93.500\",\"diseaseName\":\"占位性病变\"},{\"diseaseCode\":\"K29.300\",\"diseaseName\":\"慢性非萎缩性胃炎\"},{\"diseaseCode\":\"K63.817\",\"diseaseName\":\"直肠乙状结肠炎\"},{\"diseaseCode\":\"N20.000\",\"diseaseName\":\"双肾结石\"},{\"diseaseCode\":\"K72.100\",\"diseaseName\":\"慢性肝衰竭\"},{\"diseaseCode\":\"R93.500\",\"diseaseName\":\"肝门区及腹膜后\"},{\"diseaseCode\":\"K81.000\",\"diseaseName\":\"急性胆囊炎\"},{\"diseaseCode\":\"K31.703\",\"diseaseName\":\"胃多发息肉\"},{\"diseaseCode\":\"K63.504\",\"diseaseName\":\"结肠多发息肉\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20200902\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_2\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":28407.28,\"normInHosDiagnosisCode\":\"Z51.800x095\",\"normInHosDiagnosisName\":\"恶性肿瘤免疫治疗\",\"treatDate\":\"20200830\",\"diagnosisList\":[{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"松原市中心医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20200828\",\"hName\":\"松原市中心医院\",\"hid\":\"k7Ll920uD5x\",\"hospitalizedNum\":null,\"medicalNum\":\"6009246_1\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":3005.0,\"normInHosDiagnosisCode\":\"K74.602\",\"normInHosDiagnosisName\":\"肝炎后肝硬化 乙型 肝功能失代偿期\",\"treatDate\":\"20200825\",\"diagnosisList\":[{\"diseaseCode\":\"E77.801\",\"diseaseName\":\"低蛋白血症\"},{\"diseaseCode\":\"Z98.800\",\"diseaseName\":\"肝细胞癌、胆管癌术后\"}]},{\"hname\":\"吉林大学第一医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20200729\",\"hName\":\"吉林大学第一医院\",\"hid\":\"3uv76tsfsqI\",\"hospitalizedNum\":null,\"medicalNum\":\"02145123_2\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":31289.15,\"normInHosDiagnosisCode\":\"C22.000\",\"normInHosDiagnosisName\":\"肝细胞癌\",\"treatDate\":\"20200721\",\"diagnosisList\":[{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"松原市中心医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20210601\",\"hName\":\"松原市中心医院\",\"hid\":\"k7Ll920uD5x\",\"hospitalizedNum\":null,\"medicalNum\":\"6047048_2\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":6265.0,\"normInHosDiagnosisCode\":\"K74.602\",\"normInHosDiagnosisName\":\"肝炎后肝硬化 乙型 肝功能失代偿期\",\"treatDate\":\"20210526\",\"diagnosisList\":[{\"diseaseCode\":\"K63.817\",\"diseaseName\":\"直肠、乙状结肠炎\"},{\"diseaseCode\":\"K63.500\",\"diseaseName\":null},{\"diseaseCode\":\"K62.100\",\"diseaseName\":null},{\"diseaseCode\":\"E87.600\",\"diseaseName\":\"低钾血症\"},{\"diseaseCode\":\"E83.401\",\"diseaseName\":null},{\"diseaseCode\":\"E83.304\",\"diseaseName\":null},{\"diseaseCode\":\"N20.000\",\"diseaseName\":\"左肾结石\"},{\"diseaseCode\":\"R18.x00\",\"diseaseName\":\"腹腔积液\"},{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":null,\"diseaseName\":\"脾功能亢进\"},{\"diseaseCode\":null,\"diseaseName\":\"门12高压\"},{\"diseaseCode\":\"N39.000\",\"diseaseName\":\"泌尿道感染\"},{\"diseaseCode\":\"K29.500\",\"diseaseName\":\"慢性非萎缩性胃炎\"}]},{\"hname\":\"吉林大学第一医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20200914\",\"hName\":\"吉林大学第一医院\",\"hid\":\"3uv76tsfsqI\",\"hospitalizedNum\":null,\"medicalNum\":\"02145123_3\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":27380.11,\"normInHosDiagnosisCode\":\"C22.001\",\"normInHosDiagnosisName\":\"肝恶性细胞瘤\",\"treatDate\":\"20200907\",\"diagnosisList\":[{\"diseaseCode\":\"Z51.800x095\",\"diseaseName\":\"恶性肿瘤免疫治疗\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20220708\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_14\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":74147.4,\"normInHosDiagnosisCode\":\"Z51.800x092\",\"normInHosDiagnosisName\":\"恶性肿瘤介入治疗\",\"treatDate\":\"20220627\",\"diagnosisList\":[{\"diseaseCode\":\"Z51.801\",\"diseaseName\":\"恶性肿瘤靶向治疗\"},{\"diseaseCode\":\"C22.900\",\"diseaseName\":\"肝恶性肿瘤\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.608\",\"diseaseName\":\"肝炎后肝硬化\"},{\"diseaseCode\":\"C77.205\",\"diseaseName\":\"腹膜后淋巴结继发恶性肿瘤\"},{\"diseaseCode\":\"K72.100\",\"diseaseName\":\"慢性肝衰竭\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20220120\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_11\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":55685.92,\"normInHosDiagnosisCode\":\"Z51.103\",\"normInHosDiagnosisName\":\"恶性肿瘤维持性化学治疗\",\"treatDate\":\"20220106\",\"diagnosisList\":[{\"diseaseCode\":\"Z51.801\",\"diseaseName\":\"恶性肿瘤靶向治疗\"},{\"diseaseCode\":\"C22.900\",\"diseaseName\":\"肝恶性肿瘤\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.608\",\"diseaseName\":\"肝炎后肝硬化\"},{\"diseaseCode\":\"C77.205\",\"diseaseName\":\"腹膜后淋巴结继发恶性肿瘤\"},{\"diseaseCode\":\"K72.100\",\"diseaseName\":\"慢性肝衰竭\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20220315\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_13\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":16838.75,\"normInHosDiagnosisCode\":\"Z51.103\",\"normInHosDiagnosisName\":\"恶性肿瘤维持性化学治疗\",\"treatDate\":\"20220308\",\"diagnosisList\":[{\"diseaseCode\":\"Z51.801\",\"diseaseName\":\"恶性肿瘤靶向治疗\"},{\"diseaseCode\":\"C22.900\",\"diseaseName\":\"肝恶性肿瘤\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.608\",\"diseaseName\":\"肝炎后肝硬化\"},{\"diseaseCode\":\"C77.205\",\"diseaseName\":\"腹膜后淋巴结继发恶性肿瘤\"},{\"diseaseCode\":\"K72.100\",\"diseaseName\":\"慢性肝衰竭\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20211223\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_10\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":20741.32,\"normInHosDiagnosisCode\":\"Z51.801\",\"normInHosDiagnosisName\":\"恶性肿瘤靶向治疗\",\"treatDate\":\"20211220\",\"diagnosisList\":[{\"diseaseCode\":\"Z51.800x095\",\"diseaseName\":\"恶性肿瘤免疫治疗\"},{\"diseaseCode\":\"C22.900\",\"diseaseName\":\"肝恶性肿瘤\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.608\",\"diseaseName\":\"肝炎后肝硬化\"},{\"diseaseCode\":\"C77.205\",\"diseaseName\":\"腹膜后淋巴结继发恶性肿瘤\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20200929\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_3\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":27535.53,\"normInHosDiagnosisCode\":\"Z51.800x095\",\"normInHosDiagnosisName\":\"恶性肿瘤免疫治疗\",\"treatDate\":\"20200927\",\"diagnosisList\":[{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20210712\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_9\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":27844.54,\"normInHosDiagnosisCode\":\"Z51.801\",\"normInHosDiagnosisName\":\"恶性肿瘤靶向治疗\",\"treatDate\":\"20210707\",\"diagnosisList\":[{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20210115\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_6\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":75891.95,\"normInHosDiagnosisCode\":\"Z51.800x095\",\"normInHosDiagnosisName\":\"恶性肿瘤免疫治疗\",\"treatDate\":\"20210106\",\"diagnosisList\":[{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.602\",\"diseaseName\":\"乙型肝炎后肝硬化失代偿期\"}]},{\"hname\":\"吉林省肿瘤医院\",\"credentialNum\":\"78facHFdotCV9H+vaSjUzOP5+5mEV0x7Vd2Flv6Ix7k=\",\"credentialType\":\"01\",\"dischDate\":\"20230112\",\"hName\":\"吉林省肿瘤医院\",\"hid\":\"l4FIU8Nm1wo\",\"hospitalizedNum\":null,\"medicalNum\":\"X10133915_16\",\"medicalType\":\"21\",\"name\":\"ZLOAffOsqnA1kytfXd/UZA==\",\"sumMoney\":249150.82,\"normInHosDiagnosisCode\":\"Z51.003\",\"normInHosDiagnosisName\":\"恶性肿瘤放射治疗\",\"treatDate\":\"20221115\",\"diagnosisList\":[{\"diseaseCode\":\"B18.107\",\"diseaseName\":\"慢性乙型病毒性肝炎\"},{\"diseaseCode\":\"K74.608\",\"diseaseName\":\"脾功能亢进\"},{\"diseaseCode\":\"D73.100\",\"diseaseName\":\"脾功能亢进\"},{\"diseaseCode\":\"K72.100\",\"diseaseName\":\"慢性肝衰竭\"},{\"diseaseCode\":\"R91.x02\",\"diseaseName\":\"肺肿物\"},{\"diseaseCode\":\"K43.902\",\"diseaseName\":\"腹壁疝\"},{\"diseaseCode\":\"E77.801\",\"diseaseName\":\"低蛋白血症\"},{\"diseaseCode\":\"E87.600\",\"diseaseName\":\"低钾血症\"},{\"diseaseCode\":\"Z51.800x092\",\"diseaseName\":\"恶性肿瘤介入治疗\"},{\"diseaseCode\":\"Z51.801\",\"diseaseName\":\"恶性肿瘤靶向治疗\"},{\"diseaseCode\":\"C77.007\",\"diseaseName\":\"锁骨上淋巴结继发恶性肿瘤\"},{\"diseaseCode\":\"C77.103\",\"diseaseName\":\"纵隔淋巴结继发恶性肿瘤\"},{\"diseaseCode\":\"C22.000\",\"diseaseName\":\"肝细胞癌\"},{\"diseaseCode\":\"C78.700x011\",\"diseaseName\":\"肝继发恶性肿瘤\"},{\"diseaseCode\":\"C77.205\",\"diseaseName\":\"腹膜后淋巴结继发恶性肿瘤\"}]}]\n";

        final List<DataDTO> dataDTOS = JacksonUtil.parseList(leyueStr, DataDTO.class);

        final List<DsUnifiedDetail> unifiedDetailList = buildDsUnifiedDetail(dataDTOS);

        System.out.println(JacksonUtil.toJsonStr(unifiedDetailList));

        final DsDetailDealUtil.DsV3UnifiedRuleParam unifiedRuleParam = DsDetailDealUtil.buildUnifiedRuleParam(unifiedDetailList);
    }

    private static final String UN_MATCH_NAME = "未匹配上ICD";

    public static List<DsUnifiedDetail> buildDsUnifiedDetail(List<DataDTO> dataDTOS ) {
        List<DsUnifiedDetail> unifiedDetailList = new ArrayList<>();
        dataDTOS.forEach(s -> {
            DsUnifiedDetail dsUnifiedDetail = new DsUnifiedDetail();
            List<String> icdCodeList = new ArrayList<>();
            List<String> icdNameList = new ArrayList<>();
            icdCodeList.add(s.getNormInHosDiagnosisCode());
            icdNameList.add(s.getNormInHosDiagnosisName());
            final List<DataDTO.DiagnosisListDTO> diagnosisList = s.getDiagnosisList();
            if (diagnosisList != null && !diagnosisList.isEmpty()) {
                diagnosisList.forEach(x -> icdCodeList.add(StringUtils.isNotBlank(x.getDiseaseCode()) ? x.getDiseaseCode() : UN_MATCH_NAME));
                diagnosisList.forEach(x -> icdNameList.add(x.getDiseaseName()));
            }

            final String icdCode = icdCodeList.stream().filter(StringUtils::isNotBlank).map(x -> {
                if (!UN_MATCH_NAME.equals(x) && x.length() > 3) {
                    return x.substring(0, 3);
                }
                return x;
            }).collect(Collectors.joining("/"));

            final String icdScore = icdCodeList.stream().filter(StringUtils::isNotBlank).map(DsIcdCodeAndScoreConvert::getIcdScoreByCode).collect(Collectors.joining("/"));
            final String icdName = String.join("/", icdNameList);

            if (s.getTreatDate() != null) {
                dsUnifiedDetail.setClinicDate(LocalDate.parse(s.getTreatDate(), DateTimeFormatter.ofPattern("yyyyMMdd")).toString());
            }
            dsUnifiedDetail.setMedicalType("21".equals(s.getMedicalType()) ? "住院" : "门诊");

            if ("21".equals(s.getMedicalType()) && s.getDischDate() != null) {
                dsUnifiedDetail.setDischDate("21".equals(s.getMedicalType()) ? LocalDate.parse(s.getDischDate(), DateTimeFormatter.ofPattern("yyyyMMdd")).toString() : null);
            }

            dsUnifiedDetail.setDiagnosticName(icdName);
            dsUnifiedDetail.setDiagnosticCode(icdCode);
            dsUnifiedDetail.setDiagnosticScore(icdScore);
            dsUnifiedDetail.setHospitalName(s.gethName());
            dsUnifiedDetail.setHospitalCode(s.getHid());
            dsUnifiedDetail.setCost(s.getSumMoney());
            unifiedDetailList.add(dsUnifiedDetail);
        });

        return unifiedDetailList;
    }



    private static boolean isCurrentYear(LocalDate now, Integer year, String startDateStr) {
        //就诊日期
        final LocalDate clinicDate = LocalDate.parse(startDateStr, DateTimeFormatter.ofPattern("yyyyMMdd"));

        //判断是否为 year内
        final LocalDate yearDate = now.minusYears(year);

        return clinicDate.isAfter(yearDate);
    }


    public static class LeYueRuleParam {

        private String hospitalIcdScore;
        private String hospitalCostScore;
        private String hospitalHospitalScore;

        private String outpatientIcdScore;
        private String outpatientCostScore;
        private String outpatientHospitalScore;

        public String getHospitalIcdScore() {
            return hospitalIcdScore;
        }

        public void setHospitalIcdScore(String hospitalIcdScore) {
            this.hospitalIcdScore = hospitalIcdScore;
        }

        public String getHospitalCostScore() {
            return hospitalCostScore;
        }

        public void setHospitalCostScore(String hospitalCostScore) {
            this.hospitalCostScore = hospitalCostScore;
        }

        public String getHospitalHospitalScore() {
            return hospitalHospitalScore;
        }

        public void setHospitalHospitalScore(String hospitalHospitalScore) {
            this.hospitalHospitalScore = hospitalHospitalScore;
        }

        public String getOutpatientIcdScore() {
            return outpatientIcdScore;
        }

        public void setOutpatientIcdScore(String outpatientIcdScore) {
            this.outpatientIcdScore = outpatientIcdScore;
        }

        public String getOutpatientCostScore() {
            return outpatientCostScore;
        }

        public void setOutpatientCostScore(String outpatientCostScore) {
            this.outpatientCostScore = outpatientCostScore;
        }

        public String getOutpatientHospitalScore() {
            return outpatientHospitalScore;
        }

        public void setOutpatientHospitalScore(String outpatientHospitalScore) {
            this.outpatientHospitalScore = outpatientHospitalScore;
        }
    }

}
