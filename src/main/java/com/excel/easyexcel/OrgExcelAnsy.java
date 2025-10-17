package com.excel.easyexcel;

import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.util.JacksonUtil;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrgExcelAnsy {


    public static void main(String[] args) {
        String inputFilePath = "/Users/xiaofei.zhang/Desktop/org.xlsx";  // 输入文件路径

        List<ExcelModel> modelList = EasyExcel.read(inputFilePath)
                .head(ExcelModel.class)
                .sheet()
                .doReadSync();

        System.out.println(modelList);


        //按照 分公司分组
        Map<String, List<ExcelModel>> branchMap = modelList.stream().collect(Collectors.groupingBy(ExcelModel::getBranchName));

        List<BranchInfos> branchInfosList = new ArrayList<>();
        branchMap.forEach((k,v)->{
             String branchName = k;
             List<ExcelModel> branchList = v;

             BranchInfos branchInfos = new BranchInfos();
            branchInfos.setLevel(1);
            branchInfos.setCompanyName(branchName);
            branchInfos.setCompanyInfos(new ArrayList<>());

            //没有中支机构 的
            List<ExcelModel> onlyBranch = branchList.stream().filter(x -> StrUtil.isBlank(x.getSaleName())).collect(Collectors.toList());
            List<ShippingInfoDTO> shippingInfos = new ArrayList<>();
            branchInfos.setShippingInfos(shippingInfos);
            for (ExcelModel branch : onlyBranch) {
                ShippingInfoDTO shippingInfoDTO = new ShippingInfoDTO();
                BeanUtils.copyProperties(branch, shippingInfoDTO);
                shippingInfos.add(shippingInfoDTO);
            }

            //按照 中支分组
            Map<String, List<ExcelModel>> saleMap = branchList.stream().filter(x -> StrUtil.isNotBlank(x.getSaleName())).collect(Collectors.groupingBy(ExcelModel::getSaleName));

            saleMap.forEach((k1,v1)->{
                String saleName = k1;
                List<ExcelModel> saleList = v1;

                BranchInfos branchInfos1 = new BranchInfos();
                branchInfos1.setLevel(2);
                branchInfos1.setCompanyName(saleName);

                //收货地址
                List<ShippingInfoDTO> shippingInfos2 = new ArrayList<>();
                branchInfos1.setShippingInfos(shippingInfos2);
                for (ExcelModel branch : saleList) {
                    ShippingInfoDTO shippingInfoDTO = new ShippingInfoDTO();
                    BeanUtils.copyProperties(branch, shippingInfoDTO);
                    shippingInfos2.add(shippingInfoDTO);
                }

                branchInfos.getCompanyInfos().add(branchInfos1);
            });

            branchInfosList.add(branchInfos);

        });

        System.out.println(JacksonUtil.toJsonStr(branchInfosList));
    }


    @Data
    public static class ExcelModel{
        @ExcelProperty("分公司")
        private String branchName;

        @ExcelProperty("中支")
        private String saleName;

        @ExcelProperty("收货人")
        private String contactName;

        @ExcelProperty("收货电话")
        private String contactPhone;

        @ExcelProperty("省份")
        private String province;

        @ExcelProperty("城市")
        private String city;

        @ExcelProperty("区域")
        private String area;

        @ExcelProperty("收货地址")
        private String address;

    }

}
