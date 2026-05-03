package com.ruoyi.system.domain.query.req;

/**
 * 仓库添加参数
 */
public class WarehouseUpdateReq extends WarehouseAddReq {

    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long houseId) {
        this.id = houseId;
    }
}
