package com.qixiangyun;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.google.common.collect.Maps;
import com.util.JacksonUtil;
import org.apache.logging.log4j.util.Base64Util;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class QiXiangYunCZPJDeal {
    public static QiXiangYunCZPJDetail dealCZPJDetail(List<QiXiangYunCZPJRes.DataDTO> dataDTOS) {
        if (dataDTOS == null || dataDTOS.isEmpty()) {
            return null;
        }
        try {
            QiXiangYunCZPJRes.DataDTO dataDTO = dataDTOS.get(0);
            QiXiangYunCZPJDetail qiXiangYunCZPJDetail = new QiXiangYunCZPJDetail();
            qiXiangYunCZPJDetail.setFpdm(dataDTO.getFpdm());
            qiXiangYunCZPJDetail.setFphm(dataDTO.getFphm());
            qiXiangYunCZPJDetail.setKprq(dataDTO.getKprq());
            qiXiangYunCZPJDetail.setPjje(dataDTO.getJe() != null ? dataDTO.getJe().toString() : "");
            qiXiangYunCZPJDetail.setJym(dataDTO.getJym());
            qiXiangYunCZPJDetail.setJshj(dataDTO.getJshj() != null ? dataDTO.getJshj().toString() : "");


            QiXiangYunCZPJRes.DataDTO.SecondDataDTO secondDataDTO = dataDTO.getData();

            if (secondDataDTO != null) {
                qiXiangYunCZPJDetail.setTyshxydm(secondDataDTO.getJkrnsrsbh());
                qiXiangYunCZPJDetail.setSkr(secondDataDTO.getSkr());
                qiXiangYunCZPJDetail.setJkr(secondDataDTO.getJkr());
                qiXiangYunCZPJDetail.setFhr(secondDataDTO.getFhr());
                qiXiangYunCZPJDetail.setPjmc(secondDataDTO.getPjmc());
                qiXiangYunCZPJDetail.setSkdw(secondDataDTO.getSkdw());
                qiXiangYunCZPJDetail.setChflag(secondDataDTO.getCh());

                qiXiangYunCZPJDetail.setKprq(secondDataDTO.getKprq());

                List<QiXiangYunCZPJRes.DataDTO.SecondDataDTO.QtxxDTO> qtxx = secondDataDTO.getQtxx();
                if (qtxx != null && !qtxx.isEmpty()) {
                    Map<String, String> otherInfoMap = Maps.newLinkedHashMap();
                    for (String otherInfoKey : QiXiangYunCZPJDetail.OTHER_INFO_KEYS) {
                        otherInfoMap.put(otherInfoKey, "");
                        for (QiXiangYunCZPJRes.DataDTO.SecondDataDTO.QtxxDTO qtxxDTO : qtxx) {
                            if (otherInfoKey.equals(qtxxDTO.getEn())) {
                                otherInfoMap.put(otherInfoKey, qtxxDTO.getValue());
                            }
                        }
                        qiXiangYunCZPJDetail.setOtherInfo(otherInfoMap);
                    }

                    List<QiXiangYunCZPJRes.DataDTO.SecondDataDTO.XmmxDTO> xmmx = secondDataDTO.getXmmx();
                    if (xmmx != null && !xmmx.isEmpty()) {
                        List<QiXiangYunCZPJDetail.QiXiangYunCZPJDetailItem> pjList = xmmx.stream().map(x -> {
                            QiXiangYunCZPJDetail.QiXiangYunCZPJDetailItem item = new QiXiangYunCZPJDetail.QiXiangYunCZPJDetailItem();
                            item.setXmmc(x.getXmmc());
                            item.setXmje(x.getJe());
                            item.setBz(x.getBz());
                            return item;
                        }).collect(Collectors.toList());
                        qiXiangYunCZPJDetail.setPjList(pjList);
                    }

                }

                List<QiXiangYunCZPJRes.DataDTO.SecondDataDTO.XmqdDTO> xmqd = secondDataDTO.getXmqd();
                if (xmqd != null && !xmqd.isEmpty()) {
                    List<QiXiangYunCZPJDetail.QiXiangYunCZPJMedicalItem> ylsfList = xmqd.stream().map(x -> {
                        QiXiangYunCZPJDetail.QiXiangYunCZPJMedicalItem ylsf = new QiXiangYunCZPJDetail.QiXiangYunCZPJMedicalItem();
                        ylsf.setXmmc(x.getXmmc());

                        if (StrUtil.isNotBlank(x.getDj())) {
                            ylsf.setXmdj(x.getDj());
                            ylsf.setZje(x.getJe());
                        } else {
                            ylsf.setXmdj(x.getJe());
                            // 计算金额
                            if (StrUtil.isNotBlank(x.getSl()) && StrUtil.isNotBlank(x.getJe())) {
                                ylsf.setZje(new BigDecimal(x.getJe()).multiply(new BigDecimal(x.getSl())).toPlainString());
                            }
                        }
                        ylsf.setXmsl(x.getSl());
                        ylsf.setSldw(x.getDw());
                        ylsf.setBz(x.getBz());
                        return ylsf;
                    }).collect(Collectors.toList());
                    qiXiangYunCZPJDetail.setYlsfList(ylsfList);
                }
            }
            return qiXiangYunCZPJDetail;
        } catch (Exception e) {
            throw new RuntimeException("解析数据失败", e);
        }
    }

    public static void main(String[] args) {
        String str = "{\"reqId\":\"7048919a4975400987ef53440ac65c88\",\"code\":\"2000\",\"success\":true,\"message\":null,\"data\":[{\"customReqId\":\"10XXXXXc0c3dd7b781d4930834f20d17e8893a5\",\"data\":{\"bswjInfo\":{\"fileType\":\"pdf\",\"fileUrl\":\"http://qxy-oss-robot-product.qixiangyun.com/ARCHIVE/b91383cc-e60b-454d-a281-dd988f13995b.pdf?OSSAccessKeyId=LTAI5tMHcomKiHbKRhS2uU8X&Expires=1775300884&Signature=diCRAacidqt5DrJO/4ofrt1ZCIY%3D\"},\"bz\":\"\",\"ch\":\"01\",\"chrq\":\"\",\"chsj\":\"\",\"chyy\":\"\",\"czbmyz\":\"\",\"czbmyzbh\":\"\",\"detailUrl\":\"\",\"dy\":\"01\",\"fhr\":\"zzj\",\"fileId\":null,\"fpdm\":\"11060124\",\"fphm\":\"0220722337\",\"jehj\":\"1247.49\",\"jehjcn\":\"壹仟贰佰肆拾柒圆肆角玖分\",\"jkr\":\"张洁\",\"jkrnsrsbh\":\"110108********2240\",\"jym\":\"9fdf9c\",\"kprq\":\"20250227\",\"pjmc\":\"北京市医疗门诊收费票据（电子）\",\"qtxx\":[{\"cn\":\"业务流水号\",\"en\":\"ywlsh\",\"value\":\"E9G420250227181909979OP5277426\"},{\"cn\":\"门诊号\",\"en\":\"mzh\",\"value\":\"0000254707\"},{\"cn\":\"就诊日期\",\"en\":\"jzrq\",\"value\":\"20250227\"},{\"cn\":\"医疗机构类型\",\"en\":\"yljglx\",\"value\":\"综合医院\"},{\"cn\":\"医保类型\",\"en\":\"yblx\",\"value\":\"城镇职工\"},{\"cn\":\"医保编号\",\"en\":\"ybbh\",\"value\":\"10158721801S\"},{\"cn\":\"性别\",\"en\":\"xb\",\"value\":\"女\"},{\"cn\":\"医保统筹金支付\",\"en\":\"ybtcjzf\",\"value\":\"0.00\"},{\"cn\":\"其他支付\",\"en\":\"qtzf\",\"value\":\"1059.05\"},{\"cn\":\"个人账户支付\",\"en\":\"grzhzf\",\"value\":\"0.00\"},{\"cn\":\"个人现金支付\",\"en\":\"grxjzf\",\"value\":\"188.44\"},{\"cn\":\"个人自付\",\"en\":\"grzf\",\"value\":\"188.44\"},{\"cn\":\"个人自费\",\"en\":\"grzfe\",\"value\":\"0.00\"},{\"cn\":\"自付一\",\"en\":\"zf1\",\"value\":\"186.89\"},{\"cn\":\"门诊大额支付\",\"en\":\"mzdezf\",\"value\":\"872.16\"},{\"cn\":\"大病保障支付\",\"en\":\"dbbzzf\",\"value\":\"0.00\"},{\"cn\":\"年度大病保障范围内\",\"en\":\"nddbbzfwn\",\"value\":\"1599.78\"},{\"cn\":\"自付二\",\"en\":\"zf2\",\"value\":\"1.55\"},{\"cn\":\"退休补充支付\",\"en\":\"txbczf\",\"value\":\"186.89\"},{\"cn\":\"医疗救助门诊支付\",\"en\":\"yljzmzzf\",\"value\":\"0.00\"},{\"cn\":\"年度门诊大额支付\",\"en\":\"ndmzdezf\",\"value\":\"1263.89登记号\"},{\"cn\":\"残军补助支付\",\"en\":\"cjbzzf\",\"value\":\"0.00\"},{\"cn\":\"医保范围内\",\"en\":\"ybfwn\",\"value\":\"1245.94\"},{\"cn\":\"年度医保范围内\",\"en\":\"ndybfwn\",\"value\":\"3105.55\"},{\"cn\":\"单位补充[原公疗]\",\"en\":\"dwbcygl\",\"value\":\"0.00\"},{\"cn\":\"医保交易流水号\",\"en\":\"ybjylsh\",\"value\":\"291510010P250227002907\"},{\"cn\":\"医保已结\",\"en\":\"ybyj\",\"value\":\"\"}],\"rz\":\"\",\"skdw\":\"北京中医医院延庆医院（北京市延庆区中医医院）\",\"skr\":\"zzj\",\"xmmx\":[{\"bz\":\"无自付\",\"dj\":null,\"dw\":\"次\",\"flzf\":null,\"ggbz\":null,\"je\":\"539.00\",\"sl\":\"7\",\"xmbh\":null,\"xmmc\":\"腰椎间盘突出推拿治疗\",\"xmxh\":null,\"zf\":null,\"zfblv\":null,\"zfje\":null,\"zflx\":null},{\"bz\":\"无自付\",\"dj\":null,\"dw\":\"次\",\"flzf\":null,\"ggbz\":null,\"je\":\"245.00\",\"sl\":\"7\",\"xmbh\":null,\"xmmc\":\"骶髂关节紊乱症推拿治疗\",\"xmxh\":null,\"zf\":null,\"zfblv\":null,\"zfje\":null,\"zflx\":null},{\"bz\":\"无自付\",\"dj\":null,\"dw\":\"次\",\"flzf\":null,\"ggbz\":null,\"je\":\"378.00\",\"sl\":\"7\",\"xmbh\":null,\"xmmc\":\"特殊手法针刺\",\"xmxh\":null,\"zf\":null,\"zfblv\":null,\"zfje\":null,\"zflx\":null},{\"bz\":\"无自付\",\"dj\":null,\"dw\":\"每个照\",\"flzf\":null,\"ggbz\":null,\"je\":\"70.00\",\"sl\":\"7\",\"xmbh\":null,\"xmmc\":\"红外线局部照射治疗\",\"xmxh\":null,\"zf\":null,\"zfblv\":null,\"zfje\":null,\"zflx\":null},{\"bz\":\"有自付射区\",\"dj\":null,\"dw\":\"片\",\"flzf\":null,\"ggbz\":null,\"je\":\"15.49\",\"sl\":\"100\",\"xmbh\":null,\"xmmc\":\"甲钴胺片(中标)(弥可保)【0.5mg*100t】\",\"xmxh\":null,\"zf\":null,\"zfblv\":null,\"zfje\":null,\"zflx\":null}],\"xmqd\":[{\"bz\":\"\",\"dw\":\"项\",\"ggbz\":\"\",\"je\":\"1232.00\",\"sl\":\"1\",\"xmbh\":\"139016004\",\"xmmc\":\"治疗费\",\"xmxh\":0,\"zfblv\":null,\"zfje\":null,\"zflx\":null},{\"bz\":\"\",\"dw\":\"项\",\"ggbz\":\"\",\"je\":\"15.49\",\"sl\":\"1\",\"xmbh\":\"139016007\",\"xmmc\":\"西药费\",\"xmxh\":1,\"zfblv\":null,\"zfje\":null,\"zflx\":null}]},\"dq\":\"11\",\"fpdm\":\"11060124\",\"fphm\":\"0220722337\",\"fplx\":\"101\",\"je\":1247.49,\"jshj\":null,\"jym\":\"9fdf9c\",\"kprq\":\"2025-02-27 00:00:00\",\"success\":true,\"time\":\"2025-04-09 19:07:38\",\"times\":2}]}";

        System.out.println(str);

        QiXiangYunCZPJRes qiXiangYunCZPJRes = JacksonUtil.parseObject(str, QiXiangYunCZPJRes.class);

        QiXiangYunCZPJDetail qiXiangYunCZPJDetail = dealCZPJDetail(qiXiangYunCZPJRes.getData());

//        System.out.println(JacksonUtil.toJsonStr(qiXiangYunCZPJDetail));

        String body="{\"customReqId\":\"100027574d40daa2fd3f4c6e96242ec246d80e6a\",\"cyList\":[{\"fpdm\":\"36060225\",\"fphm\":\"0069562345\",\"kprq\":\"2025-01-26\",\"je\":\"15745.91\",\"jym\":\"7b40bf\"}]}";

        System.out.println(body);
        System.out.println(SecureUtil.md5(body));

        String req_date = "1744344988979";

        String posSyr = "POST_4281b1a6638d8d2adb85c43d8a1aef22_1744344988979_eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJbLTEsLTEsLTEsMTAwLFwiXCIsMTAwMDI3NTcsbnVsbCxcIlwiLC0xLG51bGxdIiwiZXhwIjoxNzQ1NjQwMDcxLCJpYXQiOjE3NDQzNDQwNzF9.K4y-4hod8HSP70RZsoqlZ7TuNz7mqpwGdE8cFheF5WAGpVrNS7ET4kJvPd8Fb5_eM1on_K7KjObtWwimN8kY6Q_52HV16N86Y345SCA28PTJB88F4F445MJ9B2278SU59352172";

        String access_token = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJbLTEsLTEsLTEsMTAwLFwiXCIsMTAwMDI3NTcsbnVsbCxcIlwiLC0xLG51bGxdIiwiZXhwIjoxNzQ1NjQwMDcxLCJpYXQiOjE3NDQzNDQwNzF9.K4y-4hod8HSP70RZsoqlZ7TuNz7mqpwGdE8cFheF5WAGpVrNS7ET4kJvPd8Fb5_eM1on_K7KjObtWwimN8kY6Q";
        String AppSecret = "52HV16N86Y345SCA28PTJB88F4F445MJ9B2278SU59352172";
        String ss = "POST" + "_" + SecureUtil.md5(body) + "_" + req_date + "_" + access_token + "_" + AppSecret;
        System.out.println(SecureUtil.md5(posSyr));
        System.out.println(ss);
        System.out.println(SecureUtil.md5(ss));

        String req_sign = "API-SV1:10002757:"+ Base64Util.encode(SecureUtil.md5(ss));


        System.out.println(req_sign);
    }
}
