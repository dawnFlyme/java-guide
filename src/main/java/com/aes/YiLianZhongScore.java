
package com.aes;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import javax.annotation.Generated;
import java.util.HashMap;
import java.util.Map;


/**
 * yilianzhong Score
 * 
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "score1",
    "score2"
})
@Generated("jsonschema2pojo")
public class YiLianZhongScore implements java.io.Serializable {

    /**
     *  评分1 费用评分
     * 
     */
    @JsonProperty("score1")
    private Double score1;
    /**
     *  评分2 ICD评分
     * 
     */
    @JsonProperty("score2")
    private Double score2;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    /**
     *  评分1 费用评分
     * 
     */
    @JsonProperty("score1")
    public Double getScore1() {
        return score1;
    }

    /**
     *  评分1 费用评分
     * 
     */
    @JsonProperty("score1")
    public void setScore1(Double score1) {
        this.score1 = score1;
    }

    public YiLianZhongScore withScore1(Double score1) {
        this.score1 = score1;
        return this;
    }

    /**
     *  评分2 ICD评分
     * 
     */
    @JsonProperty("score2")
    public Double getScore2() {
        return score2;
    }

    /**
     *  评分2 ICD评分
     * 
     */
    @JsonProperty("score2")
    public void setScore2(Double score2) {
        this.score2 = score2;
    }

    public YiLianZhongScore withScore2(Double score2) {
        this.score2 = score2;
        return this;
    }

    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

    public YiLianZhongScore withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(YiLianZhongScore.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("score1");
        sb.append('=');
        sb.append(((this.score1 == null)?"<null>":this.score1));
        sb.append(',');
        sb.append("score2");
        sb.append('=');
        sb.append(((this.score2 == null)?"<null>":this.score2));
        sb.append(',');
        sb.append("additionalProperties");
        sb.append('=');
        sb.append(((this.additionalProperties == null)?"<null>":this.additionalProperties));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = ((result* 31)+((this.score1 == null)? 0 :this.score1 .hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.score2 == null)? 0 :this.score2 .hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof YiLianZhongScore) == false) {
            return false;
        }
        YiLianZhongScore rhs = ((YiLianZhongScore) other);
        return ((((this.score1 == rhs.score1)||((this.score1 != null)&&this.score1 .equals(rhs.score1)))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.score2 == rhs.score2)||((this.score2 != null)&&this.score2 .equals(rhs.score2))));
    }


}
