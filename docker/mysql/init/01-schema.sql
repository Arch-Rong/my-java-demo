-- 首次初始化时执行（数据目录为空时）。库 book_demo 已由 MYSQL_DATABASE 创建。
CREATE TABLE IF NOT EXISTS book (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(200) NOT NULL,
  author VARCHAR(100) NOT NULL,
  price DOUBLE NOT NULL,
  stock INT NOT NULL,
  content TEXT NULL COMMENT '书的内容'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO book (title, author, price, stock, content) VALUES
  ('Spring Boot 实战', '汪云飞', 79.00, 10, 'Spring Boot 入门与实战示例。'),
  ('深入理解 Java 虚拟机', '周志明', 129.00, 5, 'JVM 原理、内存模型与调优实践。');
