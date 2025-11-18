package service;

import model.Book;
import repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    // 1️⃣ Get all books
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    // 2️⃣ Get book by ID
    public Book getBookById(int id) {
        return repository.findById(id);
    }

    // 3️⃣ Get books by author
    public List<Book> getBooksByAuthor(String author) {
        return repository.findByAuthor(author);
    }

    // 4️⃣ Get books by genre
    public List<Book> getBooksByGenre(String genre) {
        return repository.findByGenre(genre);
    }
 // 6️⃣ Top 5 authors by number of books
 // 6️⃣ Top 5 authors by number of books
 // 6️⃣ Top 5 authors by number of books
    public List<Map<String, Object>> getTopAuthors() {
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(Book::getAuthor, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .map(e -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("author", e.getKey());
                    map.put("count", e.getValue());
                    return map;
                })
                .collect(Collectors.toList());
    }


    // 7️⃣ Heavy compute simulation
    public Map<String, Object> computeHeavy(int iterations) {
        long start = System.currentTimeMillis();
        List<Book> books = repository.findAll();

        double score = 0;
        for (int i = 1; i <= iterations; i++) {
            for (Book book : books) {
                score += Math.sqrt(book.getPublicationYear() * i % 9973);
            }
        }

        long end = System.currentTimeMillis();
        long duration = end - start;

        return Map.of(
                "iterations", iterations,
                "score", String.format("%.2f", score),
                "time_ms", duration
        );
    }

    // 5️⃣ Publication statistics
    public Map<String, Object> getPublicationStats() {
        List<Book> allBooks = repository.findAll();
        List<Integer> years = allBooks.stream()
                .map(Book::getPublicationYear)
                .sorted()
                .collect(Collectors.toList());

        if (years.isEmpty()) {
            return Map.of("message", "No books available to calculate statistics");
        }

        int earliest = years.get(0);
        int latest = years.get(years.size() - 1);

        double average = years.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);

        double median;
        int size = years.size();
        if (size % 2 == 0) {
            median = (years.get(size / 2 - 1) + years.get(size / 2)) / 2.0;
        } else {
            median = years.get(size / 2);
        }

        double mean = average;
        double variance = years.stream()
                .mapToDouble(y -> Math.pow(y - mean, 2))
                .average()
                .orElse(0.0);

        double stdDev = Math.sqrt(variance);

        return Map.of(
                "earliest_publication_year", earliest,
                "latest_publication_year", latest,
                "average_publication_year", String.format("%.2f", average),
                "median_publication_year", String.format("%.2f", median),
                "std_deviation_publication_year", String.format("%.2f", stdDev)
        );
    }
}
