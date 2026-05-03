import request from '@/utils/request'

export function accountEdit(data) {
  return request({
    url: '/system/warehouse/account/edit',
    method: 'post',
    data: data
  })
}

export function stockEdit(data) {
  return request({
    url: '/system/warehouse/stock/edit',
    method: 'post',
    data: data
  })
}

// 查询【请填写功能名称】列表
export function listWarehouse(query) {
  return request({
    url: '/system/warehouse/list',
    method: 'get',
    params: query
  })
}

// 查询【请填写功能名称】详细
export function getWarehouse(id) {
  return request({
    url: '/system/warehouse/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addWarehouse(data) {
  return request({
    url: '/system/warehouse',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateWarehouse(data) {
  return request({
    url: '/system/warehouse',
    method: 'put',
    data: data
  })
}

// 删除【请填写功能名称】
export function delWarehouse(id) {
  return request({
    url: '/system/warehouse/' + id,
    method: 'delete'
  })
}
