import request from '@/utils/request'

// 查询交票记录统计列表
export function listRecord(query) {
    return request({
        url: '/system/record/list',
        method: 'get',
        params: query
    })
}

// 查询交票记录统计详细
export function getRecord(id) {
    return request({
        url: '/system/record/' + id,
        method: 'get'
    })
}

// 新增交票记录统计
export function addRecord(data) {
    return request({
        url: '/system/record',
        method: 'post',
        data: data
    })
}

// 修改交票记录统计
export function updateRecord(data) {
    return request({
        url: '/system/record',
        method: 'put',
        data: data
    })
}

// 删除交票记录统计
export function delRecord(id) {
    return request({
        url: '/system/record/' + id,
        method: 'delete'
    })
}
