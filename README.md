# 大染坊 / Ciyuanyou Template Store

次元游工作室的网站模板售卖前端。项目使用 Vue 3、Vite 和 TypeScript 搭建，当前包含首页、模板列表、模板详情、购买草稿页、价格页和接口说明页。

> 一个现代化网页模板售卖站前端，带斜切展柜、马卡龙视觉、气泡导航和移动端滑动交互。

## 项目简介

大染坊是一个现代化网页模板售卖站前端项目。首页采用斜切手风琴展柜、马卡龙配色、气泡式导航和移动端滑动切换，适合作为工作室模板商城、作品展示站或 Vue 商业页面起点。

## 功能

- 首页斜切手风琴展柜
- 首页模板自动轮播，悬停暂停
- PC 端同轨迹气泡导航
- 移动端浮动导航球
- 移动端展柜滑动切换
- 模板列表分类筛选
- 模板详情页
- 购买草稿页
- 后端接口边界预留

## 技术栈

- Vue 3
- Vue Router
- Vite
- TypeScript
- CSS Animation / Responsive Layout

## 开发

```bash
npm install
npm run dev
```

## 前后端联调

后端项目在 `backend/` 目录，开发端口默认 `3000`。前端 Vite 已配置 `/api` 代理到 `http://localhost:3000`，本地联调时保持 `.env.example` 中的默认值即可。

```bash
cd backend
./mvnw.cmd test
```

Windows 下启动后端可在 `backend` 目录运行 Maven Wrapper；数据库连接可参考 `backend/cyy-server/src/main/resources/application-dev.yml.example` 配置本地 `application-dev.yml`。

## 检查

```bash
npm exec vue-tsc -b
```

## 构建

```bash
npm run build
```

## 后端接口预留

- `GET /templates`
- `GET /templates/:id`
- `POST /orders`
- `POST /contacts`

## 许可

本项目基于 Apache License 2.0 开源，详见 [LICENSE](./LICENSE)。
