### 配置

```java

<!-- Spring Data JPA -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- PostgreSQL 数据库驱动 --> 可以把数据库驱动理解成 Java 和数据库之间的通信工具。
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>


```


## 配置数据库

```yaml

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/bookdb
    username: postgres
    password: your_password

  jpa:
    show-sql: true  //表示在控制台显示 Hibernate 执行的 SQL。 因为 JPA 自动生成 SQL，我们需要知道它底层到底执行了什么。

    hibernate:
      ddl-auto: update //表示 Hibernate 可以根据你的实体映射尝试更新数据库表结构。

    properties:
      hibernate:
        format_sql: true
```

## 第三步：定义 Entity 实体类

```java
@Entity  //加上 @Entity，相当于告诉 JPA：这个类是一个持久化实体，请识别它，并按照映射规则管理它与数据库之间的关系。
@Table(name = "book") //表示 Book 类对应数据库中的 book 表。
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //这个注解表示主键由指定策略生成。
    private Long id;

    @Column(nullable = false, length = 200) //它用于描述 Java 属性对应的数据库列。
    private String title;

    private Double price;

    private Integer stock;

    public Book() {
    }

    // Getter 和 Setter
}
```

- 
@component   spring Ioc 普通组件 Bean
@Service    Spring IoC  业务逻辑组件
@Repository	Spring 数据访问体系	数据访问组件
@Entity	JPA / Hibernate	数据库实体映射