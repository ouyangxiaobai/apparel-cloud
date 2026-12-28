# 服装企业云盘

[99源码网 · 项目详情](https://ym.maptoface.com/archives/61071)

服装企业按季节、款式和打样批次归档设计资料。员工通过目录查找面料图片和尺码表，管理员维护部门、角色和菜单权限。本仓库保留原系统的部分前后端源码及数据库结构，并提供可独立运行的目录查询示例。

## 原系统运行截图

以下截图取自原系统管理后台。下文的本地示例只提供文件查询，不包含这些管理页面。

### 角色管理

管理员可按角色名称检索记录，查看所属部门，再选择需要调整的角色。

![角色列表与所属部门](roles.jpg)

### 菜单权限

编辑角色时，管理员通过树形菜单选择可用功能。部署时还需在服务端校验访问权限。

![角色编辑页中的菜单权限树](permissions.jpg)

## 架构与源码导航

| 路径 | 内容与阅读入口 |
| --- | --- |
| reference/vue-projectManage-window | Vue 目录浏览和分享页面 |
| reference/mycloud-window | 文件服务端代码，从 AppFileController 跟踪请求，HdfsConn 负责 HDFS 连接 |
| reference/mycloud-admin-windows | 管理端实体与数据访问映射，参见 FileEntity 和 FileDao.xml |
| schema.sql 和 demo.sql | 原库 21 张表的结构与虚构的文件元数据，无实际文件内容 |
| demo | Spring Boot 2.5.1、JdbcTemplate 和 Vue 2.7.16，前端静态资源随应用打包，无需 Node.js |

原系统的部署配置、外部预览服务和第三方凭据已移除。reference 无法独立启动完整集群。已验证范围限于本机只读查询，未联调 Hadoop、登录、上传、下载、分享和预览。示例未提供用户权限隔离，请仅在本机使用。

## 本地示例安装与启动
使用 JDK 8、Maven 3.9 和 MySQL 5.7。先在仓库根目录用 mysql --default-character-set=utf8 -u root -p 进入客户端。请使用全新的空库，替换下方口令。已有同名库时先换库名并同步修改连接参数。

~~~sql
CREATE DATABASE drive_demo CHARACTER SET utf8mb4;
USE drive_demo;
SOURCE schema.sql
SOURCE demo.sql
CREATE USER 'drive_demo'@'localhost' IDENTIFIED BY '请替换为本机随机口令';
GRANT SELECT ON drive_demo.tb_file TO 'drive_demo'@'localhost';
SELECT parent_id, COUNT(*) FROM tb_file WHERE is_valid=1 GROUP BY parent_id;
~~~

在仓库根目录打开 PowerShell。连接默认使用本机 3306 端口，如有不同可用 SPRING_DATASOURCE_URL 覆盖 application.properties 中的连接串。

~~~powershell
$env:SPRING_DATASOURCE_PASSWORD = Read-Host "输入刚设置的只读口令" -MaskInput
Set-Location demo
mvn clean package
java -jar target/drive-1.jar
~~~

上面的 -MaskInput 适用于 PowerShell 7.1 及以上。浏览器打开 http://127.0.0.1:8080/ 。Ctrl+C 停止后执行 Remove-Item Env:SPRING_DATASOURCE_PASSWORD。端口冲突时在启动参数末尾追加 --server.port=8081。若首页提示读取失败，先检查 /api/files?parent=0 能否返回五条数据，再核对当前库、只读授权和连接端口。重复导入 demo.sql 会触发主键冲突。

## 接口验证

Vue 页面调用 GET /api/files，Drive.java 使用参数化查询按 parent_id 查找直接子项，排除 is_valid=0 的记录，按 type 和 id 排序。返回字段为 id、title、type 和 size。

| 请求 | 预期结果 |
| --- | --- |
| /api/files?parent=0 | 四个目录和一份交付清单 |
| /api/files?parent=1 | 春季系列四项，包含 38 KB 的尺码表，隐藏已作废的记录 15 |
| /api/files?parent=2 | 秋季系列三项，同名尺码表为 62 KB |
| /api/files?parent=4 | 空数组 |

若要验证目录隔离，在春季系列与秋季系列分别搜索“尺码表”。两个结果的记录 ID 应分别为 12 和 21。搜索只过滤当前目录，清空关键词即可恢复列表。

## 许可

自有代码依 MIT 许可发布，详见 LICENSE。Vue 采用其随附的 LICENSE-Vue。原代码中的作者、版权和第三方声明保留，联系邮箱已脱敏。第三方组件和依赖遵守各自的许可证。
