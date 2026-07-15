# Smile Operations Platform

这是一个基于 Java 的内部运营平台后端项目，包含运营状态接口、通知推送与第三方集成管理模块。

## 项目概览

该仓库模拟了 Smile Technologies 的内部系统源码，包含：
- 基于 Spring Boot 的 REST 服务
- 健康检查与通知接口
- Slack 集成配置接口
- 包含 `smile.com` 域名以及示例密钥配置的应用配置

## 运行方式

```bash
mvn spring-boot:run
```

## 关键接口

- `/api/health`
- `/api/notifications`
- `/api/integrations`

## 配置说明

应用配置位于 `src/main/resources/application.properties`，其中包含默认域名与集成相关配置。
