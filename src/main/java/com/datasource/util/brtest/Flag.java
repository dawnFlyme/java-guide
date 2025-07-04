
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
 *  命中标识 
 * 
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "idtwo_z",
    "custportrait_fz",
    "behaviorisk_fz",
    "insuranceva_fz"
})
@Generated("jsonschema2pojo")
public class Flag {

    /**
     * flag
     * 
     */
    @JsonProperty("idtwo_z")
    @JsonPropertyDescription("flag")
    private String idtwoZ;
    /**
     * flag
     * 
     */
    @JsonProperty("custportrait_fz")
    @JsonPropertyDescription("flag")
    private String custportraitFz;
    /**
     * flag
     * 
     */
    @JsonProperty("behaviorisk_fz")
    @JsonPropertyDescription("flag")
    private String behavioriskFz;
    /**
     * flag
     * 
     */
    @JsonProperty("insuranceva_fz")
    @JsonPropertyDescription("flag")
    private String insurancevaFz;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    /**
     * flag
     * 
     */
    @JsonProperty("idtwo_z")
    public String getIdtwoZ() {
        return idtwoZ;
    }

    /**
     * flag
     * 
     */
    @JsonProperty("idtwo_z")
    public void setIdtwoZ(String idtwoZ) {
        this.idtwoZ = idtwoZ;
    }

    public Flag withIdtwoZ(String idtwoZ) {
        this.idtwoZ = idtwoZ;
        return this;
    }

    /**
     * flag
     * 
     */
    @JsonProperty("custportrait_fz")
    public String getCustportraitFz() {
        return custportraitFz;
    }

    /**
     * flag
     * 
     */
    @JsonProperty("custportrait_fz")
    public void setCustportraitFz(String custportraitFz) {
        this.custportraitFz = custportraitFz;
    }

    public Flag withCustportraitFz(String custportraitFz) {
        this.custportraitFz = custportraitFz;
        return this;
    }

    /**
     * flag
     * 
     */
    @JsonProperty("behaviorisk_fz")
    public String getBehavioriskFz() {
        return behavioriskFz;
    }

    /**
     * flag
     * 
     */
    @JsonProperty("behaviorisk_fz")
    public void setBehavioriskFz(String behavioriskFz) {
        this.behavioriskFz = behavioriskFz;
    }

    public Flag withBehavioriskFz(String behavioriskFz) {
        this.behavioriskFz = behavioriskFz;
        return this;
    }

    /**
     * flag
     * 
     */
    @JsonProperty("insuranceva_fz")
    public String getInsurancevaFz() {
        return insurancevaFz;
    }

    /**
     * flag
     * 
     */
    @JsonProperty("insuranceva_fz")
    public void setInsurancevaFz(String insurancevaFz) {
        this.insurancevaFz = insurancevaFz;
    }

    public Flag withInsurancevaFz(String insurancevaFz) {
        this.insurancevaFz = insurancevaFz;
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

    public Flag withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Flag.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("idtwoZ");
        sb.append('=');
        sb.append(((this.idtwoZ == null)?"<null>":this.idtwoZ));
        sb.append(',');
        sb.append("custportraitFz");
        sb.append('=');
        sb.append(((this.custportraitFz == null)?"<null>":this.custportraitFz));
        sb.append(',');
        sb.append("behavioriskFz");
        sb.append('=');
        sb.append(((this.behavioriskFz == null)?"<null>":this.behavioriskFz));
        sb.append(',');
        sb.append("insurancevaFz");
        sb.append('=');
        sb.append(((this.insurancevaFz == null)?"<null>":this.insurancevaFz));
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
        result = ((result* 31)+((this.behavioriskFz == null)? 0 :this.behavioriskFz.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.idtwoZ == null)? 0 :this.idtwoZ.hashCode()));
        result = ((result* 31)+((this.custportraitFz == null)? 0 :this.custportraitFz.hashCode()));
        result = ((result* 31)+((this.insurancevaFz == null)? 0 :this.insurancevaFz.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof Flag) == false) {
            return false;
        }
        Flag rhs = ((Flag) other);
        return ((((((this.behavioriskFz == rhs.behavioriskFz)||((this.behavioriskFz!= null)&&this.behavioriskFz.equals(rhs.behavioriskFz)))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.idtwoZ == rhs.idtwoZ)||((this.idtwoZ!= null)&&this.idtwoZ.equals(rhs.idtwoZ))))&&((this.custportraitFz == rhs.custportraitFz)||((this.custportraitFz!= null)&&this.custportraitFz.equals(rhs.custportraitFz))))&&((this.insurancevaFz == rhs.insurancevaFz)||((this.insurancevaFz!= null)&&this.insurancevaFz.equals(rhs.insurancevaFz))));
    }

}
