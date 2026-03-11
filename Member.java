import java.io.Serializable;

public class Member implements Serializable {
	private static final long serialVersionUID = 1L;
	protected String name;
    protected String email;
    protected String phone;
    protected String password;
    private String memberId;
    private int membershipEnd;
    public int today;

    public Member(String name, String email, String phone,String password,
                  String memberId, int membershipType) {
    	this.name = name;
        this.email = email;
        this.phone = phone;
        this.password=password;
        this.memberId = memberId;
        this.membershipEnd = membershipType;
    }

    public String getUsername() {
    	return name;
    }
    public String getRole() {
        return "Library Member";
    }
    public String getPassword() {
    	return password;
    }
    public String getMemberId() {
        return memberId;
    }
    public int getMembershipEnd() {
    	return membershipEnd;
    }
    public void setMembershipEnd(int day ) {
    	membershipEnd=day;
    }
    public void setToday(int t) {
    	today=t;
    }
    @Override
    public String toString() {
        return name + " | " + email + " | " + phone +
               " | " + password + " | " + memberId + " | " + (membershipEnd-today)+ " days left";
    }
}