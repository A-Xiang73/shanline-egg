# 鸡蛋同城配送员工端（V1）

## 目录结构
- `frontend/`：Vue 3 员工端移动工作台
- `ruoyi-delivery/`：RuoYi-Vue 配送业务模块与后端服务（唯一后端目录）
- `docs/`：需求、设计、测试、上线文档

## 启动方式

### 1) 后端
- 启动 RuoYi-Vue 后端工程
- 默认端口：`8080`
- 配送业务接口由 `ruoyi-delivery` 模块提供，**不要再使用旧的 `backend/` 目录**

### 2) 前端
```bash
cd frontend
npm install
npm run dev
```
默认端口：`5173`

## 已实现功能
- 账号密码登录与退出
- 首页配送流水回显
- 新增配送单、提交成功后返回首页
- 配送单详情查看与修改
- 历史记录查询与商家筛选
- 个人信息查看与退出登录

## 当前技术说明
- 前端使用 Vue 3 + Vite + Pinia + Vue Router + Element Plus
- 后端已切换为 RuoYi-Vue 体系
- 登录、token、用户信息获取复用 RuoYi-Vue 标准接口
- 配送单数据由 `sl_delivery_record` 表保存
- 所有后端改动统一放在 `ruoyi-delivery/`，不再在 `backend/` 中开发

## 文档入口
- `docs/V1需求说明书.md`
- `docs/V1验收清单.md`
- `docs/系统设计与接口说明.md`
- `docs/测试报告与缺陷清单.md`
- `docs/预发布与上线检查清单.md`
