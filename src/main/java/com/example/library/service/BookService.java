package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        // TODO: Thêm log DEBUG, INFO tại đây
        log.debug("Get all books");

        List<Book> list = bookRepository.findAll();

        log.info("Found {} books", list.size());

        return list;
    }

    public Book getBookById(Long id) {
        // TODO: Thêm log DEBUG, INFO, ERROR tại đây

        log.debug("Get book with id: {}", id);

        try {
            Book book = bookRepository.findById(id)
                    .orElseThrow( () -> new BookNotFoundException(id));

            log.info("Book found: {}", book.getTitle());

            return book;
        } catch (BookNotFoundException ex) {
            log.error("Book not found with id: {}", id);

            throw ex;
        }
    }

    public Book createBook(Book book) {
        // TODO: Thêm log DEBUG, INFO tại đây

        log.debug("Create new book: {}", book);

        Book saveBook = bookRepository.save(book);

        log.info("Book created with id {}", saveBook.getId());

        return saveBook;
    }

    public Book updateBook(Long id, Book book) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setCategory(book.getCategory());
        existing.setQuantity(book.getQuantity());
        return bookRepository.save(existing);
    }

    public Book patchBook(Long id, Book book) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        if (book.getTitle() != null) existing.setTitle(book.getTitle());
        if (book.getAuthor() != null) existing.setAuthor(book.getAuthor());
        if (book.getCategory() != null) existing.setCategory(book.getCategory());
        if (book.getQuantity() != null) existing.setQuantity(book.getQuantity());
        return bookRepository.save(existing);
    }

    public void deleteBook(Long id) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        bookRepository.delete(existing);
    }
}
