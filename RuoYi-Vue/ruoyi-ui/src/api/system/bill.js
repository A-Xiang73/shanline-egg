import request from '@/utils/request'

// 查询收据单列表
export function listBill(data) {
  return request({
    url: '/system/bill/list',
    method: 'post',
    data: data
  })
}

export function statisticsBill(data) {
  return request({
    url: '/system/bill/statistics',
    method: 'post',
    data: data
  })
}

// 查询收据单详细
export function getBill(id) {
  return request({
    url: '/system/bill/' + id,
    method: 'get'
  })
}

// 新增收据单
export function addBill(data) {
  return request({
    url: '/system/bill',
    method: 'post',
    data: data
  })
}

// 修改收据单
export function updateBill(data) {
  return request({
    url: '/system/bill',
    method: 'put',
    data: data
  })
}

// 删除收据单
export function delBill(id) {
  return request({
    url: '/system/bill/' + id,
    method: 'delete'
  })
}


export function deliverGroup(id) {
  return request({
    url: '/system/bill/deliverGroup/' + id,
    method: 'get'
  })
}

export function deliverList(data) {
  return request({
    url: '/system/bill/deliverList',
    method: 'post',
    data: data
  })
}


export function batchDeliver(data) {
  return request({
    url: '/system/bill/batchDeliver',
    method: 'post',
    data: data
  })
}


export function batchSettle(data) {
  return request({
    url: '/system/bill/batchSettle',
    method: 'post',
    data: data
  })
}