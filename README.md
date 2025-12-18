# Spring Boot Canal 数据同步项目

## 项目介绍

本项目是一个基于 Spring Boot 和 Canal 实现的 MySQL 数据库数据同步应用。通过 Canal 监听 MySQL 数据库的 binlog 日志，实时捕获数据变化（新增、修改、删除），并进行相应的业务处理。

## 技术栈≤

- Spring Boot 2.4.5
- Canal 1.2.1-RELEASE
- MySQL

- Lombok

## 快速开始

### 1. 环境准备

- JDK 8+
- Maven 3.6+
- MySQL 5.7+
- Canal Server 1.1.4+（需单独部署）

### 2. Canal Server 配置

1. 下载 Canal Server 并解压
2. 修改 `conf/example/instance.properties` 文件：
   ```properties
   # 数据库连接信息
   canal.instance.master.address=127.0.0.1:3306
   canal.instance.dbUsername=root
   canal.instance.dbPassword=root
   
   # 要监听的数据库和表
   canal.instance.filter.regex=canaldb\.t_employee
   ```
3. 启动 Canal Server：
   ```bash
   bin/startup.sh
   ```

### 3. 项目配置

1. 修改 `application.yml` 文件中的 Canal 配置：
   ```yaml
   canal:
     destination: jobs
     server: 127.0.0.1:11111
     user-name: admin
     password: password
   ```

2. 修改数据库连接配置：
   ```yaml
   canal.conf:
     srcDataSources:
       defaultDS:
         url: jdbc:mysql://127.0.0.1:3306/canaldb?useSSL=false
         username: root
         password: root
   ```

### 4. 数据库初始化

执行 `canaldb.sql` 文件创建数据库和表：

```bash
mysql -u root -p < canaldb.sql
```

### 5. 启动项目

```bash
mvn spring-boot:run
```

## 项目结构

```
springboot_canal/
├── src/
│   ├── main/
│   │   ├── java/com/jobs/
│   │   │   ├── handler/          # Canal 事件处理器
│   │   │   │   └── EmployeeHandler.java
│   │   │   ├── pojo/             # 实体类
│   │   │   │   └── Employee.java
│   │   │   └── MainApp.java      # 应用入口
│   │   └── resources/
│   │       └── application.yml   # 应用配置
├── canaldb.sql                   # 数据库初始化脚本
└── pom.xml                       # Maven 依赖配置
```

## 核心功能

### 数据变化监听

通过 `@CanalTable` 注解监听指定表的变化：

```java
@CanalTable("t_employee")
@Component
public class EmployeeHandler implements EntryHandler<Employee> {
    // ...
}
```

### 事件处理

实现 `EntryHandler` 接口，处理数据的增删改事件：

- `insert(Employee employee)`：处理新增数据
- `update(Employee before, Employee after)`：处理更新数据
- `delete(Employee employee)`：处理删除数据

### 数据同步

在事件处理方法中，可以将数据同步到其他存储系统，如：
- Redis 缓存
- Elasticsearch
- 其他 MySQL 数据库
- MongoDB 等

## 配置说明

### Canal 核心配置

| 配置项 | 说明 | 默认值 |
|-------|------|-------|
| canal.destination | Canal 实例名称 | jobs |
| canal.server | Canal Server 地址 | 127.0.0.1:11111 |
| canal.user-name | Canal 用户名 | admin |
| canal.password | Canal 密码 | password |

### 高级配置

```yaml
canal.conf:
  mode: tcp                      # 连接模式
  canalServerHost: 127.0.0.1:11111  # Canal Server 地址
  batchSize: 500                 # 批量处理大小
  syncBatchSize: 1000            # 同步批量大小
  retries: 3                     # 重试次数
  timeout: 1000                  # 超时时间(ms)
```

### 数据源配置

```yaml
canal.conf:
  srcDataSources:
    defaultDS:
      url: jdbc:mysql://127.0.0.1:3306/canaldb?useSSL=false
      username: root
      password: root
```

## 使用示例

### 监听数据变化

当数据库表 `t_employee` 发生数据变化时，控制台会输出相应的信息：

```
添加了：Employee(e_id=4, e_name=张三, e_age=25)
更新前：Employee(e_id=4, e_name=张三, e_age=25)
更新后：Employee(e_id=4, e_name=李四, e_age=26)
删除了：Employee(e_id=4, e_name=李四, e_age=26)
```

### 自定义数据处理

在事件处理方法中，可以添加自定义的业务逻辑，例如将数据同步到 Redis：

```java
@Override
public void insert(Employee employee) {
    System.out.println("添加了：" + employee);
    // 将数据同步到 Redis
    redisTemplate.opsForValue().set("employee:" + employee.getE_id(), employee);
}
```

## 注意事项

1. MySQL 必须开启 binlog，且格式为 ROW：
   ```sql
   SET GLOBAL binlog_format = 'ROW';
   SET GLOBAL binlog_row_image = 'FULL';
   ```

2. Canal Server 与项目中的 destination 必须保持一致

3. 实体类的属性名称必须与数据库表字段名称保持一致

4. 如需监听多个表，可创建多个 Handler 类，每个类使用 `@CanalTable` 注解指定不同的表名

## 扩展功能

本项目可以轻松扩展以下功能：

- 数据同步到 Redis/Elasticsearch/MongoDB
- 数据变更消息发送到 Kafka/RabbitMQ
- 数据变更记录审计日志
- 分布式环境下的高可用部署

## License

MIT
