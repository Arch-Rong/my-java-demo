## Spring WebFlux 


Spring WebFlux 基于 Project Reactor 实现，它提供了两种核心的响应式类型。

在 pom.xml 中添加 Project Reactor 依赖或 Spring WebFlux 依赖：

```java
<dependency>
    <groupId>io.projectreactor</groupId>
    <artifactId>reactor-core</artifactId>
    <version>2025.0.6</version>
</dependency>

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webflux</artifactId>
</dependency>
```


Mono —— 0 或 1 个元素的异步序 列


- DataSource：负责提供数据库连接。
- JdbcTemplate：负责执行数据库操作。
- RowMapper：负责将数据库数据转换成 Java 对象。



DataSource 是接口，HikariDataSource 是具体实现。
