package com.ruoyi.system.domain.query.req;

import java.util.List;

public class BillSettledReq {

    private Long recordId;

    private List<Long> ids;

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public List<Long> getIds() {
        return ids;
    }

    public void setIds(List<Long> ids) {
        this.ids = ids;
    }
}

