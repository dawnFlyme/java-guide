
package com.test;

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
 * TKE 1022 request param
 * 
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "idCard",
    "idCardMd5",
    "name",
    "phone",
    "phoneMd5",
    "birthday",
    "sex",
    "companyName",
    "socialIdentity",
    "insurePolicy",
    "effectiveTime",
    "channel",
    "channelName",
    "insureProvince",
    "securityYearsLimit",
    "payYearsLimit",
    "additionalResponsibilities",
    "timestamp",
    "digest"
})
@Generated("jsonschema2pojo")
public class Tke1022Param implements  java.io.Serializable {

    /**
     * 身份证号
     * 
     */
    @JsonProperty("idCard")
    @JsonPropertyDescription("\u8eab\u4efd\u8bc1\u53f7")
    private String idCard;
    /**
     * 身份证号md5
     * (Required)
     * 
     */
    @JsonProperty("idCardMd5")
    @JsonPropertyDescription("\u8eab\u4efd\u8bc1\u53f7md5")
    private String idCardMd5;
    /**
     * 名字
     * 
     */
    @JsonProperty("name")
    @JsonPropertyDescription("\u540d\u5b57")
    private String name;
    /**
     * 移动电话
     * 
     */
    @JsonProperty("phone")
    @JsonPropertyDescription("\u79fb\u52a8\u7535\u8bdd")
    private String phone;
    /**
     * 移动电话md5
     * 
     */
    @JsonProperty("phoneMd5")
    @JsonPropertyDescription("\u79fb\u52a8\u7535\u8bddmd5")
    private String phoneMd5;
    /**
     * 出生日期, 格式：yyyy/MM/dd
     * (Required)
     * 
     */
    @JsonProperty("birthday")
    @JsonPropertyDescription("\u51fa\u751f\u65e5\u671f, \u683c\u5f0f\uff1ayyyy/MM/dd")
    private String birthday;
    /**
     * sex: 0-female, 1-male
     * (Required)
     * 
     */
    @JsonProperty("sex")
    @JsonPropertyDescription("sex: 0-female, 1-male")
    private Integer sex;
    /**
     * company name of insurance 
     * 
     */
    @JsonProperty("companyName")
    @JsonPropertyDescription("company name of insurance ")
    private String companyName;
    /**
     * 社保身份
     * 
     */
    @JsonProperty("socialIdentity")
    @JsonPropertyDescription("\u793e\u4fdd\u8eab\u4efd")
    private Integer socialIdentity;
    /**
     * 购买渠道
     * 
     */
    @JsonProperty("insurePolicy")
    @JsonPropertyDescription("\u8d2d\u4e70\u6e20\u9053")
    private Double insurePolicy;
    /**
     * 保单生效日期: yyyy/MM/dd
     * 
     */
    @JsonProperty("effectiveTime")
    @JsonPropertyDescription("\u4fdd\u5355\u751f\u6548\u65e5\u671f: yyyy/MM/dd")
    private String effectiveTime;
    /**
     * 购买渠道
     * 
     */
    @JsonProperty("channel")
    @JsonPropertyDescription("\u8d2d\u4e70\u6e20\u9053")
    private Integer channel;
    /**
     * 渠道名称
     * 
     */
    @JsonProperty("channelName")
    @JsonPropertyDescription("\u6e20\u9053\u540d\u79f0")
    private String channelName;
    /**
     * 承保地区
     * 
     */
    @JsonProperty("insureProvince")
    @JsonPropertyDescription("\u627f\u4fdd\u5730\u533a")
    private Integer insureProvince;
    /**
     * 
     */
    @JsonProperty("securityYearsLimit")
    @JsonPropertyDescription("")
    private Integer securityYearsLimit;
    /**
     * 
     */
    @JsonProperty("payYearsLimit")
    @JsonPropertyDescription("")
    private Integer payYearsLimit;
    /**
     * 
     */
    @JsonProperty("additionalResponsibilities")
    @JsonPropertyDescription(" ")
    private String additionalResponsibilities;
    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("timestamp")
    @JsonPropertyDescription(" ")
    private String timestamp;
    /**
     * sign digest
     * (Required)
     * 
     */
    @JsonProperty("digest")
    @JsonPropertyDescription("sign digest")
    private String digest;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    /**
     * 身份证号
     * 
     */
    @JsonProperty("idCard")
    public String getIdCard() {
        return idCard;
    }

    /**
     * 身份证号
     * 
     */
    @JsonProperty("idCard")
    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public Tke1022Param withIdCard(String idCard) {
        this.idCard = idCard;
        return this;
    }

    /**
     * 身份证号md5
     * (Required)
     * 
     */
    @JsonProperty("idCardMd5")
    public String getIdCardMd5() {
        return idCardMd5;
    }

    /**
     * 身份证号md5
     * (Required)
     * 
     */
    @JsonProperty("idCardMd5")
    public void setIdCardMd5(String idCardMd5) {
        this.idCardMd5 = idCardMd5;
    }

    public Tke1022Param withIdCardMd5(String idCardMd5) {
        this.idCardMd5 = idCardMd5;
        return this;
    }

    /**
     * 名字
     * 
     */
    @JsonProperty("name")
    public String getName() {
        return name;
    }

    /**
     * 名字
     * 
     */
    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    public Tke1022Param withName(String name) {
        this.name = name;
        return this;
    }

    /**
     * 移动电话
     * 
     */
    @JsonProperty("phone")
    public String getPhone() {
        return phone;
    }

    /**
     * 移动电话
     * 
     */
    @JsonProperty("phone")
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Tke1022Param withPhone(String phone) {
        this.phone = phone;
        return this;
    }

    /**
     * 移动电话md5
     * 
     */
    @JsonProperty("phoneMd5")
    public String getPhoneMd5() {
        return phoneMd5;
    }

    /**
     * 移动电话md5
     * 
     */
    @JsonProperty("phoneMd5")
    public void setPhoneMd5(String phoneMd5) {
        this.phoneMd5 = phoneMd5;
    }

    public Tke1022Param withPhoneMd5(String phoneMd5) {
        this.phoneMd5 = phoneMd5;
        return this;
    }

    /**
     * 出生日期, 格式：yyyy/MM/dd
     * (Required)
     * 
     */
    @JsonProperty("birthday")
    public String getBirthday() {
        return birthday;
    }

    /**
     * 出生日期, 格式：yyyy/MM/dd
     * (Required)
     * 
     */
    @JsonProperty("birthday")
    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public Tke1022Param withBirthday(String birthday) {
        this.birthday = birthday;
        return this;
    }

    /**
     * sex: 0-female, 1-male
     * (Required)
     * 
     */
    @JsonProperty("sex")
    public Integer getSex() {
        return sex;
    }

    /**
     * sex: 0-female, 1-male
     * (Required)
     * 
     */
    @JsonProperty("sex")
    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public Tke1022Param withSex(Integer sex) {
        this.sex = sex;
        return this;
    }

    /**
     * company name of insurance 
     * 
     */
    @JsonProperty("companyName")
    public String getCompanyName() {
        return companyName;
    }

    /**
     * company name of insurance 
     * 
     */
    @JsonProperty("companyName")
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Tke1022Param withCompanyName(String companyName) {
        this.companyName = companyName;
        return this;
    }

    /**
     * 社保身份
     * 
     */
    @JsonProperty("socialIdentity")
    public Integer getSocialIdentity() {
        return socialIdentity;
    }

    /**
     * 社保身份
     * 
     */
    @JsonProperty("socialIdentity")
    public void setSocialIdentity(Integer socialIdentity) {
        this.socialIdentity = socialIdentity;
    }

    public Tke1022Param withSocialIdentity(Integer socialIdentity) {
        this.socialIdentity = socialIdentity;
        return this;
    }

    /**
     * 购买渠道
     * 
     */
    @JsonProperty("insurePolicy")
    public Double getInsurePolicy() {
        return insurePolicy;
    }

    /**
     * 购买渠道
     * 
     */
    @JsonProperty("insurePolicy")
    public void setInsurePolicy(Double insurePolicy) {
        this.insurePolicy = insurePolicy;
    }

    public Tke1022Param withInsurePolicy(Double insurePolicy) {
        this.insurePolicy = insurePolicy;
        return this;
    }

    /**
     * 保单生效日期: yyyy/MM/dd
     * 
     */
    @JsonProperty("effectiveTime")
    public String getEffectiveTime() {
        return effectiveTime;
    }

    /**
     * 保单生效日期: yyyy/MM/dd
     * 
     */
    @JsonProperty("effectiveTime")
    public void setEffectiveTime(String effectiveTime) {
        this.effectiveTime = effectiveTime;
    }

    public Tke1022Param withEffectiveTime(String effectiveTime) {
        this.effectiveTime = effectiveTime;
        return this;
    }

    /**
     * 购买渠道
     * 
     */
    @JsonProperty("channel")
    public Integer getChannel() {
        return channel;
    }

    /**
     * 购买渠道
     * 
     */
    @JsonProperty("channel")
    public void setChannel(Integer channel) {
        this.channel = channel;
    }

    public Tke1022Param withChannel(Integer channel) {
        this.channel = channel;
        return this;
    }

    /**
     * 渠道名称
     * 
     */
    @JsonProperty("channelName")
    public String getChannelName() {
        return channelName;
    }

    /**
     * 渠道名称
     * 
     */
    @JsonProperty("channelName")
    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public Tke1022Param withChannelName(String channelName) {
        this.channelName = channelName;
        return this;
    }

    /**
     * 承保地区
     * 
     */
    @JsonProperty("insureProvince")
    public Integer getInsureProvince() {
        return insureProvince;
    }

    /**
     * 承保地区
     * 
     */
    @JsonProperty("insureProvince")
    public void setInsureProvince(Integer insureProvince) {
        this.insureProvince = insureProvince;
    }

    public Tke1022Param withInsureProvince(Integer insureProvince) {
        this.insureProvince = insureProvince;
        return this;
    }

    /**
     * 
     */
    @JsonProperty("securityYearsLimit")
    public Integer getSecurityYearsLimit() {
        return securityYearsLimit;
    }

    /**
     * 
     */
    @JsonProperty("securityYearsLimit")
    public void setSecurityYearsLimit(Integer securityYearsLimit) {
        this.securityYearsLimit = securityYearsLimit;
    }

    public Tke1022Param withSecurityYearsLimit(Integer securityYearsLimit) {
        this.securityYearsLimit = securityYearsLimit;
        return this;
    }

    /**
     * 
     */
    @JsonProperty("payYearsLimit")
    public Integer getPayYearsLimit() {
        return payYearsLimit;
    }

    /**
     * 
     */
    @JsonProperty("payYearsLimit")
    public void setPayYearsLimit(Integer payYearsLimit) {
        this.payYearsLimit = payYearsLimit;
    }

    public Tke1022Param withPayYearsLimit(Integer payYearsLimit) {
        this.payYearsLimit = payYearsLimit;
        return this;
    }

    /**
     * 
     */
    @JsonProperty("additionalResponsibilities")
    public String getAdditionalResponsibilities() {
        return additionalResponsibilities;
    }

    /**
     * 
     */
    @JsonProperty("additionalResponsibilities")
    public void setAdditionalResponsibilities(String additionalResponsibilities) {
        this.additionalResponsibilities = additionalResponsibilities;
    }

    public Tke1022Param withAdditionalResponsibilities(String additionalResponsibilities) {
        this.additionalResponsibilities = additionalResponsibilities;
        return this;
    }

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("timestamp")
    public String getTimestamp() {
        return timestamp;
    }

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("timestamp")
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public Tke1022Param withTimestamp(String timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    /**
     * sign digest
     * (Required)
     * 
     */
    @JsonProperty("digest")
    public String getDigest() {
        return digest;
    }

    /**
     * sign digest
     * (Required)
     * 
     */
    @JsonProperty("digest")
    public void setDigest(String digest) {
        this.digest = digest;
    }

    public Tke1022Param withDigest(String digest) {
        this.digest = digest;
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

    public Tke1022Param withAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Tke1022Param.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("idCard");
        sb.append('=');
        sb.append(((this.idCard == null)?"<null>":this.idCard));
        sb.append(',');
        sb.append("idCardMd5");
        sb.append('=');
        sb.append(((this.idCardMd5 == null)?"<null>":this.idCardMd5));
        sb.append(',');
        sb.append("name");
        sb.append('=');
        sb.append(((this.name == null)?"<null>":this.name));
        sb.append(',');
        sb.append("phone");
        sb.append('=');
        sb.append(((this.phone == null)?"<null>":this.phone));
        sb.append(',');
        sb.append("phoneMd5");
        sb.append('=');
        sb.append(((this.phoneMd5 == null)?"<null>":this.phoneMd5));
        sb.append(',');
        sb.append("birthday");
        sb.append('=');
        sb.append(((this.birthday == null)?"<null>":this.birthday));
        sb.append(',');
        sb.append("sex");
        sb.append('=');
        sb.append(((this.sex == null)?"<null>":this.sex));
        sb.append(',');
        sb.append("companyName");
        sb.append('=');
        sb.append(((this.companyName == null)?"<null>":this.companyName));
        sb.append(',');
        sb.append("socialIdentity");
        sb.append('=');
        sb.append(((this.socialIdentity == null)?"<null>":this.socialIdentity));
        sb.append(',');
        sb.append("insurePolicy");
        sb.append('=');
        sb.append(((this.insurePolicy == null)?"<null>":this.insurePolicy));
        sb.append(',');
        sb.append("effectiveTime");
        sb.append('=');
        sb.append(((this.effectiveTime == null)?"<null>":this.effectiveTime));
        sb.append(',');
        sb.append("channel");
        sb.append('=');
        sb.append(((this.channel == null)?"<null>":this.channel));
        sb.append(',');
        sb.append("channelName");
        sb.append('=');
        sb.append(((this.channelName == null)?"<null>":this.channelName));
        sb.append(',');
        sb.append("insureProvince");
        sb.append('=');
        sb.append(((this.insureProvince == null)?"<null>":this.insureProvince));
        sb.append(',');
        sb.append("securityYearsLimit");
        sb.append('=');
        sb.append(((this.securityYearsLimit == null)?"<null>":this.securityYearsLimit));
        sb.append(',');
        sb.append("payYearsLimit");
        sb.append('=');
        sb.append(((this.payYearsLimit == null)?"<null>":this.payYearsLimit));
        sb.append(',');
        sb.append("additionalResponsibilities");
        sb.append('=');
        sb.append(((this.additionalResponsibilities == null)?"<null>":this.additionalResponsibilities));
        sb.append(',');
        sb.append("timestamp");
        sb.append('=');
        sb.append(((this.timestamp == null)?"<null>":this.timestamp));
        sb.append(',');
        sb.append("digest");
        sb.append('=');
        sb.append(((this.digest == null)?"<null>":this.digest));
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
        result = ((result* 31)+((this.birthday == null)? 0 :this.birthday.hashCode()));
        result = ((result* 31)+((this.insureProvince == null)? 0 :this.insureProvince.hashCode()));
        result = ((result* 31)+((this.phoneMd5 == null)? 0 :this.phoneMd5 .hashCode()));
        result = ((result* 31)+((this.idCard == null)? 0 :this.idCard.hashCode()));
        result = ((result* 31)+((this.effectiveTime == null)? 0 :this.effectiveTime.hashCode()));
        result = ((result* 31)+((this.additionalResponsibilities == null)? 0 :this.additionalResponsibilities.hashCode()));
        result = ((result* 31)+((this.sex == null)? 0 :this.sex.hashCode()));
        result = ((result* 31)+((this.companyName == null)? 0 :this.companyName.hashCode()));
        result = ((result* 31)+((this.channel == null)? 0 :this.channel.hashCode()));
        result = ((result* 31)+((this.socialIdentity == null)? 0 :this.socialIdentity.hashCode()));
        result = ((result* 31)+((this.idCardMd5 == null)? 0 :this.idCardMd5 .hashCode()));
        result = ((result* 31)+((this.securityYearsLimit == null)? 0 :this.securityYearsLimit.hashCode()));
        result = ((result* 31)+((this.payYearsLimit == null)? 0 :this.payYearsLimit.hashCode()));
        result = ((result* 31)+((this.phone == null)? 0 :this.phone.hashCode()));
        result = ((result* 31)+((this.name == null)? 0 :this.name.hashCode()));
        result = ((result* 31)+((this.insurePolicy == null)? 0 :this.insurePolicy.hashCode()));
        result = ((result* 31)+((this.digest == null)? 0 :this.digest.hashCode()));
        result = ((result* 31)+((this.channelName == null)? 0 :this.channelName.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.timestamp == null)? 0 :this.timestamp.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof Tke1022Param) == false) {
            return false;
        }
        Tke1022Param rhs = ((Tke1022Param) other);
        return (((((((((((((((((((((this.birthday == rhs.birthday)||((this.birthday!= null)&&this.birthday.equals(rhs.birthday)))&&((this.insureProvince == rhs.insureProvince)||((this.insureProvince!= null)&&this.insureProvince.equals(rhs.insureProvince))))&&((this.phoneMd5 == rhs.phoneMd5)||((this.phoneMd5 != null)&&this.phoneMd5 .equals(rhs.phoneMd5))))&&((this.idCard == rhs.idCard)||((this.idCard!= null)&&this.idCard.equals(rhs.idCard))))&&((this.effectiveTime == rhs.effectiveTime)||((this.effectiveTime!= null)&&this.effectiveTime.equals(rhs.effectiveTime))))&&((this.additionalResponsibilities == rhs.additionalResponsibilities)||((this.additionalResponsibilities!= null)&&this.additionalResponsibilities.equals(rhs.additionalResponsibilities))))&&((this.sex == rhs.sex)||((this.sex!= null)&&this.sex.equals(rhs.sex))))&&((this.companyName == rhs.companyName)||((this.companyName!= null)&&this.companyName.equals(rhs.companyName))))&&((this.channel == rhs.channel)||((this.channel!= null)&&this.channel.equals(rhs.channel))))&&((this.socialIdentity == rhs.socialIdentity)||((this.socialIdentity!= null)&&this.socialIdentity.equals(rhs.socialIdentity))))&&((this.idCardMd5 == rhs.idCardMd5)||((this.idCardMd5 != null)&&this.idCardMd5 .equals(rhs.idCardMd5))))&&((this.securityYearsLimit == rhs.securityYearsLimit)||((this.securityYearsLimit!= null)&&this.securityYearsLimit.equals(rhs.securityYearsLimit))))&&((this.payYearsLimit == rhs.payYearsLimit)||((this.payYearsLimit!= null)&&this.payYearsLimit.equals(rhs.payYearsLimit))))&&((this.phone == rhs.phone)||((this.phone!= null)&&this.phone.equals(rhs.phone))))&&((this.name == rhs.name)||((this.name!= null)&&this.name.equals(rhs.name))))&&((this.insurePolicy == rhs.insurePolicy)||((this.insurePolicy!= null)&&this.insurePolicy.equals(rhs.insurePolicy))))&&((this.digest == rhs.digest)||((this.digest!= null)&&this.digest.equals(rhs.digest))))&&((this.channelName == rhs.channelName)||((this.channelName!= null)&&this.channelName.equals(rhs.channelName))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.timestamp == rhs.timestamp)||((this.timestamp!= null)&&this.timestamp.equals(rhs.timestamp))));
    }
  }
