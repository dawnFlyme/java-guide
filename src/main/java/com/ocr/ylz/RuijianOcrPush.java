package com.ocr.ylz;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
public class RuijianOcrPush {

    @JsonProperty("head")
    private HeadDTO head;
    @JsonProperty("body")
    private BodyDTO body;

    @NoArgsConstructor
    @Data
    public static class HeadDTO {
        @JsonProperty("log_id")
        private String logId;
        @JsonProperty("channel")
        private String channel;
        @JsonProperty("trans_date")
        private String transDate;
        @JsonProperty("trans_time")
        private String transTime;
        @JsonProperty("case_no")
        private String caseNo;
    }

    @NoArgsConstructor
    @Data
    public static class BodyDTO {
        @JsonProperty("result_list")
        private List<ResultListDTO> resultList;
        @JsonProperty("disease_list")
        private List<String> diseaseList;
        @JsonProperty("chemical_list")
        private List<ChemicalListDTO> chemicalList;
        @JsonProperty("report_dic")
        private ReportDicDTO reportDic;

        @NoArgsConstructor
        @Data
        public static class ReportDicDTO {
            @JsonProperty("thyroid")
            private OrganDTO thyroid;
            @JsonProperty("mammary")
            private OrganDTO mammary;
            @JsonProperty("liver")
            private OrganDTO liver;
            @JsonProperty("gallbladder")
            private OrganDTO gallbladder;
            @JsonProperty("pancreas")
            private OrganDTO pancreas;
            @JsonProperty("spleen")
            private OrganDTO spleen;
            @JsonProperty("kidney")
            private OrganDTO kidney;
            @JsonProperty("uterus")
            private OrganDTO uterus;
            @JsonProperty("appendage")
            private OrganDTO appendage;
            @JsonProperty("bladder")
            private OrganDTO bladder;
            @JsonProperty("ureter")
            private OrganDTO ureter;
            @JsonProperty("prostate")
            private OrganDTO prostate;
            @JsonProperty("chest")
            private OrganDTO chest;
            @JsonProperty("TCT")
            private OrganDTO tct;
            @JsonProperty("EKG")
            private OrganDTO ekg;
            @JsonProperty("exe_EKG")
            private OrganDTO exeEkg;
            @JsonProperty("ult_EKG")
            private OrganDTO ultEkg;


            @NoArgsConstructor
            @Data
            public static class OrganDTO {
                @JsonProperty("desc")
                private String desc;
                @JsonProperty("presentation")
                private String presentation;
                @JsonProperty("CDFI")
                private String cdfi;
                @JsonProperty("occ_lesion")
                private OccLesionDTO occLesion;
                @JsonProperty("viscera")
                private VisceraDTO viscera;

                @NoArgsConstructor
                @Data
                public static class OccLesionDTO {
                    @JsonProperty("TI-RADS")
                    private String tirads;
                    @JsonProperty("position")
                    private String position;
                    @JsonProperty("alias")
                    private String alias;
                    @JsonProperty("echo_strength")
                    private String echoStrength;
                    @JsonProperty("size")
                    private String size;
                    @JsonProperty("features")
                    private String features;
                    @JsonProperty("number")
                    private String number;
                    @JsonProperty("outline")
                    private String outline;
                    @JsonProperty("boundary")
                    private String boundary;
                    @JsonProperty("form")
                    private String form;
                    @JsonProperty("cross_section")
                    private String crossSection;
                }

                @NoArgsConstructor
                @Data
                public static class VisceraDTO {
                    @JsonProperty("echo")
                    private String echo;
                    @JsonProperty("diolame")
                    private String diolame;
                    @JsonProperty("organ_size")
                    private String organSize;
                    @JsonProperty("isthmus_size")
                    private String isthmusSize;
                    @JsonProperty("form")
                    private String form;
                    @JsonProperty("surface")
                    private String surface;
                }
            }

        }

        @NoArgsConstructor
        @Data
        public static class ResultListDTO {
            @JsonProperty("code")
            private String code;
            @JsonProperty("name")
            private String name;
            @JsonProperty("result")
            private List<ResultDTO> result;
            @JsonProperty("ins_cause")
            private InsCauseDTO insCause;

            @NoArgsConstructor
            @Data
            public static class InsCauseDTO {
                @JsonProperty("disease_list")
                private List<DiseaseListDTO> diseaseList;
                @JsonProperty("chemical_list")
                private List<ChemicalListDTO> chemicalList;

                @NoArgsConstructor
                @Data
                public static class DiseaseListDTO {
                    @JsonProperty("name")
                    private String name;
                    @JsonProperty("result")
                    private ResultDTO result;

                    @NoArgsConstructor
                    @Data
                    public static class ResultDTO {
                        @JsonProperty("CI")
                        private String ci;
                        @JsonProperty("HI")
                        private String hi;
                        @JsonProperty("LI")
                        private String li;
                        @JsonProperty("AI")
                        private String ai;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class ChemicalListDTO {
                    @JsonProperty("code")
                    private String code;
                    @JsonProperty("name")
                    private String name;
                    @JsonProperty("value")
                    private String value;
                    @JsonProperty("result")
                    private ResultDTO result;

                    @NoArgsConstructor
                    @Data
                    public static class ResultDTO {
                        @JsonProperty("CI")
                        private String ci;
                        @JsonProperty("HI")
                        private String hi;
                        @JsonProperty("LI")
                        private String li;
                        @JsonProperty("AI")
                        private String ai;
                    }
                }
            }

            @NoArgsConstructor
            @Data
            public static class ResultDTO {
                @JsonProperty("type")
                private String type;
                @JsonProperty("conclusion")
                private String conclusion;
            }
        }

        @NoArgsConstructor
        @Data
        public static class ChemicalListDTO {
            @JsonProperty("chemical_code")
            private String chemicalCode;
            @JsonProperty("chemical_name")
            private String chemicalName;
            @JsonProperty("quantitative_qualitative")
            private String quantitativeQualitative;
            @JsonProperty("value")
            private String value;
            @JsonProperty("unit")
            private String unit;
            @JsonProperty("necessary_chemical")
            private String necessaryChemical;
            @JsonProperty("abnormal_chemical")
            private String abnormalChemical;
        }
    }
}
