package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;
public class JdbcDAODemo_1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StudentDAO_1 dao = new StudentDAO_1();
		
		Student_1 s2=new Student_1();
		System.out.println("Enter the Email And Password :");
		s2.email=sc.next();
		s2.password=sc.next();
		
		dao.addStudent(s2);

	}

}

class StudentDAO_1
{
	public void addStudent(Student_1 s) {
	   try
	   {
		    String query="Insert Into student values (?,?)";
		    Class.forName("com.mysql.cj.jdbc.Driver");
			 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/practice","root","Sujal@2004");
			 PreparedStatement st = con.prepareStatement(query);
			 st.setString(1, s.email);
			 st.setString(2,s.password);
			 st.executeUpdate();
	   }
	   catch(Exception ex)
	   {
		   System.out.println(ex);
	   }
	   
	}
}

class Student_1
{
	String email;
	String password;
}
