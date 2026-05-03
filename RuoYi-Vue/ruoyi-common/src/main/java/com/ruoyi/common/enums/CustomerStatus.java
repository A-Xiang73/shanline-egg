package com.ruoyi.common.enums;

public enum CustomerStatus {
    /**
     * 在售
     */
    ON_SALE(1, "在售"),

    /**
     * 未上
     */
    NO_ONLINE(2, "未上"),
    /**
     * 未卖
     */
    NO_SELL(3, "未卖"),
    ;

    private final int code;
    private final String desc;

    CustomerStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static CustomerStatus getByCode(int code) {
        for (CustomerStatus status : values()) {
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
        for (CustomerStatus status : values()) {
            if (status.getCode() == code) {
                return status.getDesc();
            }
        }
        return null;
    }

    public static boolean isValid(int code) {
        return getByCode(code) != null;
    }

}
