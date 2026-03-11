import java.io.Serializable;

public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    private String title, author, genre, isbn;
    public String borrowingMember="",requestingMember="";
    private int year;
    private boolean available,onRequest;
    public int expiryDate=-1;
    public int today;

    public Book(String title, String author, String genre,
                String isbn, int year) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isbn = isbn;
        this.year = year;
        this.available = true;
        this.onRequest=false;
    }

    public boolean isAvailable() {
        return available;
    }
    public boolean onRequest() {
    	return onRequest;
    }
    public int getExpiryDate() {
    	return expiryDate;
    }
    public void requested(String memberId) {
    	if(memberId!=borrowingMember) {
    	requestingMember=memberId;
    	onRequest=true;
    	}
    	
    }

    public void issue(String memberId) {
    	borrowingMember=memberId;
        available = false;
    }

    public void returned() {
        if(requestingMember=="") {
        	available = true;
        	borrowingMember="";
        	expiryDate=-1;
        }else {
        	onRequest=false;
        	borrowingMember=requestingMember;
        	requestingMember="";
        	expiryDate=today+7;
        }
    }
    public void setExpiryDate(int day) {
    	expiryDate=day;
    }
    public void setToday(int t) {
    	today=t;
    }

    @Override
    public String toString() {
        return title + " | " + author + " | " + genre +
               " | " + year + " | " +
               (available ? "Available" : "Issued to "+borrowingMember)+(onRequest ? "--Requested from "+requestingMember: "") + "| " + ((expiryDate-today)>-1 ? (expiryDate-today)+" days left" : "");
    }
}
