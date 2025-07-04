package com.datasource.qixiangyun;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.google.common.collect.Maps;
import com.qixiangyun.QiXiangYunCZPJRes;
import com.util.JacksonUtil;

import java.math.BigDecimal;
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

                //版式文件
                QiXiangYunCZPJRes.DataDTO.SecondDataDTO.BswjInfoDTO bswjInfo = secondDataDTO.getBswjInfo();
                if (bswjInfo != null) {
                    qiXiangYunCZPJDetail.setFileUrl(bswjInfo.getFileUrl());
                }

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
                    }


                    //住院日期 出院日期  住院时间 出院时间  合并
                    otherInfoMap.put("zysj", StrUtil.isNotBlank(otherInfoMap.get("zysj")) ? otherInfoMap.get("zysj") : otherInfoMap.get("zyrq"));
                    otherInfoMap.put("cysj", StrUtil.isNotBlank(otherInfoMap.get("cysj")) ? otherInfoMap.get("cysj") : otherInfoMap.get("cyrq"));
                    qiXiangYunCZPJDetail.setOtherInfo(otherInfoMap);

                    Map<String, String> otherCnInfoMap = Maps.newLinkedHashMap();
                    for (QiXiangYunCZPJRes.DataDTO.SecondDataDTO.QtxxDTO qtxxDTO : qtxx) {
                        otherCnInfoMap.put(qtxxDTO.getCn(), qtxxDTO.getValue());
                    }
                    qiXiangYunCZPJDetail.setOtherCnInfo(otherCnInfoMap);
                }

                // 项目明细
                List<QiXiangYunCZPJRes.DataDTO.SecondDataDTO.XmmxDTO> xmmx = secondDataDTO.getXmmx();
                if (xmmx != null && !xmmx.isEmpty()) {
                    List<QiXiangYunCZPJDetail.QiXiangYunCZPJDetailItem> pjList = xmmx.stream().map(x -> {
                        QiXiangYunCZPJDetail.QiXiangYunCZPJDetailItem item = new QiXiangYunCZPJDetail.QiXiangYunCZPJDetailItem();
                        item.setXmmc(x.getXmmc());
                        item.setJe(x.getJe());
                        item.setDw(x.getDw());
                        item.setSl(x.getSl());
                        item.setBz(x.getBz());
                        return item;
                    }).collect(Collectors.toList());
                    qiXiangYunCZPJDetail.setPjList(pjList);
                }

                // 医疗费用明细
                List<QiXiangYunCZPJRes.DataDTO.SecondDataDTO.XmqdDTO> xmqd = secondDataDTO.getXmqd();
                if (xmqd != null && !xmqd.isEmpty()) {
                    List<QiXiangYunCZPJDetail.QiXiangYunCZPJMedicalItem> ylsfList = xmqd.stream().map(x -> {
                        QiXiangYunCZPJDetail.QiXiangYunCZPJMedicalItem ylsf = new QiXiangYunCZPJDetail.QiXiangYunCZPJMedicalItem();
                        ylsf.setXmmc(x.getXmmc());

                        if (StrUtil.isNotBlank(x.getDj())) {
                            ylsf.setDj(x.getDj());
                            ylsf.setJe(x.getJe());
                        } else {
                            ylsf.setDj(x.getJe());
                            // 计算金额
                            if (StrUtil.isNotBlank(x.getSl()) && StrUtil.isNotBlank(x.getJe())) {
                                if (NumberUtil.isNumber(x.getSl())){
                                    ylsf.setJe(new BigDecimal(x.getJe()).multiply(new BigDecimal(x.getSl())).toPlainString());
                                }else {
                                    //1.0/次
                                    if (x.getSl().contains("/")) {
                                        String[] split = x.getSl().split("/");
                                        if (NumberUtil.isNumber(split[0])) {
                                            ylsf.setJe(new BigDecimal(x.getJe()).multiply(new BigDecimal(split[0])).toPlainString());
                                        }
                                    }

                                }
                            }
                        }
                        ylsf.setSl(x.getSl());
                        ylsf.setDw(x.getDw());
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
        String str = "{\n" +
                "\t\"code\":\"2000\",\n" +
                "\t\"success\":true,\n" +
                "\t\"message\":null,\n" +
                "\t\"data\":[\n" +
                "\t\t{\n" +
                "\t\t\t\"customReqId\":\"100027575191d48795d040f58d0d92f37bc838c2\",\n" +
                "\t\t\t\"data\":{\n" +
                "\t\t\t\t\"bswjInfo\":{\n" +
                "\t\t\t\t\t\"fileType\":\"pdf\",\n" +
                "\t\t\t\t\t\"fileUrl\":\"http://qxy-oss-robot-product.qixiangyun.com/ARCHIVE/eaba1d41-8bba-4f3b-b8d0-20029ed53902.pdf?OSSAccessKeyId=LTAI5tMHcomKiHbKRhS2uU8X&Expires=1778722657&Signature=9BVV/rukRHTZrM53SmvAdPIU6S4%3D\"\n" +
                "\t\t\t\t},\n" +
                "\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\"ch\":\"01\",\n" +
                "\t\t\t\t\"chrq\":null,\n" +
                "\t\t\t\t\"chsj\":null,\n" +
                "\t\t\t\t\"chyy\":null,\n" +
                "\t\t\t\t\"czbmyz\":null,\n" +
                "\t\t\t\t\"czbmyzbh\":null,\n" +
                "\t\t\t\t\"detailUrl\":\"https://fsgzfw.czt.hunan.gov.cn:8081/bill/billCheckShow.html?eInvoiceCode=43060125&eInvoiceNumber=0021055936&randomNumber=aelxx6&TotalAmount=475.46&IssueDate=2025-03-19&InvoicingPartyName=%E9%95%BF%E6%B2%99%E5%B8%82%E6%98%9F%E6%B2%99%E5%8C%BB%E9%99%A2&PayerPartyName=%E6%9B%B9%E6%B3%A2&ticket_id=430601250021055936&is_switch=&is_rush=0&is_new=1\",\n" +
                "\t\t\t\t\"dy\":\"01\",\n" +
                "\t\t\t\t\"fhr\":\"张竞宇\",\n" +
                "\t\t\t\t\"fileId\":null,\n" +
                "\t\t\t\t\"fpdm\":\"43060125\",\n" +
                "\t\t\t\t\"fphm\":\"0021055936\",\n" +
                "\t\t\t\t\"jehj\":\"475.46\",\n" +
                "\t\t\t\t\"jehjcn\":\"肆佰柒拾伍圆肆角陆分\",\n" +
                "\t\t\t\t\"jkr\":\"曹波\",\n" +
                "\t\t\t\t\"jkrnsrsbh\":\"430482********8352\",\n" +
                "\t\t\t\t\"jym\":\"aelxx6\",\n" +
                "\t\t\t\t\"kprq\":\"2025-03-19\",\n" +
                "\t\t\t\t\"pjmc\":null,\n" +
                "\t\t\t\t\"qtxx\":[\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"业务流水号\",\n" +
                "\t\t\t\t\t\t\"en\":\"ywlsh\",\n" +
                "\t\t\t\t\t\t\"value\":\"E1AB13D74C1D4E7B9395537F9A80FC9C\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"门诊号\",\n" +
                "\t\t\t\t\t\t\"en\":\"mzh\",\n" +
                "\t\t\t\t\t\t\"value\":\"2025031911773\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"就诊日期\",\n" +
                "\t\t\t\t\t\t\"en\":\"jzrq\",\n" +
                "\t\t\t\t\t\t\"value\":\"20250319\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"医疗机构类型\",\n" +
                "\t\t\t\t\t\t\"en\":\"yljglx\",\n" +
                "\t\t\t\t\t\t\"value\":\"综合医院\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"医保类型\",\n" +
                "\t\t\t\t\t\t\"en\":\"yblx\",\n" +
                "\t\t\t\t\t\t\"value\":\"自费\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"医保编号\",\n" +
                "\t\t\t\t\t\t\"en\":\"ybbh\",\n" +
                "\t\t\t\t\t\t\"value\":\"\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"性别\",\n" +
                "\t\t\t\t\t\t\"en\":\"xb\",\n" +
                "\t\t\t\t\t\t\"value\":\"男\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"医保统筹基金支付\",\n" +
                "\t\t\t\t\t\t\"en\":\"ybtcjjzf\",\n" +
                "\t\t\t\t\t\t\"value\":\"0.00\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"其他支付\",\n" +
                "\t\t\t\t\t\t\"en\":\"qtzf\",\n" +
                "\t\t\t\t\t\t\"value\":\"0.00\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"个人账户支付\",\n" +
                "\t\t\t\t\t\t\"en\":\"grzhzf\",\n" +
                "\t\t\t\t\t\t\"value\":\"0.00\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"个人现金支付\",\n" +
                "\t\t\t\t\t\t\"en\":\"grxjzf\",\n" +
                "\t\t\t\t\t\t\"value\":\"475.46\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"个人自付\",\n" +
                "\t\t\t\t\t\t\"en\":\"grzfu\",\n" +
                "\t\t\t\t\t\t\"value\":\"0.00\"\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"cn\":\"个人自费\",\n" +
                "\t\t\t\t\t\t\"en\":\"grzfe\",\n" +
                "\t\t\t\t\t\t\"value\":\"0.00\"\n" +
                "\t\t\t\t\t}\n" +
                "\t\t\t\t],\n" +
                "\t\t\t\t\"rz\":\"\",\n" +
                "\t\t\t\t\"skdw\":\"长沙市星沙医院\",\n" +
                "\t\t\t\t\"skr\":\"张竞宇\",\n" +
                "\t\t\t\t\"xmmx\":[\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\t\t\"dj\":null,\n" +
                "\t\t\t\t\t\t\"dw\":\"曝光次数\",\n" +
                "\t\t\t\t\t\t\"flzf\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"68.0000\",\n" +
                "\t\t\t\t\t\t\"sl\":\"2\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"数字化摄影(DR)（最高限额136元）\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zf\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\t\t\"dj\":null,\n" +
                "\t\t\t\t\t\t\"dw\":\"次\",\n" +
                "\t\t\t\t\t\t\"flzf\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"6.0000\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"肌肉注射\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zf\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\t\t\"dj\":null,\n" +
                "\t\t\t\t\t\t\"dw\":\"次\",\n" +
                "\t\t\t\t\t\t\"flzf\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"94.5000\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"中清创(未缝合)\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zf\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\t\t\"dj\":null,\n" +
                "\t\t\t\t\t\t\"dw\":\"张\",\n" +
                "\t\t\t\t\t\t\"flzf\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"11.6000\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"医用激光胶片\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zf\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\t\t\"dj\":null,\n" +
                "\t\t\t\t\t\t\"dw\":\"盒\",\n" +
                "\t\t\t\t\t\t\"flzf\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"69.0000\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"壳聚糖生物护伤喷膜功能敷料\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zf\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\t\t\"dj\":null,\n" +
                "\t\t\t\t\t\t\"dw\":\"瓶\",\n" +
                "\t\t\t\t\t\t\"flzf\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"34.3700\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"凝血酶散\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zf\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\t\t\"dj\":null,\n" +
                "\t\t\t\t\t\t\"dw\":\"盒\",\n" +
                "\t\t\t\t\t\t\"flzf\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"10.6900\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"头孢克肟片*\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zf\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\t\t\"dj\":null,\n" +
                "\t\t\t\t\t\t\"dw\":\"瓶\",\n" +
                "\t\t\t\t\t\t\"flzf\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"151.5000\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"吸附破伤风疫苗\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zf\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":null,\n" +
                "\t\t\t\t\t\t\"dj\":null,\n" +
                "\t\t\t\t\t\t\"dw\":\"瓶\",\n" +
                "\t\t\t\t\t\t\"flzf\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"29.8000\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"乳酸依沙吖啶溶液\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zf\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t}\n" +
                "\t\t\t\t],\n" +
                "\t\t\t\t\"xmqd\":[\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":\"\",\n" +
                "\t\t\t\t\t\t\"dw\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"68.00\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"检查费\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":\"\",\n" +
                "\t\t\t\t\t\t\"dw\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"6.00\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"治疗费\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":\"\",\n" +
                "\t\t\t\t\t\t\"dw\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"94.50\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"手术费\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":\"\",\n" +
                "\t\t\t\t\t\t\"dw\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"80.60\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"卫生材料费\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t},\n" +
                "\t\t\t\t\t{\n" +
                "\t\t\t\t\t\t\"bz\":\"\",\n" +
                "\t\t\t\t\t\t\"dw\":null,\n" +
                "\t\t\t\t\t\t\"ggbz\":null,\n" +
                "\t\t\t\t\t\t\"je\":\"226.36\",\n" +
                "\t\t\t\t\t\t\"sl\":\"1\",\n" +
                "\t\t\t\t\t\t\"xmbh\":null,\n" +
                "\t\t\t\t\t\t\"xmmc\":\"西药费\",\n" +
                "\t\t\t\t\t\t\"xmxh\":null,\n" +
                "\t\t\t\t\t\t\"zfblv\":null,\n" +
                "\t\t\t\t\t\t\"zfje\":null,\n" +
                "\t\t\t\t\t\t\"zflx\":null\n" +
                "\t\t\t\t\t}\n" +
                "\t\t\t\t]\n" +
                "\t\t\t},\n" +
                "\t\t\t\"dq\":\"43\",\n" +
                "\t\t\t\"fpdm\":\"43060125\",\n" +
                "\t\t\t\"fphm\":\"0021055936\",\n" +
                "\t\t\t\"fplx\":\"101\",\n" +
                "\t\t\t\"je\":475.46,\n" +
                "\t\t\t\"jshj\":null,\n" +
                "\t\t\t\"jym\":\"aelxx6\",\n" +
                "\t\t\t\"kprq\":\"2025-03-19 00:00:00\",\n" +
                "\t\t\t\"success\":true,\n" +
                "\t\t\t\"time\":\"2025-05-19 09:37:15\",\n" +
                "\t\t\t\"times\":2\n" +
                "\t\t}\n" +
                "\t],\n" +
                "\t\"timestamp\":\"2025-05-19 09:37:37\",\n" +
                "\t\"reqId\":\"Tdcc33cc89923474e9d624c863405bbcf\"\n" +
                "}";

        QiXiangYunCZPJRes qiXiangYunCZPJRes = JacksonUtil.parseObject(str, QiXiangYunCZPJRes.class);

        QiXiangYunCZPJDetail qiXiangYunCZPJDetail = dealCZPJDetail(qiXiangYunCZPJRes.getData());

        System.out.println(JacksonUtil.toJsonStr(qiXiangYunCZPJDetail));

    }
}
