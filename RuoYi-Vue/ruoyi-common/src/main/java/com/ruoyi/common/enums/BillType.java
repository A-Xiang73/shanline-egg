package com.ruoyi.common.enums;

public enum BillType {
    /**
     * 0收单
     */
    RECEIPT(0, "收单"),

    /**
     * 1退单
     */
    REFUND(1, "退单");

    private final int code;
    private final String desc;

    BillType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static BillType getByCode(int code) {
        for (BillType status : values()) {
            if (status.getCode() == code) {
                return status;
            }
        }
        return null;
    }

    public static String getDescByCode(Integer code) {
        if (code == null){
            return "";
        }
        for (BillType status : values()) {
            if (status.getCode() == code) {
                return status.getDesc();
            }
        }
        return null;
    }

    public static boolean isValid(int code) {
        return getByCode(code) != null;
    }

    @Override
    public String toString() {
        return String.format("BillType{code=%d, desc='%s'}", code, desc);
    }
}
