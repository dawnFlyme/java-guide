package com.ocr;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
public class Result {

    @JsonProperty("HealthNotification")
    private List<HealthNotificationDTO> healthNotification;
    @JsonProperty("AccompanyInspection")
    private List<AccompanyInspectionDTO> accompanyInspection;
    @JsonProperty("HealthReportMain")
    private HealthReportMainDTO healthReportMain;
    @JsonProperty("IsOneself")
    private Boolean isOneself;
    @JsonProperty("ImageSet")
    private List<ImageSetDTO> imageSet;
    @JsonProperty("ExceptionSet")
    private List<ExceptionSetDTO> exceptionSet;

    @NoArgsConstructor
    @Data
    public static class HealthReportMainDTO {
        @JsonProperty("Others")
        private List<OthersDTO> others;
        @JsonProperty("PhysicalExamination")
        private List<PhysicalExaminationDTO> physicalExamination;
        @JsonProperty("Functions")
        private List<FunctionsDTO> functions;
        @JsonProperty("LabExamination")
        private List<LabExaminationDTO> labExamination;
        @JsonProperty("MedicalExamination")
        private List<MedicalExaminationDTO> medicalExamination;
        @JsonProperty("BasicInfo")
        private List<BasicInfoDTO> basicInfo;
        @JsonProperty("ImageExamination")
        private List<ImageExaminationDTO> imageExamination;
        @JsonProperty("ExceptionSet")
        private List<ExceptionSetDTO> exceptionSet;

        @NoArgsConstructor
        @Data
        public static class OthersDTO {
            @JsonProperty("Ranges")
            private RangesDTO ranges;
            @JsonProperty("Unit")
            private UnitDTO unit;
            @JsonProperty("OriginName")
            private OriginNameDTO originName;
            @JsonProperty("ItemValue")
            private ItemValueDTO itemValue;
            @JsonProperty("StandardUnit")
            private String standardUnit;
            @JsonProperty("ItemName")
            private String itemName;
            @JsonProperty("StandardRange")
            private String standardRange;
            @JsonProperty("StandardFlag")
            private Boolean standardFlag;
            @JsonProperty("ItemFlag")
            private String itemFlag;
            @JsonProperty("PicId")
            private String picId;
            @JsonProperty("IsPositive")
            private IsPositiveDTO isPositive;

            @NoArgsConstructor
            @Data
            public static class RangesDTO {
                @JsonProperty("QualityConf")
                private Integer qualityConf;
                @JsonProperty("KeyName")
                private String keyName;
                @JsonProperty("Value")
                private String value;
                @JsonProperty("NormalValue")
                private String normalValue;
                @JsonProperty("Coords")
                private CoordsDTO coords;
                @JsonProperty("Id")
                private Integer id;
                @JsonProperty("PicId")
                private String picId;

                @NoArgsConstructor
                @Data
                public static class CoordsDTO {
                    @JsonProperty("x")
                    private Integer x;
                    @JsonProperty("width")
                    private Integer width;
                    @JsonProperty("y")
                    private Integer y;
                    @JsonProperty("height")
                    private Integer height;
                }
            }

            @NoArgsConstructor
            @Data
            public static class UnitDTO {
                @JsonProperty("QualityConf")
                private Integer qualityConf;
                @JsonProperty("KeyName")
                private String keyName;
                @JsonProperty("Value")
                private String value;
                @JsonProperty("NormalValue")
                private String normalValue;
                @JsonProperty("Coords")
                private CoordsDTO coords;
                @JsonProperty("Id")
                private Integer id;
                @JsonProperty("PicId")
                private String picId;

                @NoArgsConstructor
                @Data
                public static class CoordsDTO {
                    @JsonProperty("x")
                    private Integer x;
                    @JsonProperty("width")
                    private Integer width;
                    @JsonProperty("y")
                    private Integer y;
                    @JsonProperty("height")
                    private Integer height;
                }
            }

            @NoArgsConstructor
            @Data
            public static class OriginNameDTO {
                @JsonProperty("QualityConf")
                private Integer qualityConf;
                @JsonProperty("KeyName")
                private String keyName;
                @JsonProperty("Value")
                private String value;
                @JsonProperty("NormalValue")
                private String normalValue;
                @JsonProperty("Coords")
                private CoordsDTO coords;
                @JsonProperty("Id")
                private Integer id;
                @JsonProperty("PicId")
                private String picId;

                @NoArgsConstructor
                @Data
                public static class CoordsDTO {
                    @JsonProperty("x")
                    private Integer x;
                    @JsonProperty("width")
                    private Integer width;
                    @JsonProperty("y")
                    private Integer y;
                    @JsonProperty("height")
                    private Integer height;
                }
            }

            @NoArgsConstructor
            @Data
            public static class ItemValueDTO {
                @JsonProperty("QualityConf")
                private Integer qualityConf;
                @JsonProperty("KeyName")
                private String keyName;
                @JsonProperty("Value")
                private String value;
                @JsonProperty("NormalValue")
                private String normalValue;
                @JsonProperty("Coords")
                private CoordsDTO coords;
                @JsonProperty("Id")
                private Integer id;
                @JsonProperty("PicId")
                private String picId;

                @NoArgsConstructor
                @Data
                public static class CoordsDTO {
                    @JsonProperty("x")
                    private Integer x;
                    @JsonProperty("width")
                    private Integer width;
                    @JsonProperty("y")
                    private Integer y;
                    @JsonProperty("height")
                    private Integer height;
                }
            }

            @NoArgsConstructor
            @Data
            public static class IsPositiveDTO {
                @JsonProperty("QualityConf")
                private Integer qualityConf;
                @JsonProperty("KeyName")
                private String keyName;
                @JsonProperty("Value")
                private String value;
                @JsonProperty("NormalValue")
                private String normalValue;
                @JsonProperty("Coords")
                private CoordsDTO coords;
                @JsonProperty("Id")
                private Integer id;
                @JsonProperty("PicId")
                private String picId;

                @NoArgsConstructor
                @Data
                public static class CoordsDTO {
                    @JsonProperty("x")
                    private Integer x;
                    @JsonProperty("width")
                    private Integer width;
                    @JsonProperty("y")
                    private Integer y;
                    @JsonProperty("height")
                    private Integer height;
                }
            }
        }

        @NoArgsConstructor
        @Data
        public static class PhysicalExaminationDTO {
            @JsonProperty("ItemValues")
            private List<ItemValuesDTO> itemValues;
            @JsonProperty("ItemSetName")
            private String itemSetName;

            @NoArgsConstructor
            @Data
            public static class ItemValuesDTO {
                @JsonProperty("Ranges")
                private RangesDTO ranges;
                @JsonProperty("Unit")
                private UnitDTO unit;
                @JsonProperty("OriginName")
                private OriginNameDTO originName;
                @JsonProperty("ItemValue")
                private ItemValueDTO itemValue;
                @JsonProperty("StandardUnit")
                private String standardUnit;
                @JsonProperty("ItemName")
                private String itemName;
                @JsonProperty("StandardRange")
                private String standardRange;
                @JsonProperty("StandardFlag")
                private Boolean standardFlag;
                @JsonProperty("ItemFlag")
                private String itemFlag;
                @JsonProperty("PicId")
                private String picId;
                @JsonProperty("IsPositive")
                private IsPositiveDTO isPositive;

                @NoArgsConstructor
                @Data
                public static class RangesDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class UnitDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class OriginNameDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class ItemValueDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class IsPositiveDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }
            }
        }

        @NoArgsConstructor
        @Data
        public static class FunctionsDTO {
            @JsonProperty("QualityConf")
            private Integer qualityConf;
            @JsonProperty("KeyName")
            private String keyName;
            @JsonProperty("Value")
            private String value;
            @JsonProperty("NormalValue")
            private String normalValue;
            @JsonProperty("Coords")
            private CoordsDTO coords;
            @JsonProperty("Id")
            private Integer id;
            @JsonProperty("PicId")
            private String picId;

            @NoArgsConstructor
            @Data
            public static class CoordsDTO {
                @JsonProperty("x")
                private Integer x;
                @JsonProperty("width")
                private Integer width;
                @JsonProperty("y")
                private Integer y;
                @JsonProperty("height")
                private Integer height;
            }
        }

        @NoArgsConstructor
        @Data
        public static class LabExaminationDTO {
            @JsonProperty("ItemValues")
            private List<ItemValuesDTO> itemValues;
            @JsonProperty("ItemSetName")
            private String itemSetName;

            @NoArgsConstructor
            @Data
            public static class ItemValuesDTO {
                @JsonProperty("Ranges")
                private RangesDTO ranges;
                @JsonProperty("Unit")
                private UnitDTO unit;
                @JsonProperty("OriginName")
                private OriginNameDTO originName;
                @JsonProperty("ItemValue")
                private ItemValueDTO itemValue;
                @JsonProperty("StandardUnit")
                private String standardUnit;
                @JsonProperty("ItemName")
                private String itemName;
                @JsonProperty("StandardRange")
                private String standardRange;
                @JsonProperty("StandardFlag")
                private Boolean standardFlag;
                @JsonProperty("ItemFlag")
                private String itemFlag;
                @JsonProperty("PicId")
                private String picId;
                @JsonProperty("IsPositive")
                private IsPositiveDTO isPositive;

                @NoArgsConstructor
                @Data
                public static class RangesDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class UnitDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class OriginNameDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class ItemValueDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class IsPositiveDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }
            }
        }

        @NoArgsConstructor
        @Data
        public static class MedicalExaminationDTO {
            @JsonProperty("ItemValues")
            private List<ItemValuesDTO> itemValues;
            @JsonProperty("ItemSetName")
            private String itemSetName;

            @NoArgsConstructor
            @Data
            public static class ItemValuesDTO {
                @JsonProperty("Ranges")
                private RangesDTO ranges;
                @JsonProperty("Unit")
                private UnitDTO unit;
                @JsonProperty("OriginName")
                private OriginNameDTO originName;
                @JsonProperty("ItemValue")
                private ItemValueDTO itemValue;
                @JsonProperty("StandardUnit")
                private String standardUnit;
                @JsonProperty("ItemName")
                private String itemName;
                @JsonProperty("StandardRange")
                private String standardRange;
                @JsonProperty("StandardFlag")
                private Boolean standardFlag;
                @JsonProperty("ItemFlag")
                private String itemFlag;
                @JsonProperty("PicId")
                private String picId;
                @JsonProperty("IsPositive")
                private IsPositiveDTO isPositive;

                @NoArgsConstructor
                @Data
                public static class RangesDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class UnitDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class OriginNameDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class ItemValueDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class IsPositiveDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }
            }
        }

        @NoArgsConstructor
        @Data
        public static class BasicInfoDTO {
            @JsonProperty("QualityConf")
            private Integer qualityConf;
            @JsonProperty("KeyName")
            private String keyName;
            @JsonProperty("Value")
            private String value;
            @JsonProperty("NormalValue")
            private String normalValue;
            @JsonProperty("Coords")
            private CoordsDTO coords;
            @JsonProperty("Id")
            private Integer id;
            @JsonProperty("PicId")
            private String picId;

            @NoArgsConstructor
            @Data
            public static class CoordsDTO {
                @JsonProperty("x")
                private Integer x;
                @JsonProperty("width")
                private Integer width;
                @JsonProperty("y")
                private Integer y;
                @JsonProperty("height")
                private Integer height;
            }
        }

        @NoArgsConstructor
        @Data
        public static class ImageExaminationDTO {
            @JsonProperty("ImageItemValues")
            private List<ImageItemValuesDTO> imageItemValues;
            @JsonProperty("ItemSetName")
            private String itemSetName;

            @NoArgsConstructor
            @Data
            public static class ImageItemValuesDTO {
                @JsonProperty("Ranges")
                private RangesDTO ranges;
                @JsonProperty("StructureResult")
                private StructureResultDTO structureResult;
                @JsonProperty("Unit")
                private UnitDTO unit;
                @JsonProperty("OriginName")
                private OriginNameDTO originName;
                @JsonProperty("ItemValue")
                private ItemValueDTO itemValue;
                @JsonProperty("StandardUnit")
                private String standardUnit;
                @JsonProperty("ItemName")
                private String itemName;
                @JsonProperty("StandardRange")
                private String standardRange;
                @JsonProperty("StandardFlag")
                private Boolean standardFlag;
                @JsonProperty("ItemFlag")
                private String itemFlag;
                @JsonProperty("PicId")
                private String picId;
                @JsonProperty("ExceptionConclusion")
                private ExceptionConclusionDTO exceptionConclusion;
                @JsonProperty("IsPositive")
                private IsPositiveDTO isPositive;
                @JsonProperty("Conclusion")
                private ConclusionDTO conclusion;

                @NoArgsConstructor
                @Data
                public static class RangesDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class StructureResultDTO {
                    @JsonProperty("OccupyingLesion")
                    private List<?> occupyingLesion;
                    @JsonProperty("Cdfi")
                    private CdfiDTO cdfi;
                    @JsonProperty("Organ")
                    private List<?> organ;

                    @NoArgsConstructor
                    @Data
                    public static class CdfiDTO {
                        @JsonProperty("QualityConf")
                        private Integer qualityConf;
                        @JsonProperty("KeyName")
                        private String keyName;
                        @JsonProperty("Value")
                        private String value;
                        @JsonProperty("NormalValue")
                        private String normalValue;
                        @JsonProperty("Coords")
                        private Object coords;
                        @JsonProperty("Id")
                        private Integer id;
                        @JsonProperty("PicId")
                        private String picId;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class UnitDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class OriginNameDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class ItemValueDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class ExceptionConclusionDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class IsPositiveDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }

                @NoArgsConstructor
                @Data
                public static class ConclusionDTO {
                    @JsonProperty("QualityConf")
                    private Integer qualityConf;
                    @JsonProperty("KeyName")
                    private String keyName;
                    @JsonProperty("Value")
                    private String value;
                    @JsonProperty("NormalValue")
                    private String normalValue;
                    @JsonProperty("Coords")
                    private CoordsDTO coords;
                    @JsonProperty("Id")
                    private Integer id;
                    @JsonProperty("PicId")
                    private String picId;

                    @NoArgsConstructor
                    @Data
                    public static class CoordsDTO {
                        @JsonProperty("x")
                        private Integer x;
                        @JsonProperty("width")
                        private Integer width;
                        @JsonProperty("y")
                        private Integer y;
                        @JsonProperty("height")
                        private Integer height;
                    }
                }
            }
        }

        @NoArgsConstructor
        @Data
        public static class ExceptionSetDTO {
            @JsonProperty("QualityConf")
            private Integer qualityConf;
            @JsonProperty("KeyName")
            private String keyName;
            @JsonProperty("Value")
            private String value;
            @JsonProperty("NormalValue")
            private String normalValue;
            @JsonProperty("Coords")
            private CoordsDTO coords;
            @JsonProperty("Id")
            private Integer id;
            @JsonProperty("PicId")
            private String picId;

            @NoArgsConstructor
            @Data
            public static class CoordsDTO {
                @JsonProperty("x")
                private Integer x;
                @JsonProperty("width")
                private Integer width;
                @JsonProperty("y")
                private Integer y;
                @JsonProperty("height")
                private Integer height;
            }
        }
    }

    @NoArgsConstructor
    @Data
    public static class HealthNotificationDTO {
        @JsonProperty("QualityConf")
        private Integer qualityConf;
        @JsonProperty("KeyName")
        private String keyName;
        @JsonProperty("Value")
        private String value;
        @JsonProperty("NormalValue")
        private String normalValue;
        @JsonProperty("Coords")
        private CoordsDTO coords;
        @JsonProperty("Id")
        private Integer id;
        @JsonProperty("PicId")
        private String picId;

        @NoArgsConstructor
        @Data
        public static class CoordsDTO {
            @JsonProperty("x")
            private Integer x;
            @JsonProperty("width")
            private Integer width;
            @JsonProperty("y")
            private Integer y;
            @JsonProperty("height")
            private Integer height;
        }
    }

    @NoArgsConstructor
    @Data
    public static class AccompanyInspectionDTO {
        @JsonProperty("QualityConf")
        private Integer qualityConf;
        @JsonProperty("KeyName")
        private String keyName;
        @JsonProperty("Value")
        private String value;
        @JsonProperty("NormalValue")
        private String normalValue;
        @JsonProperty("Coords")
        private CoordsDTO coords;
        @JsonProperty("Id")
        private Integer id;
        @JsonProperty("PicId")
        private String picId;

        @NoArgsConstructor
        @Data
        public static class CoordsDTO {
            @JsonProperty("x")
            private Integer x;
            @JsonProperty("width")
            private Integer width;
            @JsonProperty("y")
            private Integer y;
            @JsonProperty("height")
            private Integer height;
        }
    }

    @NoArgsConstructor
    @Data
    public static class ImageSetDTO {
        @JsonProperty("Pic64")
        private String pic64;
        @JsonProperty("PicId")
        private String picId;
        @JsonProperty("PicType")
        private String picType;
    }

    @NoArgsConstructor
    @Data
    public static class ExceptionSetDTO {
        @JsonProperty("Path")
        private String path;
        @JsonProperty("ExceptionValues")
        private List<ExceptionValuesDTO> exceptionValues;

        @NoArgsConstructor
        @Data
        public static class ExceptionValuesDTO {
            @JsonProperty("Unit")
            private String unit;
            @JsonProperty("Range")
            private String range;
            @JsonProperty("Flag")
            private String flag;
            @JsonProperty("Name")
            private String name;
            @JsonProperty("Value")
            private String value;
            @JsonProperty("Key")
            private String key;
        }
    }
}
