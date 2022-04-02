package com.test;

public class People {


    private String idCard;
    private String name ;
    private String phone;

    private String idMd5 = "ced39980328cfc1b2bfb59af2573ad80";
    private String nameMd5 = "e7154deb0e73396847fd2806e2e22b90";
    private String phoneMd5 = "3321e36178307fedc6caf77186efbf06";
    private String timestamp = "20250101";
    private String insureProvince = "51";
    private String sex = "1";
    private String birthday = "2000/01/01";
    private String queryTime;


    public String getQueryTime() {
        return queryTime;
    }

    public People setQueryTime(String queryTime) {
        this.queryTime = queryTime;
        return this;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public People setTimestamp(String timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public String getInsureProvince() {
        return insureProvince;
    }

    public People setInsureProvince(String insureProvince) {
        this.insureProvince = insureProvince;
        return this;
    }

    public String getSex() {
        return sex;
    }

    public People setSex(String sex) {
        this.sex = sex;
        return this;
    }

    public String getBirthday() {
        return birthday;
    }

    public People setBirthday(String birthday) {
        this.birthday = birthday;
        return this;
    }

    public String getIdMd5() {
        return idMd5;
    }

    public People setIdMd5(String idMd5) {
        this.idMd5 = idMd5;
        return this;
    }

    public String getNameMd5() {
        return nameMd5;
    }

    public People setNameMd5(String nameMd5) {
        this.nameMd5 = nameMd5;
        return this;
    }

    public String getPhoneMd5() {
        return phoneMd5;
    }

    public People setPhoneMd5(String phoneMd5) {
        this.phoneMd5 = phoneMd5;
        return this;
    }

    public String getIdCard() {
        return idCard;
    }

    public People setIdCard(String idCard) {
        this.idCard = idCard;
        return this;
    }

    public String getName() {
        return name;
    }

    public People setName(String name) {
        this.name = name;
        return this;
    }

    public String getPhone() {
        return phone;
    }

    public People setPhone(String phone) {
        this.phone = phone;
        return this;
    }
}
