import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class AdminLibraryGUI extends Application {

    private ObservableList<Book> bookModel = FXCollections.observableArrayList();
    private ListView<Book> listOfBooks = new ListView<>(bookModel);
    private ArrayList<Book> books;

    private ObservableList<Member> memberModel = FXCollections.observableArrayList();
    private ListView<Member> listOfMembers = new ListView<>(memberModel);
    private ArrayList<Member> members;

    private int day;


    public AdminLibraryGUI(int d) {
        day = d;
    }

    public AdminLibraryGUI() {}

    @Override
    public void start(Stage stage) {

        stage.setTitle("Library System");
        stage.setWidth(900);
        stage.setHeight(500);

        books = BookFileManager.loadBooks();
        books.forEach(bookModel::add);

        members = MemberFileManager.loadMembers();
        members.forEach(x -> x.setToday(day));
        members.forEach(memberModel::add);

        Button add = new Button("Add Book");
        Button remove = new Button("Remove Book");
        Button memberAdd = new Button("Add Member");
        Button memberRemove = new Button("Remove Member");
        Button prolongation = new Button("Membership prolongation");
       

        VBox right = new VBox(8);
        right.setPadding(new Insets(10));
        right.getChildren().addAll(
                add, remove, memberAdd, memberRemove, prolongation
        );

        BorderPane root = new BorderPane();
        root.setCenter(listOfBooks);
        root.setLeft(listOfMembers);
        root.setRight(right);

        add.setOnAction(e -> addBook());
        remove.setOnAction(e -> removeBook());
        memberAdd.setOnAction(e -> addMember());
        memberRemove.setOnAction(e -> removeMember());
        prolongation.setOnAction(e -> prolongation());
  

        stage.setScene(new Scene(root));
        stage.show();
    }



    private void addBook() {
        try {
            String title = showInput("Title:");
            String author = showInput("Author:");
            String genre = showInput("Genre:");
            String isbn = showInput("ISBN:");
            int year = Integer.parseInt(showInput("Year:"));

            Book b = new Book(title, author, genre, isbn, year);
            books.add(b);
            bookModel.add(b);
            BookFileManager.saveBooks(books);

        } catch (Exception e) {
            showError("Invalid input");
        }
    }

    private void removeBook() {
        Book b = listOfBooks.getSelectionModel().getSelectedItem();
        if (b != null) {
            books.remove(b);
            bookModel.remove(b);
            BookFileManager.saveBooks(books);
        }
    }

    private void addMember() {
        try {
            String name = showInput("Name:");
            String email = showInput("Email:");
            String phone = showInput("Phone:");
            String password = showInput("Password:");
            String memberId = showInput("MemberId:");
            int membershipEnd = Integer.parseInt(showInput("Membership End:"));

            Member m = new Member(name, email, phone, password, memberId, membershipEnd);
            members.add(m);
            memberModel.add(m);
            MemberFileManager.saveMember(members);

        } catch (Exception e) {
            showError("Invalid input");
        }
    }

    private void removeMember() {
        Member m = listOfMembers.getSelectionModel().getSelectedItem();
        if (m != null) {
            members.remove(m);
            memberModel.remove(m);
            MemberFileManager.saveMember(members);
        }
    }

    private void prolongation() {
        Member m = listOfMembers.getSelectionModel().getSelectedItem();
        if (m != null) {
            try {
                int addDays = Integer.parseInt(showInput("Set new Date"));
                m.setMembershipEnd(addDays);
                MemberFileManager.saveMember(members);
                listOfMembers.refresh();
            } catch (Exception e) {
                showError("Invalid input");
            }
        }
    }


    private String showInput(String text) {
        TextInputDialog d = new TextInputDialog();
        d.setHeaderText(text);
        return d.showAndWait().orElseThrow();
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.showAndWait();
    }
}
