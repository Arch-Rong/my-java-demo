# @Autowired 详解与注入决策流程
课程目标
- 深入理解 @Autowired 的工作原理
- 掌握 @Primary、@Qualifier 处理多 Bean 场景的方法
- 了解 @Resource 与 @Autowired 的区别
- 能够在复杂依赖场景下正确选择注入方式



@Autowired 是 Spring 提供的自动依赖注入注解。

你可以把它理解为向 Spring 容器提出一个申请：

我需要一个这种类型的对象，请帮我找到它并交给我。

```java
@Autowired
private BookService bookService;ß

```

代码	含义
@Autowired	请 Spring 帮我注入对象
BookService	我需要的对象类型
bookService	用来保存对象的成员变量


@Qualifier：我就要指定的那个 Bean 



注解	通俗理解	主要作用
@Component	这个对象交给 Spring 管理	注册 Bean
@Autowired	我需要这个对象，Spring 帮我找	依赖注入
@PostConstruct	等我的依赖准备好了，再执行这个方法	初始化