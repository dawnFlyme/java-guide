package com.solemres;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@NoArgsConstructor
@Data
public class SolemEngineResultDto {

    @JsonProperty("Loading")
    private LoadingDTO loading;
    @JsonProperty("Details")
    private Map<String, Object> details;

    @JsonProperty("Reports")
    private Map<String, Object> reports;

    @JsonProperty("Errors")
    private String errors;

    @NoArgsConstructor
    @Data
    public static class LoadingDTO {
        @JsonProperty("life")
        private String life;
        @JsonProperty("ci")
        private String ci;
        @JsonProperty("accidentaldeath")
        private String accidentaldeath;
        @JsonProperty("ad")
        private String ad;
        @JsonProperty("medexhosp")
        private String medexhosp;

        @JsonProperty("medexnonhosp")
        private String medexnonhosp;

        @JsonProperty("medex_nonhosp")
        private String medexNonhosp;

        @JsonProperty("missdoc")
        private String missdoc;
        @JsonProperty("nonstd")
        private String nonstd;
    }

}

