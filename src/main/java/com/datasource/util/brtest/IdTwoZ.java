
package com.datasource.util.brtest;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import javax.annotation.Generated;
import java.util.HashMap;
import java.util.Map;


/**
 * 身份证二要素验证
 * 
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "MESSAGE",
    "guid",
    "costTime",
    "RESULT"
})
@Generated("jsonschema2pojo")
public class IdTwoZ {

    /**
     * message
     * 
     */
    @JsonProperty("MESSAGE")
    @JsonPropertyDescription("message")
    private String message;
    /**
     * guid
     * 
     */
    @JsonProperty("guid")
    @JsonPropertyDescription("guid")
    private String guid;
    /**
     * 花费时间
     * 
     */
    @JsonProperty("costTime")
    @JsonPropertyDescription("\u82b1\u8d39\u65f6\u95f4")
    private Integer costTime;
    /**
     * 返回结果
     * 
     */
    @JsonProperty("RESULT")
    @JsonPropertyDescription("\u8fd4\u56de\u7ed3\u679c")
    private String result;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    /**
     * message
     * 
     */
    @JsonProperty("MESSAGE")
    public String getMessage() {
        return message;
    }

    /**
     * message
     * 
     */
    @JsonProperty("MESSAGE")
    public void setMessage(String message) {
        this.message = message;
    }

    public IdTwoZ withMessage(String message) {
        this.message = message;
        return this;
    }

    /**
     * guid
     * 
     */
    @JsonProperty("guid")
    public String getGuid() {
        return guid;
    }

    /**
     * guid
     * 
     */
    @JsonProperty("guid")
    public void setGuid(String guid) {
        this.guid = guid;
    }

    public IdTwoZ withGuid(String guid) {
        this.guid = guid;
        return this;
    }

    /**
     * 花费时间
     * 
     */
    @JsonProperty("costTime")
    public Integer getCostTime() {
        return costTime;
    }

    /**
     * 花费时间
     * 
     */
    @JsonProperty("costTime")
    public void setCostTime(Integer costTime) {
        this.costTime = costTime;
    }

    public IdTwoZ withCostTime(Integer costTime) {
        this.costTime = costTime;
        return this;
    }

    /**
     * 返回结果
     * 
     */
    @JsonProperty("RESULT")
    public String getResult() {
        return result;
    }

    /**
     * 返回结果
     * 
     */
    @JsonProperty("RESULT")
    public void setResult(String result) {
        this.result = result;
    }

    public IdTwoZ withResult(String result) {
        this.result = result;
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

    public IdTwoZ withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(IdTwoZ.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("message");
        sb.append('=');
        sb.append(((this.message == null)?"<null>":this.message));
        sb.append(',');
        sb.append("guid");
        sb.append('=');
        sb.append(((this.guid == null)?"<null>":this.guid));
        sb.append(',');
        sb.append("costTime");
        sb.append('=');
        sb.append(((this.costTime == null)?"<null>":this.costTime));
        sb.append(',');
        sb.append("result");
        sb.append('=');
        sb.append(((this.result == null)?"<null>":this.result));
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
        result = ((result* 31)+((this.result == null)? 0 :this.result.hashCode()));
        result = ((result* 31)+((this.guid == null)? 0 :this.guid.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.message == null)? 0 :this.message.hashCode()));
        result = ((result* 31)+((this.costTime == null)? 0 :this.costTime.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof IdTwoZ) == false) {
            return false;
        }
        IdTwoZ rhs = ((IdTwoZ) other);
        return ((((((this.result == rhs.result)||((this.result!= null)&&this.result.equals(rhs.result)))&&((this.guid == rhs.guid)||((this.guid!= null)&&this.guid.equals(rhs.guid))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.message == rhs.message)||((this.message!= null)&&this.message.equals(rhs.message))))&&((this.costTime == rhs.costTime)||((this.costTime!= null)&&this.costTime.equals(rhs.costTime))));
    }

}
