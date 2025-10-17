package com.excel.easyexcel;

import lombok.Data;

/**
 * @author ruming.wei
 * @version 1.0
 * @description 快递信息
 * @since 2025/07/17
 */
@Data
public class ShippingInfoDTO {
    /**
     * 快递信息ID
     */
    private Long id;
    /**
     * 联系人姓名
     */
    private String contactName;
    /**
     * 联系人电话
     */
    private String contactPhone;
    /**
     * 省
     */
    private String province;
    /**
     * 市
     */
    private String city;
    /**
     * 区
     */
    private String area;
    /**
     * 地址
     */
    private String address;
}
