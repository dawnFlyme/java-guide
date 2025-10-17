package com.excel.easyexcel;

import lombok.Data;

import java.util.List;

/**
 * 保司分支信息
 *
 * @author ruming.wei
 * @version 1.0
 * @description
 * @since 2025/07/03
 */
@Data
public class BranchInfos {
    /**
     * 公司Id
     */
    private Integer companyId;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 父公司ID
     */
    private Integer parentId;
    /**
     * 公司级别
     */
    private Integer level;

    /**
     * 公司配送信息列表
     */
    private List<ShippingInfoDTO> shippingInfos;
    /**
     * 子公司信息列表
     */
    private List<BranchInfos> companyInfos;
}
