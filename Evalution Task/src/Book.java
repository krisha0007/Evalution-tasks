import java.util.ArrayList;

public class Book {

    private int bookId;
    private String titile;
    private String author;
    private int price;

    public Book(int bookId, String titile, String author, int price) {
        this.bookId = bookId;
        this.titile = titile;
        this.author = author;
        this.price = price;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitile() {
        return titile;
    }

    public void setTitile(String titile) {
        this.titile = titile;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void displayDetails() {
        System.out.println(bookId);
        System.out.println(titile);
        System.out.println(author);
        System.out.println(price);
    }
}

class TextBook extends Book {
    private String subject;

    public TextBook(int bookId, String title, String author, int price, String subject) {
        super(bookId, title, author, price);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }


    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println(subject);

    }
}

class ReferenceBook extends Book {
    private String category;

    public ReferenceBook(int bookId, String titile, String author, int price) {
        super(bookId, titile, author, price);
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
    }
}

class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);

    }

    public void displayAllBooks() {
        for (Book book : books) {
            book.displayDetails();
        }
    }
}

    class Library_Management {
        public static void main(String[] args) {
            Library library = new Library();

            library.addBook(new TextBook(1, "Java Basics", "Yesha", 400, "CE\n"));
            library.addBook(new TextBook(2, "Pyhton", "Madhvi", 300, "IT"));

            library.displayAllBooks();
        }
    }
