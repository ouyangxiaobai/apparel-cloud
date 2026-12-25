# 服装企业云盘 · 同名文件与目录查询

[99源码网 · 服装企业云盘项目介绍](https://ym.maptoface.com/archives/61071)

春季和秋季都交了一份“尺码表.xlsx”。只看名字，无法判断设计师想找哪份资料。这个仓库用一个可运行的本地演示，带你从页面上的目录路径追到 MySQL 的父子记录。

## 目录与运行范围

- demo 是为本次开源新增的独立 Spring Boot 2.5.1 + Vue 2.7.16 只读示例。无需 Node，页面从本地加载 Vue。下方八张截图均来自本地实测，数据为虚构样例，大小按 KB 展示。
- schema.sql 提取原库 21 张表的结构，demo.sql 仅填充 tb_file。没有真实资料、账号或文件内容。
- reference 中保留 mycloud-admin-windows 的 Java 和 Mapper、mycloud-window 服务端代码（含 HdfsConn）及部分 Vue 目录和分享页面，便于对照阅读。可从 FileEntity、FileDao.xml 和 AppFileController 跟踪原项目。已移除部署配置、第三方服务凭据及外部预览服务，参考代码不构成可独立启动的完整集群。
- 实测范围为本机只读查询。未联调 Hadoop、上传、下载、分享、登录或在线预览。请勿连接生产库或对公网开放。示例不做用户权限隔离。

## 在本机启动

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

## 跟着八张图验证

### 1. 从根目录进入

![全部资料](docs/root.jpg)

根节点用 parent_id=0 表示。四个目录排在交付清单之前，按 type 和 id 排序。文件行只展示元数据。

### 2. 为什么少了一项

![春季系列](docs/spring.jpg)

春季下有五条记录。编号 15 的废弃版有效标记为 0，因此只显示四项。

### 3. 换季后对照同名文件

![秋季系列](docs/autumn.jpg)

点击上方全部资料，再进入秋季。比较编号 12 和 21，分别是 38 KB 和 62 KB。名称相同，父目录不同，不能据此判定二进制内容是否重复。

~~~sql
SELECT id,parent_id,original_name,length FROM tb_file
WHERE original_name='尺码表.xlsx' AND is_valid=1 ORDER BY id;
~~~

### 4. 只筛选当前层

![春季搜索棉麻](docs/filter.jpg)

输入棉麻，四项中保留 PDF 和 PNG。关键词由浏览器在当前结果集内匹配，没有递归查询子目录。

### 5. 再进入一层

![打样记录](docs/nested.jpg)

清空搜索框，点击打样记录。此时 parent=11，首样反馈与二次改版的父节点相同。点击路径上的春季系列即可返回。

### 6. 查看另一组资料

![面料图库](docs/fabric.jpg)

面料图库有三张 PNG 的记录。列表里的格式标签从名称后缀取得，不能用来校验文件真实类型。

### 7. 有记录却搜不到

![秋季未匹配](docs/none.jpg)

秋季搜索棉麻显示 0 / 3。清空输入后恢复三条，无需重新请求数据库。

### 8. 目录本身为空

![待归档](docs/empty.jpg)

待归档显示 0 / 0。若请求异常，页面会显示读取失败。可在 Drive.java 对照参数化查询，在 index.html 对照路径数组和过滤逻辑。

## 许可

自有代码依 MIT 许可发布，详见 LICENSE。Vue 采用其随附的 LICENSE-Vue。原代码中的作者、版权和第三方声明保留，联系邮箱已脱敏。第三方组件和依赖遵守各自的许可证。
