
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
 *  保险意向分 
 * 
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "ieae_m6_id_allnum_d",
    "ieae_m6_id_orgnum_d",
    "ieae_m6_id_bank_allnum_d",
    "ieae_m6_id_bank_orgnum_d",
    "ieae_m6_id_nbank_allnum_d",
    "ieae_m6_id_nbank_orgnum_d",
    "ieae_m6_id_avg_monnum",
    "ieae_m6_cell_allnum_d",
    "ieae_m6_cell_orgnum_d",
    "ieae_m6_cell_bank_allnum_d",
    "ieae_m6_cell_bank_orgnum_d",
    "ieae_m6_cell_nbank_allnum_d",
    "ieae_m6_cell_nbank_orgnum_d",
    "ieae_m6_cell_avg_monnum"
})
@Generated("jsonschema2pojo")
public class InsurancEvaFz {

    /**
     * 近6个月，通过身份证号查询，申请总次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_allnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u7533\u8bf7\u603b\u6b21\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6IdAllnumD;
    /**
     * 近6个月，通过身份证号查询，申请总机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_orgnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u7533\u8bf7\u603b\u673a\u6784\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6IdOrgnumD;
    /**
     * 近6个月，通过身份证号查询，在银行机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_bank_allnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u5728\u94f6\u884c\u673a\u6784\u7533\u8bf7\u6b21\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6IdBankAllnumD;
    /**
     * 近6个月，通过身份证号查询，在银行机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_bank_orgnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u5728\u94f6\u884c\u673a\u6784\u7533\u8bf7\u673a\u6784\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6IdBankOrgnumD;
    /**
     * 近6个月，通过身份证号查询，在非银机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_nbank_allnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u5728\u975e\u94f6\u673a\u6784\u7533\u8bf7\u6b21\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6IdNbankAllnumD;
    /**
     * 近6个月，通过身份证号查询，在非银机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_nbank_orgnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u5728\u975e\u94f6\u673a\u6784\u7533\u8bf7\u673a\u6784\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6IdNbankOrgnumD;
    /**
     * 近6个月，通过身份证号查询，平均每月申请次数（有申请月份平均）
     * 
     */
    @JsonProperty("ieae_m6_id_avg_monnum")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u5e73\u5747\u6bcf\u6708\u7533\u8bf7\u6b21\u6570\uff08\u6709\u7533\u8bf7\u6708\u4efd\u5e73\u5747\uff09")
    private String ieaeM6IdAvgMonnum;
    /**
     * 近6个月，通过手机号查询，申请总次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_allnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u7533\u8bf7\u603b\u6b21\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6CellAllnumD;
    /**
     * 近6个月，通过手机号查询，申请总机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_orgnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u7533\u8bf7\u603b\u673a\u6784\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6CellOrgnumD;
    /**
     * 近6个月，通过手机号查询，在银行机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_bank_allnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u5728\u94f6\u884c\u673a\u6784\u7533\u8bf7\u6b21\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6CellBankAllnumD;
    /**
     * 近6个月，通过手机号查询，在银行机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_bank_orgnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u5728\u94f6\u884c\u673a\u6784\u7533\u8bf7\u673a\u6784\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6CellBankOrgnumD;
    /**
     * 近6个月，通过手机号查询，在非银机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_nbank_allnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u5728\u975e\u94f6\u673a\u6784\u7533\u8bf7\u6b21\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6CellNbankAllnumD;
    /**
     * 近6个月，通过手机号查询，在非银机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_nbank_orgnum_d")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u5728\u975e\u94f6\u673a\u6784\u7533\u8bf7\u673a\u6784\u6570\uff08\u53bb\u91cd\u540e\uff09")
    private String ieaeM6CellNbankOrgnumD;
    /**
     * 近6个月，通过手机号查询，平均每月申请次数（有申请月份平均）
     * 
     */
    @JsonProperty("ieae_m6_cell_avg_monnum")
    @JsonPropertyDescription("\u8fd16\u4e2a\u6708\uff0c\u901a\u8fc7\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u5e73\u5747\u6bcf\u6708\u7533\u8bf7\u6b21\u6570\uff08\u6709\u7533\u8bf7\u6708\u4efd\u5e73\u5747\uff09")
    private String ieaeM6CellAvgMonnum;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    /**
     * 近6个月，通过身份证号查询，申请总次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_allnum_d")
    public String getIeaeM6IdAllnumD() {
        return ieaeM6IdAllnumD;
    }

    /**
     * 近6个月，通过身份证号查询，申请总次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_allnum_d")
    public void setIeaeM6IdAllnumD(String ieaeM6IdAllnumD) {
        this.ieaeM6IdAllnumD = ieaeM6IdAllnumD;
    }

    public InsurancEvaFz withIeaeM6IdAllnumD(String ieaeM6IdAllnumD) {
        this.ieaeM6IdAllnumD = ieaeM6IdAllnumD;
        return this;
    }

    /**
     * 近6个月，通过身份证号查询，申请总机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_orgnum_d")
    public String getIeaeM6IdOrgnumD() {
        return ieaeM6IdOrgnumD;
    }

    /**
     * 近6个月，通过身份证号查询，申请总机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_orgnum_d")
    public void setIeaeM6IdOrgnumD(String ieaeM6IdOrgnumD) {
        this.ieaeM6IdOrgnumD = ieaeM6IdOrgnumD;
    }

    public InsurancEvaFz withIeaeM6IdOrgnumD(String ieaeM6IdOrgnumD) {
        this.ieaeM6IdOrgnumD = ieaeM6IdOrgnumD;
        return this;
    }

    /**
     * 近6个月，通过身份证号查询，在银行机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_bank_allnum_d")
    public String getIeaeM6IdBankAllnumD() {
        return ieaeM6IdBankAllnumD;
    }

    /**
     * 近6个月，通过身份证号查询，在银行机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_bank_allnum_d")
    public void setIeaeM6IdBankAllnumD(String ieaeM6IdBankAllnumD) {
        this.ieaeM6IdBankAllnumD = ieaeM6IdBankAllnumD;
    }

    public InsurancEvaFz withIeaeM6IdBankAllnumD(String ieaeM6IdBankAllnumD) {
        this.ieaeM6IdBankAllnumD = ieaeM6IdBankAllnumD;
        return this;
    }

    /**
     * 近6个月，通过身份证号查询，在银行机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_bank_orgnum_d")
    public String getIeaeM6IdBankOrgnumD() {
        return ieaeM6IdBankOrgnumD;
    }

    /**
     * 近6个月，通过身份证号查询，在银行机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_bank_orgnum_d")
    public void setIeaeM6IdBankOrgnumD(String ieaeM6IdBankOrgnumD) {
        this.ieaeM6IdBankOrgnumD = ieaeM6IdBankOrgnumD;
    }

    public InsurancEvaFz withIeaeM6IdBankOrgnumD(String ieaeM6IdBankOrgnumD) {
        this.ieaeM6IdBankOrgnumD = ieaeM6IdBankOrgnumD;
        return this;
    }

    /**
     * 近6个月，通过身份证号查询，在非银机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_nbank_allnum_d")
    public String getIeaeM6IdNbankAllnumD() {
        return ieaeM6IdNbankAllnumD;
    }

    /**
     * 近6个月，通过身份证号查询，在非银机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_nbank_allnum_d")
    public void setIeaeM6IdNbankAllnumD(String ieaeM6IdNbankAllnumD) {
        this.ieaeM6IdNbankAllnumD = ieaeM6IdNbankAllnumD;
    }

    public InsurancEvaFz withIeaeM6IdNbankAllnumD(String ieaeM6IdNbankAllnumD) {
        this.ieaeM6IdNbankAllnumD = ieaeM6IdNbankAllnumD;
        return this;
    }

    /**
     * 近6个月，通过身份证号查询，在非银机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_nbank_orgnum_d")
    public String getIeaeM6IdNbankOrgnumD() {
        return ieaeM6IdNbankOrgnumD;
    }

    /**
     * 近6个月，通过身份证号查询，在非银机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_id_nbank_orgnum_d")
    public void setIeaeM6IdNbankOrgnumD(String ieaeM6IdNbankOrgnumD) {
        this.ieaeM6IdNbankOrgnumD = ieaeM6IdNbankOrgnumD;
    }

    public InsurancEvaFz withIeaeM6IdNbankOrgnumD(String ieaeM6IdNbankOrgnumD) {
        this.ieaeM6IdNbankOrgnumD = ieaeM6IdNbankOrgnumD;
        return this;
    }

    /**
     * 近6个月，通过身份证号查询，平均每月申请次数（有申请月份平均）
     * 
     */
    @JsonProperty("ieae_m6_id_avg_monnum")
    public String getIeaeM6IdAvgMonnum() {
        return ieaeM6IdAvgMonnum;
    }

    /**
     * 近6个月，通过身份证号查询，平均每月申请次数（有申请月份平均）
     * 
     */
    @JsonProperty("ieae_m6_id_avg_monnum")
    public void setIeaeM6IdAvgMonnum(String ieaeM6IdAvgMonnum) {
        this.ieaeM6IdAvgMonnum = ieaeM6IdAvgMonnum;
    }

    public InsurancEvaFz withIeaeM6IdAvgMonnum(String ieaeM6IdAvgMonnum) {
        this.ieaeM6IdAvgMonnum = ieaeM6IdAvgMonnum;
        return this;
    }

    /**
     * 近6个月，通过手机号查询，申请总次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_allnum_d")
    public String getIeaeM6CellAllnumD() {
        return ieaeM6CellAllnumD;
    }

    /**
     * 近6个月，通过手机号查询，申请总次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_allnum_d")
    public void setIeaeM6CellAllnumD(String ieaeM6CellAllnumD) {
        this.ieaeM6CellAllnumD = ieaeM6CellAllnumD;
    }

    public InsurancEvaFz withIeaeM6CellAllnumD(String ieaeM6CellAllnumD) {
        this.ieaeM6CellAllnumD = ieaeM6CellAllnumD;
        return this;
    }

    /**
     * 近6个月，通过手机号查询，申请总机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_orgnum_d")
    public String getIeaeM6CellOrgnumD() {
        return ieaeM6CellOrgnumD;
    }

    /**
     * 近6个月，通过手机号查询，申请总机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_orgnum_d")
    public void setIeaeM6CellOrgnumD(String ieaeM6CellOrgnumD) {
        this.ieaeM6CellOrgnumD = ieaeM6CellOrgnumD;
    }

    public InsurancEvaFz withIeaeM6CellOrgnumD(String ieaeM6CellOrgnumD) {
        this.ieaeM6CellOrgnumD = ieaeM6CellOrgnumD;
        return this;
    }

    /**
     * 近6个月，通过手机号查询，在银行机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_bank_allnum_d")
    public String getIeaeM6CellBankAllnumD() {
        return ieaeM6CellBankAllnumD;
    }

    /**
     * 近6个月，通过手机号查询，在银行机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_bank_allnum_d")
    public void setIeaeM6CellBankAllnumD(String ieaeM6CellBankAllnumD) {
        this.ieaeM6CellBankAllnumD = ieaeM6CellBankAllnumD;
    }

    public InsurancEvaFz withIeaeM6CellBankAllnumD(String ieaeM6CellBankAllnumD) {
        this.ieaeM6CellBankAllnumD = ieaeM6CellBankAllnumD;
        return this;
    }

    /**
     * 近6个月，通过手机号查询，在银行机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_bank_orgnum_d")
    public String getIeaeM6CellBankOrgnumD() {
        return ieaeM6CellBankOrgnumD;
    }

    /**
     * 近6个月，通过手机号查询，在银行机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_bank_orgnum_d")
    public void setIeaeM6CellBankOrgnumD(String ieaeM6CellBankOrgnumD) {
        this.ieaeM6CellBankOrgnumD = ieaeM6CellBankOrgnumD;
    }

    public InsurancEvaFz withIeaeM6CellBankOrgnumD(String ieaeM6CellBankOrgnumD) {
        this.ieaeM6CellBankOrgnumD = ieaeM6CellBankOrgnumD;
        return this;
    }

    /**
     * 近6个月，通过手机号查询，在非银机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_nbank_allnum_d")
    public String getIeaeM6CellNbankAllnumD() {
        return ieaeM6CellNbankAllnumD;
    }

    /**
     * 近6个月，通过手机号查询，在非银机构申请次数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_nbank_allnum_d")
    public void setIeaeM6CellNbankAllnumD(String ieaeM6CellNbankAllnumD) {
        this.ieaeM6CellNbankAllnumD = ieaeM6CellNbankAllnumD;
    }

    public InsurancEvaFz withIeaeM6CellNbankAllnumD(String ieaeM6CellNbankAllnumD) {
        this.ieaeM6CellNbankAllnumD = ieaeM6CellNbankAllnumD;
        return this;
    }

    /**
     * 近6个月，通过手机号查询，在非银机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_nbank_orgnum_d")
    public String getIeaeM6CellNbankOrgnumD() {
        return ieaeM6CellNbankOrgnumD;
    }

    /**
     * 近6个月，通过手机号查询，在非银机构申请机构数（去重后）
     * 
     */
    @JsonProperty("ieae_m6_cell_nbank_orgnum_d")
    public void setIeaeM6CellNbankOrgnumD(String ieaeM6CellNbankOrgnumD) {
        this.ieaeM6CellNbankOrgnumD = ieaeM6CellNbankOrgnumD;
    }

    public InsurancEvaFz withIeaeM6CellNbankOrgnumD(String ieaeM6CellNbankOrgnumD) {
        this.ieaeM6CellNbankOrgnumD = ieaeM6CellNbankOrgnumD;
        return this;
    }

    /**
     * 近6个月，通过手机号查询，平均每月申请次数（有申请月份平均）
     * 
     */
    @JsonProperty("ieae_m6_cell_avg_monnum")
    public String getIeaeM6CellAvgMonnum() {
        return ieaeM6CellAvgMonnum;
    }

    /**
     * 近6个月，通过手机号查询，平均每月申请次数（有申请月份平均）
     * 
     */
    @JsonProperty("ieae_m6_cell_avg_monnum")
    public void setIeaeM6CellAvgMonnum(String ieaeM6CellAvgMonnum) {
        this.ieaeM6CellAvgMonnum = ieaeM6CellAvgMonnum;
    }

    public InsurancEvaFz withIeaeM6CellAvgMonnum(String ieaeM6CellAvgMonnum) {
        this.ieaeM6CellAvgMonnum = ieaeM6CellAvgMonnum;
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

    public InsurancEvaFz withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(InsurancEvaFz.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("ieaeM6IdAllnumD");
        sb.append('=');
        sb.append(((this.ieaeM6IdAllnumD == null)?"<null>":this.ieaeM6IdAllnumD));
        sb.append(',');
        sb.append("ieaeM6IdOrgnumD");
        sb.append('=');
        sb.append(((this.ieaeM6IdOrgnumD == null)?"<null>":this.ieaeM6IdOrgnumD));
        sb.append(',');
        sb.append("ieaeM6IdBankAllnumD");
        sb.append('=');
        sb.append(((this.ieaeM6IdBankAllnumD == null)?"<null>":this.ieaeM6IdBankAllnumD));
        sb.append(',');
        sb.append("ieaeM6IdBankOrgnumD");
        sb.append('=');
        sb.append(((this.ieaeM6IdBankOrgnumD == null)?"<null>":this.ieaeM6IdBankOrgnumD));
        sb.append(',');
        sb.append("ieaeM6IdNbankAllnumD");
        sb.append('=');
        sb.append(((this.ieaeM6IdNbankAllnumD == null)?"<null>":this.ieaeM6IdNbankAllnumD));
        sb.append(',');
        sb.append("ieaeM6IdNbankOrgnumD");
        sb.append('=');
        sb.append(((this.ieaeM6IdNbankOrgnumD == null)?"<null>":this.ieaeM6IdNbankOrgnumD));
        sb.append(',');
        sb.append("ieaeM6IdAvgMonnum");
        sb.append('=');
        sb.append(((this.ieaeM6IdAvgMonnum == null)?"<null>":this.ieaeM6IdAvgMonnum));
        sb.append(',');
        sb.append("ieaeM6CellAllnumD");
        sb.append('=');
        sb.append(((this.ieaeM6CellAllnumD == null)?"<null>":this.ieaeM6CellAllnumD));
        sb.append(',');
        sb.append("ieaeM6CellOrgnumD");
        sb.append('=');
        sb.append(((this.ieaeM6CellOrgnumD == null)?"<null>":this.ieaeM6CellOrgnumD));
        sb.append(',');
        sb.append("ieaeM6CellBankAllnumD");
        sb.append('=');
        sb.append(((this.ieaeM6CellBankAllnumD == null)?"<null>":this.ieaeM6CellBankAllnumD));
        sb.append(',');
        sb.append("ieaeM6CellBankOrgnumD");
        sb.append('=');
        sb.append(((this.ieaeM6CellBankOrgnumD == null)?"<null>":this.ieaeM6CellBankOrgnumD));
        sb.append(',');
        sb.append("ieaeM6CellNbankAllnumD");
        sb.append('=');
        sb.append(((this.ieaeM6CellNbankAllnumD == null)?"<null>":this.ieaeM6CellNbankAllnumD));
        sb.append(',');
        sb.append("ieaeM6CellNbankOrgnumD");
        sb.append('=');
        sb.append(((this.ieaeM6CellNbankOrgnumD == null)?"<null>":this.ieaeM6CellNbankOrgnumD));
        sb.append(',');
        sb.append("ieaeM6CellAvgMonnum");
        sb.append('=');
        sb.append(((this.ieaeM6CellAvgMonnum == null)?"<null>":this.ieaeM6CellAvgMonnum));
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
        result = ((result* 31)+((this.ieaeM6CellNbankOrgnumD == null)? 0 :this.ieaeM6CellNbankOrgnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6CellAllnumD == null)? 0 :this.ieaeM6CellAllnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6CellBankOrgnumD == null)? 0 :this.ieaeM6CellBankOrgnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6IdBankOrgnumD == null)? 0 :this.ieaeM6IdBankOrgnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6IdBankAllnumD == null)? 0 :this.ieaeM6IdBankAllnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6IdNbankOrgnumD == null)? 0 :this.ieaeM6IdNbankOrgnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6IdAvgMonnum == null)? 0 :this.ieaeM6IdAvgMonnum.hashCode()));
        result = ((result* 31)+((this.ieaeM6IdOrgnumD == null)? 0 :this.ieaeM6IdOrgnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6CellOrgnumD == null)? 0 :this.ieaeM6CellOrgnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6CellBankAllnumD == null)? 0 :this.ieaeM6CellBankAllnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6CellNbankAllnumD == null)? 0 :this.ieaeM6CellNbankAllnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6IdAllnumD == null)? 0 :this.ieaeM6IdAllnumD.hashCode()));
        result = ((result* 31)+((this.ieaeM6CellAvgMonnum == null)? 0 :this.ieaeM6CellAvgMonnum.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.ieaeM6IdNbankAllnumD == null)? 0 :this.ieaeM6IdNbankAllnumD.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof InsurancEvaFz) == false) {
            return false;
        }
        InsurancEvaFz rhs = ((InsurancEvaFz) other);
        return ((((((((((((((((this.ieaeM6CellNbankOrgnumD == rhs.ieaeM6CellNbankOrgnumD)||((this.ieaeM6CellNbankOrgnumD!= null)&&this.ieaeM6CellNbankOrgnumD.equals(rhs.ieaeM6CellNbankOrgnumD)))&&((this.ieaeM6CellAllnumD == rhs.ieaeM6CellAllnumD)||((this.ieaeM6CellAllnumD!= null)&&this.ieaeM6CellAllnumD.equals(rhs.ieaeM6CellAllnumD))))&&((this.ieaeM6CellBankOrgnumD == rhs.ieaeM6CellBankOrgnumD)||((this.ieaeM6CellBankOrgnumD!= null)&&this.ieaeM6CellBankOrgnumD.equals(rhs.ieaeM6CellBankOrgnumD))))&&((this.ieaeM6IdBankOrgnumD == rhs.ieaeM6IdBankOrgnumD)||((this.ieaeM6IdBankOrgnumD!= null)&&this.ieaeM6IdBankOrgnumD.equals(rhs.ieaeM6IdBankOrgnumD))))&&((this.ieaeM6IdBankAllnumD == rhs.ieaeM6IdBankAllnumD)||((this.ieaeM6IdBankAllnumD!= null)&&this.ieaeM6IdBankAllnumD.equals(rhs.ieaeM6IdBankAllnumD))))&&((this.ieaeM6IdNbankOrgnumD == rhs.ieaeM6IdNbankOrgnumD)||((this.ieaeM6IdNbankOrgnumD!= null)&&this.ieaeM6IdNbankOrgnumD.equals(rhs.ieaeM6IdNbankOrgnumD))))&&((this.ieaeM6IdAvgMonnum == rhs.ieaeM6IdAvgMonnum)||((this.ieaeM6IdAvgMonnum!= null)&&this.ieaeM6IdAvgMonnum.equals(rhs.ieaeM6IdAvgMonnum))))&&((this.ieaeM6IdOrgnumD == rhs.ieaeM6IdOrgnumD)||((this.ieaeM6IdOrgnumD!= null)&&this.ieaeM6IdOrgnumD.equals(rhs.ieaeM6IdOrgnumD))))&&((this.ieaeM6CellOrgnumD == rhs.ieaeM6CellOrgnumD)||((this.ieaeM6CellOrgnumD!= null)&&this.ieaeM6CellOrgnumD.equals(rhs.ieaeM6CellOrgnumD))))&&((this.ieaeM6CellBankAllnumD == rhs.ieaeM6CellBankAllnumD)||((this.ieaeM6CellBankAllnumD!= null)&&this.ieaeM6CellBankAllnumD.equals(rhs.ieaeM6CellBankAllnumD))))&&((this.ieaeM6CellNbankAllnumD == rhs.ieaeM6CellNbankAllnumD)||((this.ieaeM6CellNbankAllnumD!= null)&&this.ieaeM6CellNbankAllnumD.equals(rhs.ieaeM6CellNbankAllnumD))))&&((this.ieaeM6IdAllnumD == rhs.ieaeM6IdAllnumD)||((this.ieaeM6IdAllnumD!= null)&&this.ieaeM6IdAllnumD.equals(rhs.ieaeM6IdAllnumD))))&&((this.ieaeM6CellAvgMonnum == rhs.ieaeM6CellAvgMonnum)||((this.ieaeM6CellAvgMonnum!= null)&&this.ieaeM6CellAvgMonnum.equals(rhs.ieaeM6CellAvgMonnum))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.ieaeM6IdNbankAllnumD == rhs.ieaeM6IdNbankAllnumD)||((this.ieaeM6IdNbankAllnumD!= null)&&this.ieaeM6IdNbankAllnumD.equals(rhs.ieaeM6IdNbankAllnumD))));
    }

}
