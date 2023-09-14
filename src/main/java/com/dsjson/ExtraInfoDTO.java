package com.dsjson;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.intellij.lang.annotations.Language;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExtraInfoDTO {


    private String fieldName;

    private String fieldText;

    @JsonProperty("fieldValue")
    public void setFieldValue(String fieldValue){
        this.fieldText = fieldValue;
    }

    @JsonProperty("fieldText")
    public void setFieldText(String fieldText){
        this.fieldText = fieldText;
    }

    // 测试
    public static void main(String[] args) {
        @Language("JSON") String json = "{\"fieldName\":\"a\",\"fieldValue\":\"12345\",\"fieldText\":\"ddddd\"}";
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            ExtraInfoDTO extraInfoDTO = objectMapper.readValue(json, ExtraInfoDTO.class);
            System.out.println(extraInfoDTO);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
