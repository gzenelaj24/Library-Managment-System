import java.io.*;
import java.util.ArrayList;

public class BookFileManager {

    private static final String booksFile = "books.dat";

    // Save books to file
    public static void saveBooks(ArrayList<Book> books) {
    	try (ObjectOutputStream out =
    			new ObjectOutputStream(new FileOutputStream(booksFile))) {
    		out.writeObject(books);
    	} catch (IOException e) {
    		e.printStackTrace();
    	}
    	
    }
    // Load books from file
    public static ArrayList<Book> loadBooks() {
        File file = new File(booksFile);

        if (!file.exists()) {
            ArrayList<Book> books = createDefaultBooks();
            saveBooks(books);
            return books;
        }

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(booksFile))) {
            return (ArrayList<Book>) in.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }


    // Initial database
    private static ArrayList<Book> createDefaultBooks() {
        ArrayList<Book> books = new ArrayList<>();

        books.add(new Book("1984", "George Orwell", "Dystopian", "9780451524935", 1949));
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", "Classic", "9780061120084", 1960));
        books.add(new Book("The Hobbit", "J.R.R. Tolkien", "Fantasy", "9780547928227", 1937));
        books.add(new Book("Pride and Prejudice", "Jane Austen", "Romance", "9781503290563", 1813));
        books.add(new Book("Harry Potter", "J.K. Rowling", "Fantasy", "9780747532743", 1997));
        books.add(new Book("Animal Farm", "George Orwell", "Political Satire", "9780451526342", 1945));
        books.add(new Book("Brave New World", "Aldous Huxley", "Dystopian", "9780060850524", 1932));
        books.add(new Book("Fahrenheit 451", "Ray Bradbury", "Dystopian", "9781451673319", 1953));
        books.add(new Book("The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", "9780261102385", 1954));
        books.add(new Book("The Catcher in the Rye", "J.D. Salinger", "Classic", "9780316769488", 1951));
        books.add(new Book("The Alchemist", "Paulo Coelho", "Fiction", "9780061122415", 1988));
        books.add(new Book("The Chronicles of Narnia", "C.S. Lewis", "Fantasy", "9780066238500", 1956));
        books.add(new Book("The Da Vinci Code", "Dan Brown", "Thriller", "9780307474278", 2003));
        books.add(new Book("The Hunger Games", "Suzanne Collins", "Dystopian", "9780439023481", 2008));
        books.add(new Book("The Fault in Our Stars", "John Green", "Romance", "9780142424179", 2012));
        books.add(new Book("Jane Eyre", "Charlotte Brontë", "Classic", "9780142437209", 1847));
        books.add(new Book("Wuthering Heights", "Emily Brontë", "Classic", "9780141439556", 1847));
        books.add(new Book("The Kite Runner", "Khaled Hosseini", "Drama", "9781594631931", 2003));
        books.add(new Book("Life of Pi", "Yann Martel", "Adventure", "9780156027328", 2001));
        books.add(new Book("The Book Thief", "Markus Zusak", "Historical Fiction", "9780375842207", 2005));
        books.add(new Book("The Road", "Cormac McCarthy", "Post-Apocalyptic", "9780307387899", 2006));
        books.add(new Book("A Game of Thrones", "George R.R. Martin", "Fantasy", "9780553593716", 1996));
        books.add(new Book("The Shining", "Stephen King", "Horror", "9780307743657", 1977));
        books.add(new Book("Dracula", "Bram Stoker", "Horror", "9780141439846", 1897));
        books.add(new Book("Frankenstein", "Mary Shelley", "Horror", "9780141439471", 1818));
        books.add(new Book("The Little Prince", "Antoine de Saint-Exupéry", "Philosophical Fiction", "9780156012195", 1943));
        books.add(new Book("The Odyssey", "Homer", "Epic", "9780140268867", -800));
        books.add(new Book("The Iliad", "Homer", "Epic", "9780140275360", -750));
        books.add(new Book("Les Misérables", "Victor Hugo", "Historical Fiction", "9780451419439", 1862));
        books.add(new Book("Don Quixote", "Miguel de Cervantes", "Classic", "9780060934347", 1605));

        

        return books;
    }
}