package com.productname.test;

import java.util.Arrays;

public enum BoHaiDsEnum {
    D("default", DsOrderEnum.ZERO, 1),

    M0("medical", DsOrderEnum.ZERO, 0),
    M1("medical", DsOrderEnum.ZERO, 1),

    F0("finance", DsOrderEnum.ONE, 0),
    F1("finance", DsOrderEnum.ONE, 1),

    B0("behavior", DsOrderEnum.TWO, 0),
    B1("behavior", DsOrderEnum.TWO, 1);


    private String type;
    private DsOrderEnum orderEnum;
    private int ratio;

    BoHaiDsEnum(String type, DsOrderEnum orderEnum, int ratio) {
        this.type = type;
        this.orderEnum = orderEnum;
        this.ratio = ratio;
    }




    public static BoHaiDsEnum buildBoHaiDsEnum(BoHaiDsEnum.DsOrderEnum orderEnum, String productCode) {
        try {
            String substring = productCode.substring(productCode.length() - 3);
            char[] chars = substring.toCharArray();
            int ra = Integer.parseInt(String.valueOf(chars[orderEnum.getOrder()]));
            return Arrays.stream(BoHaiDsEnum.values()).filter(bh -> bh.getOrderEnum().getOrder() == orderEnum.getOrder() && bh.getRatio() == ra).findFirst().orElse(BoHaiDsEnum.D);
        }catch (Exception ignored){

        }
        return BoHaiDsEnum.D;
    }

    public enum DsOrderEnum {
        ZERO(0),
        ONE(1),
        TWO(2);
        private int order;

        DsOrderEnum(int order) {
            this.order = order;
        }

        public int getOrder() {
            return order;
        }

        public void setOrder(int order) {
            this.order = order;
        }

        @Override
        public String toString() {
            return "DsOrderEnum{" +
                    "order=" + order +
                    '}';
        }
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public DsOrderEnum getOrderEnum() {
        return orderEnum;
    }

    public void setOrderEnum(DsOrderEnum orderEnum) {
        this.orderEnum = orderEnum;
    }

    public int getRatio() {
        return ratio;
    }

    public void setRatio(int ratio) {
        this.ratio = ratio;
    }


    @Override
    public String toString() {
        return "BoHaiDsEnum{" +
                "type='" + type + '\'' +
                ", orderEnum=" + orderEnum +
                ", ratio=" + ratio +
                '}';
    }
}
