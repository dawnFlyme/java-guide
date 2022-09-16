package com.productname.test;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class People {


    private String idCard;
    private String name ;
    private String phone;

    private String insuredIdCard;
    private String insuredName ;
    private String insuredPhone;

    private String idMd5 = "ced39980328cfc1b2bfb59af2573ad80";
    private String nameMd5 = "e7154deb0e73396847fd2806e2e22b90";
    private String phoneMd5 = "3321e36178307fedc6caf77186efbf06";
    private String timestamp = "20250101";
    private String insureProvince = "51";
    private String insureCity;
    private String sex = "1";
    private String birthday = "2000/01/01";
    private String queryTime;

}
