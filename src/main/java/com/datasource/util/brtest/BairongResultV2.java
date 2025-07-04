
package com.datasource.util.brtest;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import javax.annotation.Generated;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;


/**
 *  bairong 四个产品 result
 * 
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "code",
    "swift_number",
    "Flag",
    "IdTwo_z",
    "BehavioRisk_fz",
    "InsurancEva_fz",
    "Custportrait_fz"
})
@Generated("jsonschema2pojo")
public class BairongResultV2 implements Serializable
{

    /**
     * rsp code : 00 is success
     * 
     */
    @JsonProperty("code")
    @JsonPropertyDescription("rsp code : 00 is success")
    private String code;
    /**
     *  流水号 
     * 
     */
    @JsonProperty("swift_number")
    @JsonPropertyDescription(" \u6d41\u6c34\u53f7 ")
    private String swiftNumber;
    /**
     *  命中标识 
     * 
     */
    @JsonProperty("Flag")
    @JsonPropertyDescription(" \u547d\u4e2d\u6807\u8bc6 ")
    private Flag flag;
    /**
     * 身份证二要素验证
     * 
     */
    @JsonProperty("IdTwo_z")
    @JsonPropertyDescription("\u8eab\u4efd\u8bc1\u4e8c\u8981\u7d20\u9a8c\u8bc1")
    private IdTwoZ idTwoZ;
    /**
     * 行为风险分
     * 
     */
    @JsonProperty("BehavioRisk_fz")
    @JsonPropertyDescription("\u884c\u4e3a\u98ce\u9669\u5206")
    private BehavioRiskFz behavioRiskFz;
    /**
     *  保险意向分 
     * 
     */
    @JsonProperty("InsurancEva_fz")
    @JsonPropertyDescription(" \u4fdd\u9669\u610f\u5411\u5206 ")
    private InsurancEvaFz insurancEvaFz;
    /**
     * 客户画像分
     * 
     */
    @JsonProperty("Custportrait_fz")
    @JsonPropertyDescription("\u5ba2\u6237\u753b\u50cf\u5206")
    private CustportraitFz custportraitFz;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    /**
     * rsp code : 00 is success
     * 
     */
    @JsonProperty("code")
    public String getCode() {
        return code;
    }

    /**
     * rsp code : 00 is success
     * 
     */
    @JsonProperty("code")
    public void setCode(String code) {
        this.code = code;
    }

    public BairongResultV2 withCode(String code) {
        this.code = code;
        return this;
    }

    /**
     *  流水号 
     * 
     */
    @JsonProperty("swift_number")
    public String getSwiftNumber() {
        return swiftNumber;
    }

    /**
     *  流水号 
     * 
     */
    @JsonProperty("swift_number")
    public void setSwiftNumber(String swiftNumber) {
        this.swiftNumber = swiftNumber;
    }

    public BairongResultV2 withSwiftNumber(String swiftNumber) {
        this.swiftNumber = swiftNumber;
        return this;
    }

    /**
     *  命中标识 
     * 
     */
    @JsonProperty("Flag")
    public Flag getFlag() {
        return flag;
    }

    /**
     *  命中标识 
     * 
     */
    @JsonProperty("Flag")
    public void setFlag(Flag flag) {
        this.flag = flag;
    }

    public BairongResultV2 withFlag(Flag flag) {
        this.flag = flag;
        return this;
    }

    /**
     * 身份证二要素验证
     * 
     */
    @JsonProperty("IdTwo_z")
    public IdTwoZ getIdTwoZ() {
        return idTwoZ;
    }

    /**
     * 身份证二要素验证
     * 
     */
    @JsonProperty("IdTwo_z")
    public void setIdTwoZ(IdTwoZ idTwoZ) {
        this.idTwoZ = idTwoZ;
    }

    public BairongResultV2 withIdTwoZ(IdTwoZ idTwoZ) {
        this.idTwoZ = idTwoZ;
        return this;
    }

    /**
     * 行为风险分
     * 
     */
    @JsonProperty("BehavioRisk_fz")
    public BehavioRiskFz getBehavioRiskFz() {
        return behavioRiskFz;
    }

    /**
     * 行为风险分
     * 
     */
    @JsonProperty("BehavioRisk_fz")
    public void setBehavioRiskFz(BehavioRiskFz behavioRiskFz) {
        this.behavioRiskFz = behavioRiskFz;
    }

    public BairongResultV2 withBehavioRiskFz(BehavioRiskFz behavioRiskFz) {
        this.behavioRiskFz = behavioRiskFz;
        return this;
    }

    /**
     *  保险意向分 
     * 
     */
    @JsonProperty("InsurancEva_fz")
    public InsurancEvaFz getInsurancEvaFz() {
        return insurancEvaFz;
    }

    /**
     *  保险意向分 
     * 
     */
    @JsonProperty("InsurancEva_fz")
    public void setInsurancEvaFz(InsurancEvaFz insurancEvaFz) {
        this.insurancEvaFz = insurancEvaFz;
    }

    public BairongResultV2 withInsurancEvaFz(InsurancEvaFz insurancEvaFz) {
        this.insurancEvaFz = insurancEvaFz;
        return this;
    }

    /**
     * 客户画像分
     * 
     */
    @JsonProperty("Custportrait_fz")
    public CustportraitFz getCustportraitFz() {
        return custportraitFz;
    }

    /**
     * 客户画像分
     * 
     */
    @JsonProperty("Custportrait_fz")
    public void setCustportraitFz(CustportraitFz custportraitFz) {
        this.custportraitFz = custportraitFz;
    }

    public BairongResultV2 withCustportraitFz(CustportraitFz custportraitFz) {
        this.custportraitFz = custportraitFz;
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

    public BairongResultV2 withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(BairongResultV2 .class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("code");
        sb.append('=');
        sb.append(((this.code == null)?"<null>":this.code));
        sb.append(',');
        sb.append("swiftNumber");
        sb.append('=');
        sb.append(((this.swiftNumber == null)?"<null>":this.swiftNumber));
        sb.append(',');
        sb.append("flag");
        sb.append('=');
        sb.append(((this.flag == null)?"<null>":this.flag));
        sb.append(',');
        sb.append("idTwoZ");
        sb.append('=');
        sb.append(((this.idTwoZ == null)?"<null>":this.idTwoZ));
        sb.append(',');
        sb.append("behavioRiskFz");
        sb.append('=');
        sb.append(((this.behavioRiskFz == null)?"<null>":this.behavioRiskFz));
        sb.append(',');
        sb.append("insurancEvaFz");
        sb.append('=');
        sb.append(((this.insurancEvaFz == null)?"<null>":this.insurancEvaFz));
        sb.append(',');
        sb.append("custportraitFz");
        sb.append('=');
        sb.append(((this.custportraitFz == null)?"<null>":this.custportraitFz));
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
        result = ((result* 31)+((this.insurancEvaFz == null)? 0 :this.insurancEvaFz.hashCode()));
        result = ((result* 31)+((this.code == null)? 0 :this.code.hashCode()));
        result = ((result* 31)+((this.flag == null)? 0 :this.flag.hashCode()));
        result = ((result* 31)+((this.behavioRiskFz == null)? 0 :this.behavioRiskFz.hashCode()));
        result = ((result* 31)+((this.swiftNumber == null)? 0 :this.swiftNumber.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.custportraitFz == null)? 0 :this.custportraitFz.hashCode()));
        result = ((result* 31)+((this.idTwoZ == null)? 0 :this.idTwoZ.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof BairongResultV2) == false) {
            return false;
        }
        BairongResultV2 rhs = ((BairongResultV2) other);
        return (((((((((this.insurancEvaFz == rhs.insurancEvaFz)||((this.insurancEvaFz!= null)&&this.insurancEvaFz.equals(rhs.insurancEvaFz)))&&((this.code == rhs.code)||((this.code!= null)&&this.code.equals(rhs.code))))&&((this.flag == rhs.flag)||((this.flag!= null)&&this.flag.equals(rhs.flag))))&&((this.behavioRiskFz == rhs.behavioRiskFz)||((this.behavioRiskFz!= null)&&this.behavioRiskFz.equals(rhs.behavioRiskFz))))&&((this.swiftNumber == rhs.swiftNumber)||((this.swiftNumber!= null)&&this.swiftNumber.equals(rhs.swiftNumber))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.custportraitFz == rhs.custportraitFz)||((this.custportraitFz!= null)&&this.custportraitFz.equals(rhs.custportraitFz))))&&((this.idTwoZ == rhs.idTwoZ)||((this.idTwoZ!= null)&&this.idTwoZ.equals(rhs.idTwoZ))));
    }

}
