import java.io.*;
import java.util.ArrayList;

public class MemberFileManager {
	 private static final String membersFile = "members.dat";
	 
	 public static void saveMember(ArrayList<Member> members) {
		try (ObjectOutputStream out =
				 new ObjectOutputStream(new FileOutputStream(membersFile))) {
			 out.writeObject(members);
		 } catch (IOException e) {
			 e.printStackTrace();
		 }
	 }
	    
	
	 public static ArrayList<Member> loadMembers() {
		 File file = new File(membersFile);

	        if (!file.exists()) {
	        	
	            ArrayList<Member> members = new ArrayList<Member>();
	            saveMember(members);
	            return members;
	        }
		 
		 
		 try (ObjectInputStream i =
				 new ObjectInputStream(new FileInputStream(membersFile))) {
			 return (ArrayList<Member>) i.readObject();
		 } catch (Exception e) {
			 e.printStackTrace();
			 return new ArrayList<>();
		 }
	 }

	 public static Member authenticate(String username, String password) {
		 
		 for (Member m : loadMembers()) {
			 if (m.getUsername().equals(username)
					 && m.getPassword().equals(password)) {
				 return m;
			 }
		 }
		 return null;
	 }
	  
	 }
