package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.system.domain.SlReceiptBill;


public class SlReceiptBillVo extends SlReceiptBill {

    //票据id
    private String receiptId;

    //开票人名称
    @Excel(name = "开票人",sort = 4)
    private String invoiceUserName;
    //客户名称
    @Excel(name = "客户名称",sort = 3)
    private String customerName;
    //销账状态
    @Excel(name = "销账状态",sort = 8)
    private String statusName;

    @Excel(name = "票据类型",sort = 7)
    private String receiptTypeName;

    @Excel(name = "地区",sort = 2)
    private String regionName;

    public String getInvoiceUserName() {
        return invoiceUserName;
    }

    public void setInvoiceUserName(String invoiceUserName) {
        this.invoiceUserName = invoiceUserName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public String getReceiptTypeName() {
        return receiptTypeName;
    }

    public void setReceiptTypeName(String receiptTypeName) {
        this.receiptTypeName = receiptTypeName;
    }

    public String getRegionName() {
        return regionName;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(String receiptId) {
        this.receiptId = receiptId;
    }
}
