package com.aviator.model;


import java.io.Serializable;
import java.util.Date;


public class BatchBaseData implements Serializable {

    private String idMd5;
    private String nameMd5;
    private String phoneMd5;

    private Date queryTime;

    private String insureProvince;

    private Date birthday;

    private Integer sex;

    private Integer age;

    public String getIdMd5() {
        return idMd5;
    }

    public BatchBaseData setIdMd5(String idMd5) {
        this.idMd5 = idMd5;
        return this;
    }

    public String getNameMd5() {
        return nameMd5;
    }

    public BatchBaseData setNameMd5(String nameMd5) {
        this.nameMd5 = nameMd5;
        return this;
    }

    public String getPhoneMd5() {
        return phoneMd5;
    }

    public BatchBaseData setPhoneMd5(String phoneMd5) {
        this.phoneMd5 = phoneMd5;
        return this;
    }


    public String getInsureProvince() {
        return insureProvince;
    }

    public BatchBaseData setInsureProvince(String insureProvince) {
        this.insureProvince = insureProvince;
        return this;
    }

    public Date getQueryTime() {
        return queryTime;
    }

    public BatchBaseData setQueryTime(Date queryTime) {
        this.queryTime = queryTime;
        return this;
    }

    public Date getBirthday() {
        return birthday;
    }

    public BatchBaseData setBirthday(Date birthday) {
        this.birthday = birthday;
        return this;
    }

    public Integer getSex() {
        return sex;
    }

    public BatchBaseData setSex(Integer sex) {
        this.sex = sex;
        return this;
    }


    public Integer getAge() {
        return age;
    }

    public BatchBaseData setAge(Integer age) {
        this.age = age;
        return this;
    }
}
