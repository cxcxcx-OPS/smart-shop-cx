========================================
   CX百货商城 - 智慧商品信息管理系统
========================================

【项目说明】
基于 Spring Boot + MyBatis + Thymeleaf 的电商系统

【环境要求】
- JDK 17 或 21
- Maven（IDEA自带）
- 无需安装MySQL（数据库已部署在远程服务器）

【启动步骤】
1. 用 IntelliJ IDEA 打开本文件夹
2. 等待右下角 Maven 加载完成（首次会下载依赖）
3. 找到 SmartShopApplication.java → 右键 Run
4. 浏览器打开 http://localhost:8080

【登录账号】
管理员：admin / admin123
普通用户：点击"免费注册"自行注册

【数据库配置】
无需修改！已指向远程数据库。
主机：129.204.142.57
库名：2024cx
用户名：root
密码：Bigdata22!

【项目结构】
src/main/java/com/smartshop/
  controller/    - 控制层（10个）
  entity/        - 实体类（8个）
  mapper/        - 数据访问层（6个）
  service/       - 业务逻辑层（4个）
  security/      - 安全配置（2个）

src/main/resources/
  templates/     - 前端页面（22个HTML）
  static/img/    - 商品图片（35张）
  application.yml / application-prd.yml  - 配置文件
