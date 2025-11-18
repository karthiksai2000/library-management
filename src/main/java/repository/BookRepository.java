package repository;

import model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class BookRepository {

    private List<Book> books = new ArrayList<>();

    public BookRepository() {
    	 books.add(new Book(6, "The Guide", "R.K. Narayan", 1958, "Fiction"));
         books.add(new Book(7, "Malgudi Days", "R.K. Narayan", 1943, "Short Stories"));
         books.add(new Book(8, "The God of Small Things", "Arundhati Roy", 1997, "Fiction"));
         books.add(new Book(9, "Five Point Someone", "Chetan Bhagat", 2004, "Fiction"));
         books.add(new Book(10, "2 States", "Chetan Bhagat", 2009, "Romance"));
         books.add(new Book(11, "The White Tiger", "Aravind Adiga", 2008, "Fiction"));
         books.add(new Book(12, "The Immortals of Meluha", "Amish Tripathi", 2010, "Mythology"));
         books.add(new Book(13, "The Secret of the Nagas", "Amish Tripathi", 2011, "Mythology"));
         books.add(new Book(14, "The Palace of Illusions", "Chitra Banerjee Divakaruni", 2008, "Mythology"));
         books.add(new Book(15, "Train to Pakistan", "Khushwant Singh", 1956, "Historical Fiction"));
         books.add(new Book(16, "The Blue Umbrella", "Ruskin Bond", 1974, "Children"));
         books.add(new Book(17, "Room on the Roof", "Ruskin Bond", 1956, "Fiction"));
         books.add(new Book(18, "Ignited Minds", "A.P.J. Abdul Kalam", 2002, "Motivational"));
         books.add(new Book(19, "Wings of Fire", "A.P.J. Abdul Kalam", 1999, "Autobiography"));
         books.add(new Book(20, "The Monk Who Sold His Ferrari", "Robin Sharma", 1996, "Self-Help"));
         books.add(new Book(21, "Life is What You Make It", "Preeti Shenoy", 2011, "Romance"));
         books.add(new Book(22, "The 3 Mistakes of My Life", "Chetan Bhagat", 2008, "Fiction"));
      }

    public List<Book> findAll() {
        return books;
    }

    public Book findById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Book> findByAuthor(String author) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public List<Book> findByGenre(String genre) {
        return books.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
}
