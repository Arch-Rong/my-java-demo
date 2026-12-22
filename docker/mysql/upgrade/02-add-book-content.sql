-- 已有环境增量：为 book 表增加内容字段。
-- 若列已存在会报 Duplicate column，可忽略。
ALTER TABLE book
  ADD COLUMN content TEXT NULL COMMENT '书的内容' AFTER stock;
