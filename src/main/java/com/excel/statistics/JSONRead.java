package com.excel.statistics;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.write.merge.LoopMergeStrategy;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.google.common.collect.Lists;
import com.util.JacksonUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JSONRead {
    public static void main(String[] args) {

        final String json = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\excel\\statistics\\Result_20.json", "utf-8");
        List<SModel> sModels = JacksonUtil.parseList(json, SModel.class);


        List<PolicyData> dataList = new ArrayList<>();

        Map<String, PolicyData> monthStatusMap = new HashMap<>();

        sModels = completeData(sModels);
        //按Month 倒叙排序排序
        sModels.sort(Comparator.comparing(SModel::getMonth).reversed());


        for (SModel rs : sModels) {

            String month = rs.getMonth();
            String status = rs.getPolicyStatus();
            String companyName = rs.getCompanyName();
            String policyType = rs.getPolicyType();
            int num = rs.getNum();

            String mapKey = month + "-" + status;

            // 查找或创建该月份和状态的 PolicyData 对象
            PolicyData policyData = monthStatusMap.getOrDefault(mapKey, new PolicyData(month, status));

            // 更新公司保单数据
            policyData.addCompanyData(companyName, policyType, num);

            // 更新合计
            if (policyType.equals("随保单")) {
                policyData.addTotalPolicy(num);
            } else {
                policyData.addTotalCard(num);
            }

            monthStatusMap.put(mapKey, policyData);
        }


        dataList.addAll(monthStatusMap.values());


        Set<String> dynamicColumns = new HashSet<>();
        for (PolicyData policy : dataList) {
            dynamicColumns.addAll(policy.getCompanyData().keySet());
        }

        final ArrayList<String> dynamicColumnList = new ArrayList<>(dynamicColumns);
        dynamicColumnList.sort(Comparator.comparing(String::toString));

        System.out.println(dynamicColumnList);

        dataList.sort(Comparator.comparing(PolicyData::getMonth).thenComparing(PolicyData::getStatus));

        LoopMergeStrategy loopMergeStrategy = new LoopMergeStrategy(2, 0);


        System.out.println(JacksonUtil.toJsonStr(dataList));
        // 3. 使用 EasyExcel 动态创建列并写入 Excel 文件
        String fileName = "保单数据.xlsx";
        List<PolicyData> finalDataList = dataList;
        EasyExcel.write(fileName).head(head(dynamicColumnList)).registerWriteHandler(loopMergeStrategy) // 自适应列宽
                .sheet("保单数据").doWrite(() -> fillDynamicData(finalDataList, dynamicColumnList));

        System.out.println("Excel 导出完成，文件名：" + fileName);
    }

    private static List<SModel> completeData(List<SModel> originalData) {
        Set<String> months = new HashSet<>();
        Set<String> companyNames = new HashSet<>();

        // 提取现有数据中的月份和公司名
        for (SModel policy : originalData) {
            months.add(policy.getMonth());
            companyNames.add(policy.getCompanyName());
        }

        //补全的数据列表
        List<SModel> completedData = new ArrayList<>();
        for (String month : months) {
            for (String status : Arrays.asList("新增", "失效")) {
                for (String company : companyNames) {
                    final List<SModel> collect = originalData.stream().filter(policy -> policy.getMonth().equals(month) && policy.getPolicyStatus().equals(status) && policy.getCompanyName().equals(company)).collect(Collectors.toList());
                    final SModel sModel1 = collect.stream().filter(policy -> policy.getPolicyType().equals("随保单")).findFirst().orElse(new SModel(company, "随保单", status, month, 0));
                    final SModel sModel2 = collect.stream().filter(policy -> policy.getPolicyType().equals("权益卡")).findFirst().orElse(new SModel(company, "权益卡", status, month, 0));
                    completedData.add(sModel1);
                    completedData.add(sModel2);
                }
            }
        }

         completedData.sort(Comparator.comparing(SModel::getCompanyName).thenComparing(SModel::getPolicyType).thenComparing(SModel::getPolicyStatus).thenComparing(SModel::getMonth).reversed());

        //2024-09 completedData 之前的数据合并到 2024-09
        String compareMonth = "2024-04";
        final DateTime compareDateTime = DateUtil.parse(compareMonth, "yyyy-MM");

        final List<SModel> collect = completedData.stream().filter(x -> DateUtil.parse(x.getMonth(), "yyyy-MM").isBeforeOrEquals(compareDateTime)).collect(Collectors.toList());


        //按状态月份公司名分组
        final Map<String, List<SModel>> groupedData =  collect.stream().collect(Collectors.groupingBy(x ->  x.getCompanyName()+"-"+ x.getPolicyStatus() +"-"+ x.getPolicyType()));

        final List<SModel> beforeDateList = new ArrayList<>();
        for (String gkey : groupedData.keySet()) {
            final String[] split = gkey.split("-");
            final SModel sModel = new SModel();
            sModel.setCompanyName(split[0]);
            sModel.setPolicyStatus(split[1]);
            sModel.setPolicyType(split[2]);
            sModel.setMonth(compareMonth+"之前");
            final int sum = groupedData.get(gkey).stream().mapToInt(SModel::getNum).sum();
            sModel.setNum(sum);
            beforeDateList.add(sModel);
        }

        final List<SModel> collect2 = completedData.stream().filter(x -> !DateUtil.parse(x.getMonth(), "yyyy-MM").isBeforeOrEquals(compareDateTime)).collect(Collectors.toList());


        collect2.addAll(beforeDateList);

        collect2.sort(Comparator.comparing(SModel::getCompanyName).thenComparing(SModel::getPolicyType).thenComparing(SModel::getPolicyStatus).thenComparing(SModel::getMonth).reversed());


        //底部合计
        //按状态月份公司名分组
        final Map<String, List<SModel>> sumLists =   collect2.stream().collect(Collectors.groupingBy(x ->  x.getCompanyName()+"-"+ x.getPolicyStatus() +"-"+ x.getPolicyType()));

        final List<SModel> sumList = new ArrayList<>();
        for (String gkey : sumLists.keySet()) {
            final String[] split = gkey.split("-");
            final SModel sModel = new SModel();
            sModel.setCompanyName(split[0]);
            sModel.setPolicyStatus(split[1]);
            sModel.setPolicyType(split[2]);
            sModel.setMonth("合计");
            final int sum = sumLists.get(gkey).stream().mapToInt(SModel::getNum).sum();
            sModel.setNum(sum);
            sumList.add(sModel);
        }


        collect2.addAll(sumList);


        return collect2;
    }

    private static List<List<Object>> fillDynamicData(List<PolicyData> dataList, List<String> dynamicColumns) {
        List<List<Object>> rows = new ArrayList<>();

        for (PolicyData policy : dataList) {
            List<Object> row = new ArrayList<>();
            // 固定列
            row.add(policy.getMonth());
            row.add(policy.getStatus());

            // 动态列：根据表头顺序填充对应的数据
            for (String col : dynamicColumns) {
                row.add(policy.getCompanyData().getOrDefault(col, 0));
            }

            // 合计列
            row.add(policy.getTotalCard());
            row.add(policy.getTotalPolicy());

            rows.add(row);
        }

        return rows;
    }

    private static List<List<String>> head(List<String> dynamicColumns) {
        List<List<String>> headList = new ArrayList<>();

        // 固定列：月份、状态
        headList.add(Lists.newArrayList("月份"));
        headList.add(Lists.newArrayList("状态"));

        // 动态添加公司和保单类型列
        for (String col : dynamicColumns) {
            final String[] split = col.split("-");
            final String companyName = split[0];
            final String type = split[1];
            List<String> head1 = new ArrayList<>();
            head1.add(companyName);
            head1.add(type);
            headList.add(head1);
        }


        List<String> head3 = new ArrayList<>();
        head3.add("合计");
        head3.add("权益卡");

        headList.add(head3);


        List<String> head4 = new ArrayList<>();
        head4.add("合计");
        head4.add("随保单");


        headList.add(head4);

        return headList;
    }

    public static class PolicyData {
        @ExcelProperty("月份")
        private String month;

        @ExcelProperty("状态")
        private String status;


        @ExcelProperty("合计-权益卡")
        private Integer totalCard = 0;

        @ExcelProperty("合计-随保单")
        private Integer totalPolicy = 0;


        // 公司保单数据，动态列
        private LinkedHashMap<String, Integer> companyData = new LinkedHashMap<>();

        public PolicyData(String month, String status) {
            this.month = month;
            this.status = status;
        }

        public String getMonth() {
            return month;
        }

        public String getStatus() {
            return status;
        }

        public LinkedHashMap<String, Integer> getCompanyData() {
            return companyData;
        }

        public void addCompanyData(String companyName, String policyType, int value) {
            companyData.put(companyName + "-" + policyType, value);
        }

        public Integer getTotalPolicy() {
            return totalPolicy;
        }

        public void addTotalPolicy(int value) {
            this.totalPolicy += value;
        }

        public Integer getTotalCard() {
            return totalCard;
        }

        public void addTotalCard(int value) {
            this.totalCard += value;
        }
    }
}
