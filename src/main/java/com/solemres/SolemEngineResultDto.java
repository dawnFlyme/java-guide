package com.solemres;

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

    @NoArgsConstructor
    @Data
    public static class LoadingDTO {
        @JsonProperty("life")
        private String life;
        @JsonProperty("ci")
        private String ci;
        @JsonProperty("accidentaldeath")
        private String accidentaldeath;
        @JsonProperty("medexhosp")
        private String medexhosp;
        @JsonProperty("medexnonhosp")
        private String medexnonhosp;
    }

}
