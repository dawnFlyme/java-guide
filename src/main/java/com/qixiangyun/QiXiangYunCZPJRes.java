package com.qixiangyun;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.util.List;

public class QiXiangYunCZPJRes implements Serializable {

    @JsonProperty("reqId")
    private String reqId;
    @JsonProperty("code")
    private String code;
    @JsonProperty("success")
    private Boolean success;
    @JsonProperty("message")
    private String message;
    @JsonProperty("data")
    private List<DataDTO> data;

    public String getReqId() {
        return reqId;
    }

    public void setReqId(String reqId) {
        this.reqId = reqId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<DataDTO> getData() {
        return data;
    }

    public void setData(List<DataDTO> data) {
        this.data = data;
    }

    public static class DataDTO {
        @JsonProperty("customReqId")
        private String customReqId;
        @JsonProperty("data")
        private SecondDataDTO data;
        @JsonProperty("dq")
        private String dq;
        @JsonProperty("fpdm")
        private String fpdm;
        @JsonProperty("fphm")
        private String fphm;
        @JsonProperty("fplx")
        private String fplx;
        @JsonProperty("je")
        private Double je;
        @JsonProperty("jshj")
        private String jshj;
        @JsonProperty("jym")
        private String jym;
        @JsonProperty("kprq")
        private String kprq;
        @JsonProperty("success")
        private Boolean success;
        @JsonProperty("time")
        private String time;
        @JsonProperty("times")
        private Integer times;

        public String getCustomReqId() {
            return customReqId;
        }

        public void setCustomReqId(String customReqId) {
            this.customReqId = customReqId;
        }

        public SecondDataDTO getData() {
            return data;
        }

        public void setSecondDataDTO(SecondDataDTO data) {
            this.data = data;
        }

        public String getDq() {
            return dq;
        }

        public void setDq(String dq) {
            this.dq = dq;
        }

        public String getFpdm() {
            return fpdm;
        }

        public void setFpdm(String fpdm) {
            this.fpdm = fpdm;
        }

        public String getFphm() {
            return fphm;
        }

        public void setFphm(String fphm) {
            this.fphm = fphm;
        }

        public String getFplx() {
            return fplx;
        }

        public void setFplx(String fplx) {
            this.fplx = fplx;
        }

        public Double getJe() {
            return je;
        }

        public void setJe(Double je) {
            this.je = je;
        }

        public String getJshj() {
            return jshj;
        }

        public void setJshj(String jshj) {
            this.jshj = jshj;
        }

        public String getJym() {
            return jym;
        }

        public void setJym(String jym) {
            this.jym = jym;
        }

        public String getKprq() {
            return kprq;
        }

        public void setKprq(String kprq) {
            this.kprq = kprq;
        }

        public Boolean getSuccess() {
            return success;
        }

        public void setSuccess(Boolean success) {
            this.success = success;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public Integer getTimes() {
            return times;
        }

        public void setTimes(Integer times) {
            this.times = times;
        }

        public static class SecondDataDTO {
            @JsonProperty("bswjInfo")
            private BswjInfoDTO bswjInfo;
            @JsonProperty("ch")
            private String ch;
            @JsonProperty("chrq")
            private String chrq;
            @JsonProperty("chsj")
            private String chsj;
            @JsonProperty("chyy")
            private String chyy;
            @JsonProperty("czbmyz")
            private String czbmyz;
            @JsonProperty("czbmyzbh")
            private String czbmyzbh;
            @JsonProperty("detailUrl")
            private String detailUrl;
            @JsonProperty("dy")
            private String dy;
            @JsonProperty("fhr")
            private String fhr;
            @JsonProperty("fileId")
            private Object fileId;
            @JsonProperty("fpdm")
            private String fpdm;
            @JsonProperty("fphm")
            private String fphm;
            @JsonProperty("jehj")
            private String jehj;
            @JsonProperty("jehjcn")
            private String jehjcn;
            @JsonProperty("jkr")
            private String jkr;
            @JsonProperty("jkrnsrsbh")
            private String jkrnsrsbh;
            @JsonProperty("jym")
            private String jym;
            @JsonProperty("kprq")
            private String kprq;
            @JsonProperty("pjmc")
            private String pjmc;
            @JsonProperty("qtxx")
            private List<QtxxDTO> qtxx;
            @JsonProperty("rz")
            private String rz;
            @JsonProperty("skdw")
            private String skdw;
            @JsonProperty("skr")
            private String skr;
            @JsonProperty("xmmx")
            private List<XmmxDTO> xmmx;
            @JsonProperty("xmqd")
            private List<XmqdDTO> xmqd;

            public BswjInfoDTO getBswjInfo() {
                return bswjInfo;
            }

            public void setBswjInfo(BswjInfoDTO bswjInfo) {
                this.bswjInfo = bswjInfo;
            }

            public String getCh() {
                return ch;
            }

            public void setCh(String ch) {
                this.ch = ch;
            }

            public String getChrq() {
                return chrq;
            }

            public void setChrq(String chrq) {
                this.chrq = chrq;
            }

            public String getChsj() {
                return chsj;
            }

            public void setChsj(String chsj) {
                this.chsj = chsj;
            }

            public String getChyy() {
                return chyy;
            }

            public void setChyy(String chyy) {
                this.chyy = chyy;
            }

            public String getCzbmyz() {
                return czbmyz;
            }

            public void setCzbmyz(String czbmyz) {
                this.czbmyz = czbmyz;
            }

            public String getCzbmyzbh() {
                return czbmyzbh;
            }

            public void setCzbmyzbh(String czbmyzbh) {
                this.czbmyzbh = czbmyzbh;
            }

            public String getDetailUrl() {
                return detailUrl;
            }

            public void setDetailUrl(String detailUrl) {
                this.detailUrl = detailUrl;
            }

            public String getDy() {
                return dy;
            }

            public void setDy(String dy) {
                this.dy = dy;
            }

            public String getFhr() {
                return fhr;
            }

            public void setFhr(String fhr) {
                this.fhr = fhr;
            }

            public Object getFileId() {
                return fileId;
            }

            public void setFileId(Object fileId) {
                this.fileId = fileId;
            }

            public String getFpdm() {
                return fpdm;
            }

            public void setFpdm(String fpdm) {
                this.fpdm = fpdm;
            }

            public String getFphm() {
                return fphm;
            }

            public void setFphm(String fphm) {
                this.fphm = fphm;
            }

            public String getJehj() {
                return jehj;
            }

            public void setJehj(String jehj) {
                this.jehj = jehj;
            }

            public String getJehjcn() {
                return jehjcn;
            }

            public void setJehjcn(String jehjcn) {
                this.jehjcn = jehjcn;
            }

            public String getJkr() {
                return jkr;
            }

            public void setJkr(String jkr) {
                this.jkr = jkr;
            }

            public String getJkrnsrsbh() {
                return jkrnsrsbh;
            }

            public void setJkrnsrsbh(String jkrnsrsbh) {
                this.jkrnsrsbh = jkrnsrsbh;
            }

            public String getJym() {
                return jym;
            }

            public void setJym(String jym) {
                this.jym = jym;
            }

            public String getKprq() {
                return kprq;
            }

            public void setKprq(String kprq) {
                this.kprq = kprq;
            }

            public String getPjmc() {
                return pjmc;
            }

            public void setPjmc(String pjmc) {
                this.pjmc = pjmc;
            }

            public List<QtxxDTO> getQtxx() {
                return qtxx;
            }

            public void setQtxx(List<QtxxDTO> qtxx) {
                this.qtxx = qtxx;
            }

            public String getRz() {
                return rz;
            }

            public void setRz(String rz) {
                this.rz = rz;
            }

            public String getSkdw() {
                return skdw;
            }

            public void setSkdw(String skdw) {
                this.skdw = skdw;
            }

            public String getSkr() {
                return skr;
            }

            public void setSkr(String skr) {
                this.skr = skr;
            }

            public List<XmmxDTO> getXmmx() {
                return xmmx;
            }

            public void setXmmx(List<XmmxDTO> xmmx) {
                this.xmmx = xmmx;
            }

            public List<XmqdDTO> getXmqd() {
                return xmqd;
            }

            public void setXmqd(List<XmqdDTO> xmqd) {
                this.xmqd = xmqd;
            }

            public static class BswjInfoDTO {
                @JsonProperty("fileType")
                private String fileType;
                @JsonProperty("fileUrl")
                private String fileUrl;

                public String getFileType() {
                    return fileType;
                }

                public void setFileType(String fileType) {
                    this.fileType = fileType;
                }

                public String getFileUrl() {
                    return fileUrl;
                }

                public void setFileUrl(String fileUrl) {
                    this.fileUrl = fileUrl;
                }
            }

            public static class QtxxDTO {
                @JsonProperty("cn")
                private String cn;
                @JsonProperty("en")
                private String en;
                @JsonProperty("value")
                private String value;

                public String getCn() {
                    return cn;
                }

                public void setCn(String cn) {
                    this.cn = cn;
                }

                public String getEn() {
                    return en;
                }

                public void setEn(String en) {
                    this.en = en;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }
            }

            public static class XmmxDTO {
                @JsonProperty("bz")
                private String bz;
                @JsonProperty("dj")
                private String dj;
                @JsonProperty("dw")
                private String dw;
                @JsonProperty("flzf")
                private Integer flzf;
                @JsonProperty("ggbz")
                private String ggbz;
                @JsonProperty("je")
                private String je;
                @JsonProperty("sl")
                private String sl;
                @JsonProperty("xmbh")
                private String xmbh;
                @JsonProperty("xmmc")
                private String xmmc;
                @JsonProperty("xmxh")
                private String xmxh;
                @JsonProperty("zf")
                private Integer zf;
                @JsonProperty("zfblv")
                private String zfblv;
                @JsonProperty("zfje")
                private String zfje;
                @JsonProperty("zflx")
                private String zflx;

                public String getBz() {
                    return bz;
                }

                public void setBz(String bz) {
                    this.bz = bz;
                }

                public String getDj() {
                    return dj;
                }

                public void setDj(String dj) {
                    this.dj = dj;
                }

                public String getDw() {
                    return dw;
                }

                public void setDw(String dw) {
                    this.dw = dw;
                }

                public Integer getFlzf() {
                    return flzf;
                }

                public void setFlzf(Integer flzf) {
                    this.flzf = flzf;
                }

                public String getGgbz() {
                    return ggbz;
                }

                public void setGgbz(String ggbz) {
                    this.ggbz = ggbz;
                }

                public String getJe() {
                    return je;
                }

                public void setJe(String je) {
                    this.je = je;
                }

                public String getSl() {
                    return sl;
                }

                public void setSl(String sl) {
                    this.sl = sl;
                }

                public String getXmbh() {
                    return xmbh;
                }

                public void setXmbh(String xmbh) {
                    this.xmbh = xmbh;
                }

                public String getXmmc() {
                    return xmmc;
                }

                public void setXmmc(String xmmc) {
                    this.xmmc = xmmc;
                }

                public String getXmxh() {
                    return xmxh;
                }

                public void setXmxh(String xmxh) {
                    this.xmxh = xmxh;
                }

                public Integer getZf() {
                    return zf;
                }

                public void setZf(Integer zf) {
                    this.zf = zf;
                }

                public String getZfblv() {
                    return zfblv;
                }

                public void setZfblv(String zfblv) {
                    this.zfblv = zfblv;
                }

                public String getZfje() {
                    return zfje;
                }

                public void setZfje(String zfje) {
                    this.zfje = zfje;
                }

                public String getZflx() {
                    return zflx;
                }

                public void setZflx(String zflx) {
                    this.zflx = zflx;
                }
            }

            public static class XmqdDTO {
                @JsonProperty("bz")
                private String bz;
                @JsonProperty("dw")
                private String dw;
                @JsonProperty("ggbz")
                private String ggbz;
                @JsonProperty("je")
                private String je;
                @JsonProperty("sl")
                private String sl;
                @JsonProperty("type")
                private String type;
                @JsonProperty("xmbh")
                private String xmbh;
                @JsonProperty("xmmc")
                private String xmmc;
                @JsonProperty("xmxh")
                private Integer xmxh;
                @JsonProperty("zfje")
                private String zfje;
                @JsonProperty("zfje_v")
                private String zfjeV;

                @JsonProperty("dj")
                private String dj;

                public String getBz() {
                    return bz;
                }

                public void setBz(String bz) {
                    this.bz = bz;
                }

                public String getDw() {
                    return dw;
                }

                public void setDw(String dw) {
                    this.dw = dw;
                }

                public String getGgbz() {
                    return ggbz;
                }

                public void setGgbz(String ggbz) {
                    this.ggbz = ggbz;
                }

                public String getJe() {
                    return je;
                }

                public void setJe(String je) {
                    this.je = je;
                }

                public String getSl() {
                    return sl;
                }

                public void setSl(String sl) {
                    this.sl = sl;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getXmbh() {
                    return xmbh;
                }

                public void setXmbh(String xmbh) {
                    this.xmbh = xmbh;
                }

                public String getXmmc() {
                    return xmmc;
                }

                public void setXmmc(String xmmc) {
                    this.xmmc = xmmc;
                }

                public Integer getXmxh() {
                    return xmxh;
                }

                public void setXmxh(Integer xmxh) {
                    this.xmxh = xmxh;
                }

                public String getZfje() {
                    return zfje;
                }

                public void setZfje(String zfje) {
                    this.zfje = zfje;
                }

                public String getZfjeV() {
                    return zfjeV;
                }

                public void setZfjeV(String zfjeV) {
                    this.zfjeV = zfjeV;
                }


                public String getDj() {
                    return dj;
                }

                public void setDj(String dj) {
                    this.dj = dj;
                }
            }
        }
    }
}
