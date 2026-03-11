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

public class MemberLibraryGUI extends Application {

    private ObservableList<Book> bookModel = FXCollections.observableArrayList();
    private ListView<Book> listOfBooks = new ListView<>(bookModel);
    private ArrayList<Book> books;

    private ObservableList<Member> memberModel = FXCollections.observableArrayList();
    private ListView<Member> listOfMembers = new ListView<>(memberModel);
    private ArrayList<Member> members;

    private Member currentMember;
    private int day, fine;

    public boolean choice;

    public MemberLibraryGUI(Member m, int d) {
        day = d;
        currentMember = m;
    }

    public MemberLibraryGUI() {}

    @Override
    public void start(Stage stage) {

        stage.setTitle("Library System");
        stage.setWidth(900);
        stage.setHeight(500);

        members = MemberFileManager.loadMembers();
        members.forEach(memberModel::add);

        books = BookFileManager.loadBooks();
        books.forEach(b -> b.setToday(day));
        books.forEach(bookModel::add);

        Button requestBook = new Button("Request Book");
        Button returnBook = new Button("Return Book");

        Label membershipLabel =
                new Label("Membership days left: " + (currentMember.getMembershipEnd() - day));

        fine = fineCalculation();
        Label fineLabel = new Label("Fine to pay: " + fine);

        VBox right = new VBox(8);
        right.setPadding(new Insets(10));
        right.getChildren().addAll(
                membershipLabel,
                fineLabel,
                requestBook,
                returnBook
        );

        BorderPane root = new BorderPane();
        root.setCenter(listOfBooks);
        root.setRight(right);

        requestBook.setOnAction(e -> requestBook());
        returnBook.setOnAction(e -> returnBook());

        stage.setScene(new Scene(root));
        stage.show();
    }


    private void requestBook() {
        Book b = listOfBooks.getSelectionModel().getSelectedItem();
        if (b != null && b.isAvailable()) {
            b.issue(currentMember.getMemberId());
            b.setExpiryDate(day + 7);
            BookFileManager.saveBooks(books);
            listOfBooks.refresh();
        } else {
            Alert alert = new Alert(
                    Alert.AlertType.CONFIRMATION,
                    "Do you want to request it for later?",
                    ButtonType.YES,
                    ButtonType.NO
            );

            choice = alert.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;

            if (choice) {
                onRequest();
            }
        }
    }

    private void returnBook() {
        Book b = listOfBooks.getSelectionModel().getSelectedItem();
        if (b != null && !b.isAvailable()) {
            b.returned();
            BookFileManager.saveBooks(books);
            fine = fineCalculation();
            listOfBooks.refresh();
        }
    }

    public void onRequest() {
        Book b = listOfBooks.getSelectionModel().getSelectedItem();
        if (b != null) {
            b.requested(currentMember.getMemberId());
            BookFileManager.saveBooks(books);
            listOfBooks.refresh();
        }
    }

    private int fineCalculation() {
        int f = 0;

        for (Book b : books) {
            if (b.borrowingMember.equals(currentMember.getMemberId())) {
                if (day > b.getExpiryDate()) {
                    f += 100 * (day - b.getExpiryDate());
                }
            }
        }
        return f;
    }
}
