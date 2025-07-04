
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
 * 行为风险分
 * 
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "bfscoreintegrated",
    "bftl_id_eletail_lasttime",
    "bftl_id_eletail_lasttype",
    "bftl_id_eletail_num",
    "bftl_id_eletail_org",
    "bftl_id_m6_nbank_passnum",
    "bftl_id_m6_nbank_passorg",
    "bftl_id_m6_nbank_passlendamt",
    "bftl_cell_eletail_lasttime",
    "bftl_cell_eletail_lasttype",
    "bftl_cell_eletail_num",
    "bftl_cell_eletail_org",
    "bftl_cell_m6_nbank_passnum",
    "bftl_cell_m6_nbank_passorg",
    "bftl_cell_m6_nbank_passlendamt"
})
@Generated("jsonschema2pojo")
public class BehavioRiskFz {

    /**
     * 意外险整合评分
     * 
     */
    @JsonProperty("bfscoreintegrated")
    @JsonPropertyDescription("\u610f\u5916\u9669\u6574\u5408\u8bc4\u5206")
    private String bfscoreintegrated;
    /**
     * 按身份证号查询，最近一次线上小额现金贷借贷时间
     * 
     */
    @JsonProperty("bftl_id_eletail_lasttime")
    @JsonPropertyDescription("\u6309\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u6700\u8fd1\u4e00\u6b21\u7ebf\u4e0a\u5c0f\u989d\u73b0\u91d1\u8d37\u501f\u8d37\u65f6\u95f4")
    private String bftlIdEletailLasttime;
    /**
     * 按身份证号查询，最近一次线上小额现金贷的机构类型
     * 
     */
    @JsonProperty("bftl_id_eletail_lasttype")
    @JsonPropertyDescription("\u6309\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u6700\u8fd1\u4e00\u6b21\u7ebf\u4e0a\u5c0f\u989d\u73b0\u91d1\u8d37\u7684\u673a\u6784\u7c7b\u578b")
    private String bftlIdEletailLasttype;
    /**
     * 按身份证号查询，预测近1年，在线上小额现金贷的新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_id_eletail_num")
    @JsonPropertyDescription("\u6309\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd11\u5e74\uff0c\u5728\u7ebf\u4e0a\u5c0f\u989d\u73b0\u91d1\u8d37\u7684\u65b0\u589e\u6838\u51c6\u501f\u8d37\u6b21\u6570")
    private String bftlIdEletailNum;
    /**
     * 按身份证号查询，预测近1年，在线上小额现金贷的新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_id_eletail_org")
    @JsonPropertyDescription("\u6309\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd11\u5e74\uff0c\u5728\u7ebf\u4e0a\u5c0f\u989d\u73b0\u91d1\u8d37\u7684\u65b0\u589e\u6838\u51c6\u501f\u8d37\u673a\u6784\u6570")
    private String bftlIdEletailOrg;
    /**
     * 按身份证号查询，预测近6个月，在非银机构新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_id_m6_nbank_passnum")
    @JsonPropertyDescription("\u6309\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd16\u4e2a\u6708\uff0c\u5728\u975e\u94f6\u673a\u6784\u65b0\u589e\u6838\u51c6\u501f\u8d37\u6b21\u6570")
    private String bftlIdM6NbankPassnum;
    /**
     * 按身份证号查询，预测近6个月，在非银机构新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_id_m6_nbank_passorg")
    @JsonPropertyDescription("\u6309\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd16\u4e2a\u6708\uff0c\u5728\u975e\u94f6\u673a\u6784\u65b0\u589e\u6838\u51c6\u501f\u8d37\u673a\u6784\u6570")
    private String bftlIdM6NbankPassorg;
    /**
     * 按身份证号查询，预测近6个月，在非银机构新增核准借贷等级
     * 
     */
    @JsonProperty("bftl_id_m6_nbank_passlendamt")
    @JsonPropertyDescription("\u6309\u8eab\u4efd\u8bc1\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd16\u4e2a\u6708\uff0c\u5728\u975e\u94f6\u673a\u6784\u65b0\u589e\u6838\u51c6\u501f\u8d37\u7b49\u7ea7")
    private String bftlIdM6NbankPasslendamt;
    /**
     * 按手机号查询，最近一次线上小额现金贷借贷时间
     * 
     */
    @JsonProperty("bftl_cell_eletail_lasttime")
    @JsonPropertyDescription("\u6309\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u6700\u8fd1\u4e00\u6b21\u7ebf\u4e0a\u5c0f\u989d\u73b0\u91d1\u8d37\u501f\u8d37\u65f6\u95f4")
    private String bftlCellEletailLasttime;
    /**
     * 按手机号查询，最近一次线上小额现金贷的机构类型
     * 
     */
    @JsonProperty("bftl_cell_eletail_lasttype")
    @JsonPropertyDescription("\u6309\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u6700\u8fd1\u4e00\u6b21\u7ebf\u4e0a\u5c0f\u989d\u73b0\u91d1\u8d37\u7684\u673a\u6784\u7c7b\u578b")
    private String bftlCellEletailLasttype;
    /**
     * 按手机号查询，预测近1年，在线上小额现金贷的新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_cell_eletail_num")
    @JsonPropertyDescription("\u6309\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd11\u5e74\uff0c\u5728\u7ebf\u4e0a\u5c0f\u989d\u73b0\u91d1\u8d37\u7684\u65b0\u589e\u6838\u51c6\u501f\u8d37\u6b21\u6570")
    private String bftlCellEletailNum;
    /**
     * 按手机号查询，预测近1年，在线上小额现金贷的新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_cell_eletail_org")
    @JsonPropertyDescription("\u6309\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd11\u5e74\uff0c\u5728\u7ebf\u4e0a\u5c0f\u989d\u73b0\u91d1\u8d37\u7684\u65b0\u589e\u6838\u51c6\u501f\u8d37\u673a\u6784\u6570")
    private String bftlCellEletailOrg;
    /**
     * 按手机号查询，预测近6个月，在非银机构新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_cell_m6_nbank_passnum")
    @JsonPropertyDescription("\u6309\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd16\u4e2a\u6708\uff0c\u5728\u975e\u94f6\u673a\u6784\u65b0\u589e\u6838\u51c6\u501f\u8d37\u6b21\u6570")
    private String bftlCellM6NbankPassnum;
    /**
     * 按手机号查询，预测近6个月，在非银机构新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_cell_m6_nbank_passorg")
    @JsonPropertyDescription("\u6309\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd16\u4e2a\u6708\uff0c\u5728\u975e\u94f6\u673a\u6784\u65b0\u589e\u6838\u51c6\u501f\u8d37\u673a\u6784\u6570")
    private String bftlCellM6NbankPassorg;
    /**
     * 按手机号查询，预测近6个月，在非银机构新增核准借贷等级
     * 
     */
    @JsonProperty("bftl_cell_m6_nbank_passlendamt")
    @JsonPropertyDescription("\u6309\u624b\u673a\u53f7\u67e5\u8be2\uff0c\u9884\u6d4b\u8fd16\u4e2a\u6708\uff0c\u5728\u975e\u94f6\u673a\u6784\u65b0\u589e\u6838\u51c6\u501f\u8d37\u7b49\u7ea7")
    private String bftlCellM6NbankPasslendamt;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    /**
     * 意外险整合评分
     * 
     */
    @JsonProperty("bfscoreintegrated")
    public String getBfscoreintegrated() {
        return bfscoreintegrated;
    }

    /**
     * 意外险整合评分
     * 
     */
    @JsonProperty("bfscoreintegrated")
    public void setBfscoreintegrated(String bfscoreintegrated) {
        this.bfscoreintegrated = bfscoreintegrated;
    }

    public BehavioRiskFz withBfscoreintegrated(String bfscoreintegrated) {
        this.bfscoreintegrated = bfscoreintegrated;
        return this;
    }

    /**
     * 按身份证号查询，最近一次线上小额现金贷借贷时间
     * 
     */
    @JsonProperty("bftl_id_eletail_lasttime")
    public String getBftlIdEletailLasttime() {
        return bftlIdEletailLasttime;
    }

    /**
     * 按身份证号查询，最近一次线上小额现金贷借贷时间
     * 
     */
    @JsonProperty("bftl_id_eletail_lasttime")
    public void setBftlIdEletailLasttime(String bftlIdEletailLasttime) {
        this.bftlIdEletailLasttime = bftlIdEletailLasttime;
    }

    public BehavioRiskFz withBftlIdEletailLasttime(String bftlIdEletailLasttime) {
        this.bftlIdEletailLasttime = bftlIdEletailLasttime;
        return this;
    }

    /**
     * 按身份证号查询，最近一次线上小额现金贷的机构类型
     * 
     */
    @JsonProperty("bftl_id_eletail_lasttype")
    public String getBftlIdEletailLasttype() {
        return bftlIdEletailLasttype;
    }

    /**
     * 按身份证号查询，最近一次线上小额现金贷的机构类型
     * 
     */
    @JsonProperty("bftl_id_eletail_lasttype")
    public void setBftlIdEletailLasttype(String bftlIdEletailLasttype) {
        this.bftlIdEletailLasttype = bftlIdEletailLasttype;
    }

    public BehavioRiskFz withBftlIdEletailLasttype(String bftlIdEletailLasttype) {
        this.bftlIdEletailLasttype = bftlIdEletailLasttype;
        return this;
    }

    /**
     * 按身份证号查询，预测近1年，在线上小额现金贷的新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_id_eletail_num")
    public String getBftlIdEletailNum() {
        return bftlIdEletailNum;
    }

    /**
     * 按身份证号查询，预测近1年，在线上小额现金贷的新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_id_eletail_num")
    public void setBftlIdEletailNum(String bftlIdEletailNum) {
        this.bftlIdEletailNum = bftlIdEletailNum;
    }

    public BehavioRiskFz withBftlIdEletailNum(String bftlIdEletailNum) {
        this.bftlIdEletailNum = bftlIdEletailNum;
        return this;
    }

    /**
     * 按身份证号查询，预测近1年，在线上小额现金贷的新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_id_eletail_org")
    public String getBftlIdEletailOrg() {
        return bftlIdEletailOrg;
    }

    /**
     * 按身份证号查询，预测近1年，在线上小额现金贷的新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_id_eletail_org")
    public void setBftlIdEletailOrg(String bftlIdEletailOrg) {
        this.bftlIdEletailOrg = bftlIdEletailOrg;
    }

    public BehavioRiskFz withBftlIdEletailOrg(String bftlIdEletailOrg) {
        this.bftlIdEletailOrg = bftlIdEletailOrg;
        return this;
    }

    /**
     * 按身份证号查询，预测近6个月，在非银机构新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_id_m6_nbank_passnum")
    public String getBftlIdM6NbankPassnum() {
        return bftlIdM6NbankPassnum;
    }

    /**
     * 按身份证号查询，预测近6个月，在非银机构新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_id_m6_nbank_passnum")
    public void setBftlIdM6NbankPassnum(String bftlIdM6NbankPassnum) {
        this.bftlIdM6NbankPassnum = bftlIdM6NbankPassnum;
    }

    public BehavioRiskFz withBftlIdM6NbankPassnum(String bftlIdM6NbankPassnum) {
        this.bftlIdM6NbankPassnum = bftlIdM6NbankPassnum;
        return this;
    }

    /**
     * 按身份证号查询，预测近6个月，在非银机构新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_id_m6_nbank_passorg")
    public String getBftlIdM6NbankPassorg() {
        return bftlIdM6NbankPassorg;
    }

    /**
     * 按身份证号查询，预测近6个月，在非银机构新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_id_m6_nbank_passorg")
    public void setBftlIdM6NbankPassorg(String bftlIdM6NbankPassorg) {
        this.bftlIdM6NbankPassorg = bftlIdM6NbankPassorg;
    }

    public BehavioRiskFz withBftlIdM6NbankPassorg(String bftlIdM6NbankPassorg) {
        this.bftlIdM6NbankPassorg = bftlIdM6NbankPassorg;
        return this;
    }

    /**
     * 按身份证号查询，预测近6个月，在非银机构新增核准借贷等级
     * 
     */
    @JsonProperty("bftl_id_m6_nbank_passlendamt")
    public String getBftlIdM6NbankPasslendamt() {
        return bftlIdM6NbankPasslendamt;
    }

    /**
     * 按身份证号查询，预测近6个月，在非银机构新增核准借贷等级
     * 
     */
    @JsonProperty("bftl_id_m6_nbank_passlendamt")
    public void setBftlIdM6NbankPasslendamt(String bftlIdM6NbankPasslendamt) {
        this.bftlIdM6NbankPasslendamt = bftlIdM6NbankPasslendamt;
    }

    public BehavioRiskFz withBftlIdM6NbankPasslendamt(String bftlIdM6NbankPasslendamt) {
        this.bftlIdM6NbankPasslendamt = bftlIdM6NbankPasslendamt;
        return this;
    }

    /**
     * 按手机号查询，最近一次线上小额现金贷借贷时间
     * 
     */
    @JsonProperty("bftl_cell_eletail_lasttime")
    public String getBftlCellEletailLasttime() {
        return bftlCellEletailLasttime;
    }

    /**
     * 按手机号查询，最近一次线上小额现金贷借贷时间
     * 
     */
    @JsonProperty("bftl_cell_eletail_lasttime")
    public void setBftlCellEletailLasttime(String bftlCellEletailLasttime) {
        this.bftlCellEletailLasttime = bftlCellEletailLasttime;
    }

    public BehavioRiskFz withBftlCellEletailLasttime(String bftlCellEletailLasttime) {
        this.bftlCellEletailLasttime = bftlCellEletailLasttime;
        return this;
    }

    /**
     * 按手机号查询，最近一次线上小额现金贷的机构类型
     * 
     */
    @JsonProperty("bftl_cell_eletail_lasttype")
    public String getBftlCellEletailLasttype() {
        return bftlCellEletailLasttype;
    }

    /**
     * 按手机号查询，最近一次线上小额现金贷的机构类型
     * 
     */
    @JsonProperty("bftl_cell_eletail_lasttype")
    public void setBftlCellEletailLasttype(String bftlCellEletailLasttype) {
        this.bftlCellEletailLasttype = bftlCellEletailLasttype;
    }

    public BehavioRiskFz withBftlCellEletailLasttype(String bftlCellEletailLasttype) {
        this.bftlCellEletailLasttype = bftlCellEletailLasttype;
        return this;
    }

    /**
     * 按手机号查询，预测近1年，在线上小额现金贷的新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_cell_eletail_num")
    public String getBftlCellEletailNum() {
        return bftlCellEletailNum;
    }

    /**
     * 按手机号查询，预测近1年，在线上小额现金贷的新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_cell_eletail_num")
    public void setBftlCellEletailNum(String bftlCellEletailNum) {
        this.bftlCellEletailNum = bftlCellEletailNum;
    }

    public BehavioRiskFz withBftlCellEletailNum(String bftlCellEletailNum) {
        this.bftlCellEletailNum = bftlCellEletailNum;
        return this;
    }

    /**
     * 按手机号查询，预测近1年，在线上小额现金贷的新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_cell_eletail_org")
    public String getBftlCellEletailOrg() {
        return bftlCellEletailOrg;
    }

    /**
     * 按手机号查询，预测近1年，在线上小额现金贷的新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_cell_eletail_org")
    public void setBftlCellEletailOrg(String bftlCellEletailOrg) {
        this.bftlCellEletailOrg = bftlCellEletailOrg;
    }

    public BehavioRiskFz withBftlCellEletailOrg(String bftlCellEletailOrg) {
        this.bftlCellEletailOrg = bftlCellEletailOrg;
        return this;
    }

    /**
     * 按手机号查询，预测近6个月，在非银机构新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_cell_m6_nbank_passnum")
    public String getBftlCellM6NbankPassnum() {
        return bftlCellM6NbankPassnum;
    }

    /**
     * 按手机号查询，预测近6个月，在非银机构新增核准借贷次数
     * 
     */
    @JsonProperty("bftl_cell_m6_nbank_passnum")
    public void setBftlCellM6NbankPassnum(String bftlCellM6NbankPassnum) {
        this.bftlCellM6NbankPassnum = bftlCellM6NbankPassnum;
    }

    public BehavioRiskFz withBftlCellM6NbankPassnum(String bftlCellM6NbankPassnum) {
        this.bftlCellM6NbankPassnum = bftlCellM6NbankPassnum;
        return this;
    }

    /**
     * 按手机号查询，预测近6个月，在非银机构新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_cell_m6_nbank_passorg")
    public String getBftlCellM6NbankPassorg() {
        return bftlCellM6NbankPassorg;
    }

    /**
     * 按手机号查询，预测近6个月，在非银机构新增核准借贷机构数
     * 
     */
    @JsonProperty("bftl_cell_m6_nbank_passorg")
    public void setBftlCellM6NbankPassorg(String bftlCellM6NbankPassorg) {
        this.bftlCellM6NbankPassorg = bftlCellM6NbankPassorg;
    }

    public BehavioRiskFz withBftlCellM6NbankPassorg(String bftlCellM6NbankPassorg) {
        this.bftlCellM6NbankPassorg = bftlCellM6NbankPassorg;
        return this;
    }

    /**
     * 按手机号查询，预测近6个月，在非银机构新增核准借贷等级
     * 
     */
    @JsonProperty("bftl_cell_m6_nbank_passlendamt")
    public String getBftlCellM6NbankPasslendamt() {
        return bftlCellM6NbankPasslendamt;
    }

    /**
     * 按手机号查询，预测近6个月，在非银机构新增核准借贷等级
     * 
     */
    @JsonProperty("bftl_cell_m6_nbank_passlendamt")
    public void setBftlCellM6NbankPasslendamt(String bftlCellM6NbankPasslendamt) {
        this.bftlCellM6NbankPasslendamt = bftlCellM6NbankPasslendamt;
    }

    public BehavioRiskFz withBftlCellM6NbankPasslendamt(String bftlCellM6NbankPasslendamt) {
        this.bftlCellM6NbankPasslendamt = bftlCellM6NbankPasslendamt;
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

    public BehavioRiskFz withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(BehavioRiskFz.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("bfscoreintegrated");
        sb.append('=');
        sb.append(((this.bfscoreintegrated == null)?"<null>":this.bfscoreintegrated));
        sb.append(',');
        sb.append("bftlIdEletailLasttime");
        sb.append('=');
        sb.append(((this.bftlIdEletailLasttime == null)?"<null>":this.bftlIdEletailLasttime));
        sb.append(',');
        sb.append("bftlIdEletailLasttype");
        sb.append('=');
        sb.append(((this.bftlIdEletailLasttype == null)?"<null>":this.bftlIdEletailLasttype));
        sb.append(',');
        sb.append("bftlIdEletailNum");
        sb.append('=');
        sb.append(((this.bftlIdEletailNum == null)?"<null>":this.bftlIdEletailNum));
        sb.append(',');
        sb.append("bftlIdEletailOrg");
        sb.append('=');
        sb.append(((this.bftlIdEletailOrg == null)?"<null>":this.bftlIdEletailOrg));
        sb.append(',');
        sb.append("bftlIdM6NbankPassnum");
        sb.append('=');
        sb.append(((this.bftlIdM6NbankPassnum == null)?"<null>":this.bftlIdM6NbankPassnum));
        sb.append(',');
        sb.append("bftlIdM6NbankPassorg");
        sb.append('=');
        sb.append(((this.bftlIdM6NbankPassorg == null)?"<null>":this.bftlIdM6NbankPassorg));
        sb.append(',');
        sb.append("bftlIdM6NbankPasslendamt");
        sb.append('=');
        sb.append(((this.bftlIdM6NbankPasslendamt == null)?"<null>":this.bftlIdM6NbankPasslendamt));
        sb.append(',');
        sb.append("bftlCellEletailLasttime");
        sb.append('=');
        sb.append(((this.bftlCellEletailLasttime == null)?"<null>":this.bftlCellEletailLasttime));
        sb.append(',');
        sb.append("bftlCellEletailLasttype");
        sb.append('=');
        sb.append(((this.bftlCellEletailLasttype == null)?"<null>":this.bftlCellEletailLasttype));
        sb.append(',');
        sb.append("bftlCellEletailNum");
        sb.append('=');
        sb.append(((this.bftlCellEletailNum == null)?"<null>":this.bftlCellEletailNum));
        sb.append(',');
        sb.append("bftlCellEletailOrg");
        sb.append('=');
        sb.append(((this.bftlCellEletailOrg == null)?"<null>":this.bftlCellEletailOrg));
        sb.append(',');
        sb.append("bftlCellM6NbankPassnum");
        sb.append('=');
        sb.append(((this.bftlCellM6NbankPassnum == null)?"<null>":this.bftlCellM6NbankPassnum));
        sb.append(',');
        sb.append("bftlCellM6NbankPassorg");
        sb.append('=');
        sb.append(((this.bftlCellM6NbankPassorg == null)?"<null>":this.bftlCellM6NbankPassorg));
        sb.append(',');
        sb.append("bftlCellM6NbankPasslendamt");
        sb.append('=');
        sb.append(((this.bftlCellM6NbankPasslendamt == null)?"<null>":this.bftlCellM6NbankPasslendamt));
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
        result = ((result* 31)+((this.bftlIdM6NbankPassnum == null)? 0 :this.bftlIdM6NbankPassnum.hashCode()));
        result = ((result* 31)+((this.bftlIdM6NbankPassorg == null)? 0 :this.bftlIdM6NbankPassorg.hashCode()));
        result = ((result* 31)+((this.bftlIdM6NbankPasslendamt == null)? 0 :this.bftlIdM6NbankPasslendamt.hashCode()));
        result = ((result* 31)+((this.bftlCellEletailLasttype == null)? 0 :this.bftlCellEletailLasttype.hashCode()));
        result = ((result* 31)+((this.bftlIdEletailLasttype == null)? 0 :this.bftlIdEletailLasttype.hashCode()));
        result = ((result* 31)+((this.bftlIdEletailLasttime == null)? 0 :this.bftlIdEletailLasttime.hashCode()));
        result = ((result* 31)+((this.bftlCellM6NbankPasslendamt == null)? 0 :this.bftlCellM6NbankPasslendamt.hashCode()));
        result = ((result* 31)+((this.bftlIdEletailNum == null)? 0 :this.bftlIdEletailNum.hashCode()));
        result = ((result* 31)+((this.bftlIdEletailOrg == null)? 0 :this.bftlIdEletailOrg.hashCode()));
        result = ((result* 31)+((this.bftlCellEletailNum == null)? 0 :this.bftlCellEletailNum.hashCode()));
        result = ((result* 31)+((this.bftlCellEletailLasttime == null)? 0 :this.bftlCellEletailLasttime.hashCode()));
        result = ((result* 31)+((this.bftlCellM6NbankPassorg == null)? 0 :this.bftlCellM6NbankPassorg.hashCode()));
        result = ((result* 31)+((this.bftlCellEletailOrg == null)? 0 :this.bftlCellEletailOrg.hashCode()));
        result = ((result* 31)+((this.bftlCellM6NbankPassnum == null)? 0 :this.bftlCellM6NbankPassnum.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.bfscoreintegrated == null)? 0 :this.bfscoreintegrated.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof BehavioRiskFz) == false) {
            return false;
        }
        BehavioRiskFz rhs = ((BehavioRiskFz) other);
        return (((((((((((((((((this.bftlIdM6NbankPassnum == rhs.bftlIdM6NbankPassnum)||((this.bftlIdM6NbankPassnum!= null)&&this.bftlIdM6NbankPassnum.equals(rhs.bftlIdM6NbankPassnum)))&&((this.bftlIdM6NbankPassorg == rhs.bftlIdM6NbankPassorg)||((this.bftlIdM6NbankPassorg!= null)&&this.bftlIdM6NbankPassorg.equals(rhs.bftlIdM6NbankPassorg))))&&((this.bftlIdM6NbankPasslendamt == rhs.bftlIdM6NbankPasslendamt)||((this.bftlIdM6NbankPasslendamt!= null)&&this.bftlIdM6NbankPasslendamt.equals(rhs.bftlIdM6NbankPasslendamt))))&&((this.bftlCellEletailLasttype == rhs.bftlCellEletailLasttype)||((this.bftlCellEletailLasttype!= null)&&this.bftlCellEletailLasttype.equals(rhs.bftlCellEletailLasttype))))&&((this.bftlIdEletailLasttype == rhs.bftlIdEletailLasttype)||((this.bftlIdEletailLasttype!= null)&&this.bftlIdEletailLasttype.equals(rhs.bftlIdEletailLasttype))))&&((this.bftlIdEletailLasttime == rhs.bftlIdEletailLasttime)||((this.bftlIdEletailLasttime!= null)&&this.bftlIdEletailLasttime.equals(rhs.bftlIdEletailLasttime))))&&((this.bftlCellM6NbankPasslendamt == rhs.bftlCellM6NbankPasslendamt)||((this.bftlCellM6NbankPasslendamt!= null)&&this.bftlCellM6NbankPasslendamt.equals(rhs.bftlCellM6NbankPasslendamt))))&&((this.bftlIdEletailNum == rhs.bftlIdEletailNum)||((this.bftlIdEletailNum!= null)&&this.bftlIdEletailNum.equals(rhs.bftlIdEletailNum))))&&((this.bftlIdEletailOrg == rhs.bftlIdEletailOrg)||((this.bftlIdEletailOrg!= null)&&this.bftlIdEletailOrg.equals(rhs.bftlIdEletailOrg))))&&((this.bftlCellEletailNum == rhs.bftlCellEletailNum)||((this.bftlCellEletailNum!= null)&&this.bftlCellEletailNum.equals(rhs.bftlCellEletailNum))))&&((this.bftlCellEletailLasttime == rhs.bftlCellEletailLasttime)||((this.bftlCellEletailLasttime!= null)&&this.bftlCellEletailLasttime.equals(rhs.bftlCellEletailLasttime))))&&((this.bftlCellM6NbankPassorg == rhs.bftlCellM6NbankPassorg)||((this.bftlCellM6NbankPassorg!= null)&&this.bftlCellM6NbankPassorg.equals(rhs.bftlCellM6NbankPassorg))))&&((this.bftlCellEletailOrg == rhs.bftlCellEletailOrg)||((this.bftlCellEletailOrg!= null)&&this.bftlCellEletailOrg.equals(rhs.bftlCellEletailOrg))))&&((this.bftlCellM6NbankPassnum == rhs.bftlCellM6NbankPassnum)||((this.bftlCellM6NbankPassnum!= null)&&this.bftlCellM6NbankPassnum.equals(rhs.bftlCellM6NbankPassnum))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.bfscoreintegrated == rhs.bfscoreintegrated)||((this.bfscoreintegrated!= null)&&this.bfscoreintegrated.equals(rhs.bfscoreintegrated))));
    }

}
