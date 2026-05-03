import request from '@/utils/request'

// 查询收据单列表
export function listWarehouseLog(data) {
    return request({
        url: '/system/warehouse/log/list',
        method: 'post',
        data: data
    })
}