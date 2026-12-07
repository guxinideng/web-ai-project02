# web-ai-project02

Tlias 智能学习辅助系统（课程练习）。

- `tlias-web-management/`：后端，Spring Boot 3 + MyBatis + Druid + MySQL，JDK 17，Maven
- `tlias-web-front/`：前端静态页面 + nginx 配置与启停脚本

## 运行前：自己建数据库配置

数据库密码不提交到仓库。克隆后：

1. 进入 `tlias-web-management/src/main/resources/`
2. 复制 `application.yaml.example` 为 `application.yaml`
3. 把 `username`、`password`、`url` 改成自己的数据库信息（示例库名 `tlias-ai`，端口 `3307`）
4. 用 IDEA 打开 `tlias-web-management`，运行 `TliasWebManagementApplication`
