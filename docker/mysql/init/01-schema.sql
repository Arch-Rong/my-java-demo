-- 首次初始化时执行（数据目录为空时）。库 book_demo 已由 MYSQL_DATABASE 创建。
CREATE TABLE IF NOT EXISTS book (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(200) NOT NULL,
  author VARCHAR(100) NOT NULL,
  price DOUBLE NOT NULL,
  stock INT NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO book (title, author, price, stock) VALUES
  ('Spring Boot 实战', '汪云飞', 79.00, 10),
  ('深入理解 Java 虚拟机', '周志明', 129.00, 5);
