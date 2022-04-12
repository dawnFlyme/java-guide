package com.ocr;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
public class MappingData {
    @JsonProperty("conclusions")
    private List<ConclusionsDTO> conclusions;
    @JsonProperty("providers")
    private List<ProvidersDTO> providers;
    @JsonProperty("smokeFlag")
    private List<SmokeFlagDTO> smokeFlag;
    @JsonProperty("sexFlag")
    private List<SexFlagDTO> sexFlag;
    @JsonProperty("units")
    private List<UnitsDTO> units;
    @JsonProperty("fields")
    private List<FieldsDTO> fields;

    @NoArgsConstructor
    @Data
    public static class ConclusionsDTO {
        @JsonProperty("conclusion")
        private String conclusion;
        @JsonProperty("code")
        private Integer code;
    }

    @NoArgsConstructor
    @Data
    public static class ProvidersDTO {
        @JsonProperty("enName")
        private String enName;
        @JsonProperty("cnName")
        private String cnName;
    }

    @NoArgsConstructor
    @Data
    public static class SmokeFlagDTO {
        @JsonProperty("name")
        private String name;
        @JsonProperty("code")
        private Integer code;
    }

    @NoArgsConstructor
    @Data
    public static class SexFlagDTO {
        @JsonProperty("name")
        private String name;
        @JsonProperty("code")
        private Integer code;
    }

    @NoArgsConstructor
    @Data
    public static class UnitsDTO {
        @JsonProperty("provider")
        private String provider;
        @JsonProperty("org")
        private String org;
        @JsonProperty("enUnit")
        private String enUnit;
        @JsonProperty("cnUnit")
        private String cnUnit;
        @JsonProperty("enName")
        private String enName;
    }

    @NoArgsConstructor
    @Data
    public static class FieldsDTO {
        @JsonProperty("provider")
        private String provider;
        @JsonProperty("org")
        private String org;
        @JsonProperty("enField")
        private String enField;
        @JsonProperty("cnField")
        private String cnField;
        @JsonProperty("enName")
        private String enName;
    }
}
