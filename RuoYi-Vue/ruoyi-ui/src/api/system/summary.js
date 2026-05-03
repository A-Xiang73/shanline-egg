import request from '@/utils/request'

export function statisticsSummary(data) {
  return request({
    url: '/system/summary/statistics',
    method: 'post',
    data: data
  })
}

// 查询【请填写功能名称】列表
export function listSummary(data) {
  return request({
    url: '/system/summary/list',
    method: 'post',
    data: data
  })
}

// 查询【请填写功能名称】详细
export function getSummary(id) {
  return request({
    url: '/system/summary/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addSummary(data) {
  return request({
    url: '/system/summary',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateSummary(data) {
  return request({
    url: '/system/summary',
    method: 'put',
    data: data
  })
}

// 删除【请填写功能名称】
export function delSummary(id) {
  return request({
    url: '/system/summary/' + id,
    method: 'delete'
  })
}
