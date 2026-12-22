package com.example.bookmanager.repository;

import com.example.bookmanager.model.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class BookRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<Book> BOOK_ROW_MAPPER = (rs, rowNum) -> {
        Book book = new Book();
        book.setId(rs.getLong("id"));
        book.setTitle(rs.getString("title"));
        book.setAuthor(rs.getString("author"));
        book.setPrice(rs.getDouble("price"));
        book.setStock(rs.getInt("stock"));
        book.setContent(rs.getString("content"));
        return book;
    };

    public BookRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Book save(Book book) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO book (title, author, price, stock, content) VALUES (?, ?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());
            ps.setInt(4, book.getStock());
            ps.setString(5, book.getContent());
            return ps;
        }, keyHolder);
        Number key = keyHolder.getKey();
        if (key != null) {
            book.setId(key.longValue());
        }
        return book;
    }

    public Book findById(Long id) {
        List<Book> books = jdbcTemplate.query(
                "SELECT id, title, author, price, stock, content FROM book WHERE id = ?",
                BOOK_ROW_MAPPER,
                id);
        return books.isEmpty() ? null : books.get(0);
    }

    public List<Book> findAll() {
        return jdbcTemplate.query(
                "SELECT id, title, author, price, stock, content FROM book ORDER BY id",
                BOOK_ROW_MAPPER);
    }

    public boolean deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM book WHERE id = ?", id) > 0;
    }

    public void deleteAll() {
        jdbcTemplate.update("DELETE FROM book");
    }

    public Book update(Book book) {
        int rows = jdbcTemplate.update(
                "UPDATE book SET title = ?, author = ?, price = ?, stock = ?, content = ? WHERE id = ?",
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getStock(),
                book.getContent(),
                book.getId());
        return rows > 0 ? book : null;
    }

    public List<Book> findByAuthor(String author) {
        return jdbcTemplate.query(
                "SELECT id, title, author, price, stock, content FROM book WHERE author = ? ORDER BY id",
                BOOK_ROW_MAPPER,
                author);
    }

    public List<Book> findByPriceRange(Double min, Double max) {
        return jdbcTemplate.query(
                "SELECT id, title, author, price, stock, content FROM book WHERE price BETWEEN ? AND ? ORDER BY id",
                BOOK_ROW_MAPPER,
                min,
                max);
    }
}
