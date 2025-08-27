package com.fendan;

import cn.hutool.core.annotation.Alias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class PJFlatData {

    @JsonProperty("fpdm")
    private String fpdm;
    @JsonProperty("fphm")
    private String fphm;
    @JsonProperty("kprq")
    private String kprq;
    @JsonProperty("pjje")
    private String pjje;
    @JsonProperty("jym")
    private String jym;
    @JsonProperty("jshj")
    private String jshj;
    @JsonProperty("tyshxydm")
    private String tyshxydm;
    @JsonProperty("skr")
    private String skr;
    @JsonProperty("jkr")
    private String jkr;
    @JsonProperty("fhr")
    private String fhr;
    @JsonProperty("pjmc")
    private String pjmc;
    @JsonProperty("skdw")
    private String skdw;
    @JsonProperty("chflag")
    private String chflag;

    private String otherName;

    private String otherValue;

    private String first_xmmc;

    private String first_sl;

    private String first_je;

    private String first_dw;

    private String first_ggbz;

    private String first_bz;

    @Alias("清单明细备注")
    private String qingdanBz;

    private String second_xmmc;

    private String second_je;

    private String second_dj;

    private String second_dw;

    private String second_sl;

    private String second_bz;

}
