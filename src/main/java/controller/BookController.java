package controller;

import model.Book;
import service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    // 1️⃣ List all books
    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    // 2️⃣ View details of a specific book
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return service.getBookById(id);
    }

 
    @GetMapping("/analytics/authorFrequency")
    public List<Map<String, Object>> getAuthorFrequency() {
        return service.getTopAuthors();
    }


    @GetMapping("/compute/heavy")
    public Map<String, Object> computeHeavy(@RequestParam(defaultValue = "10000") int iterations) {
        return service.computeHeavy(iterations);
    }
    // 3️⃣ Search by author
    @GetMapping("/search")
    public List<Book> getBooksByAuthor(@RequestParam String author) {
        return service.getBooksByAuthor(author);
    }

    // 4️⃣ Search by genre
    @GetMapping("/genre/{genre}")
    public List<Book> getBooksByGenre(@PathVariable String genre) {
        return service.getBooksByGenre(genre);
    }
    @GetMapping("/stats/publication")
    public Map<String, Object> getPublicationStats() {
        return service.getPublicationStats();
    }
}
