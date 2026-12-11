# ht

汇通物流管理系统。原项目为 Spring 4.2 + SpringMVC + MyBatis 的 JSP 工程，现已迁移到 Spring Boot 2.7。

## 技术栈

| 组件 | 版本 / 说明 |
| --- | --- |
| Spring Boot | 2.7.18 |
| JDK | 编译级别 Java 8，可在 JDK 8+（含 JDK 21）运行 |
| 视图层 | Thymeleaf 3（替代 JSP） |
| 持久层 | MyBatis（mybatis-spring-boot-starter 2.3.2） |
| 分页 | PageHelper（pagehelper-spring-boot-starter 1.4.7，Oracle 方言） |
| 数据库 | Oracle，驱动 ojdbc8 21.9.0.0，HikariCP 连接池 |
| 构建 | Maven（jar 打包 + 内嵌 Tomcat） |

## 运行

```bash
mvn clean package
java -jar target/ht-0.0.1-SNAPSHOT.jar
```

默认端口 `8090`，访问 http://localhost:8090/ 。

数据库连接配置在 `src/main/resources/application.yml`，默认指向本机 Oracle XE：

```yaml
spring:
  datasource:
    url: jdbc:oracle:thin:@127.0.0.1:1521:XE
    username: ht
    password: ht
```

## 目录结构

```
src/main/java/cn/tarena/ht
├── HtApplication.java         启动类（@MapperScan + 事务）
├── controller/                控制器
│   ├── HomeController.java    首页框架与各模块页面
│   ├── LoginController.java   过渡登录（暂未接入安全框架）
│   └── BaseController.java    日期参数绑定
├── pojo/                      实体
│   ├── BaseEntity.java        审计字段基类
│   └── CurrentUser.java       会话用户
├── mapper/                    MyBatis Mapper 接口（待补充）
├── service/                   业务层（待补充）
└── tool/TimeTool.java

src/main/resources
├── application.yml            数据源、MyBatis、PageHelper、Thymeleaf 配置
├── static/staticfile/         原 webapp/staticfile 静态资源
└── templates/                 Thymeleaf 模板
    ├── fragments/common.html  公共 CSS/JS 片段
    ├── home/                  首页框架、标题栏、左侧菜单、留言板
    ├── cargo/                 货运管理
    ├── baseinfo/              基础信息
    ├── stat/                  统计查询
    ├── sysadmin/              系统管理（含部门列表、登录）
    └── error.html             全局错误页
```

## URL 对照

| 原 JSP 入口 | 迁移后 |
| --- | --- |
| `/index.jsp` → `home.action` | `/` → `/home` |
| `home.action` / `title.action` / `homeLeft.action` / `homeMain.action` | `/home` `/title` `/homeLeft` `/homeMain` |
| `cargoLeft.action` / `cargoMain.action` | `/cargoLeft` / `/cargoMain` |
| `baseinfoLeft.action` / `baseinfoMain.action` | `/baseinfoLeft` / `/baseinfoMain` |
| `statLeft.action` / `statMain.action` | `/statLeft` / `/statMain` |
| `sysadminLeft.action` / `sysadminMain.action` | `/sysadminLeft` / `/sysadminMain` |
| `login.action` / `logout` | `GET/POST /login`、`GET /logout` |

## 迁移说明

- 全部 `.action` 后缀已去掉，页面链接改用 Thymeleaf `@{...}`。
- JSP 的 `include` 由 `fragments/common.html` 两个片段替代。
- 移除 Shiro 依赖及页面中的 shiro 标签，登录暂时只写入会话，后续可接入 Spring Security。
- 移除 `ojdbc6` 手工安装依赖、bonecp/druid 未使用配置、Struts 标签错误页。
- 原项目未实现的业务（合同、报运、部门/用户/角色 CRUD 等）保持原状：页面与菜单已迁移，但对应 Controller / Service / Mapper 仍需补充。
