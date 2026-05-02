package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcDAODemo {

	public static void main(String[] args) {
		
		    StudentDAO dao = new StudentDAO();
             Student s1 = dao.getPassword("manesujal@gmail.com");
             System.out.println(s1.password);
	}

}

class StudentDAO
{
	 public Student getPassword(String email) 
	 {
		 try {
		 String query="SELECT Password FROM student WHERE Email='"+email+"'";
		 Student s = new Student();
		 s.email=email;
		 Class.forName("com.mysql.cj.jdbc.Driver");
		 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/practice","root","Sujal@2004");
		 Statement st = con.createStatement();
		 ResultSet rs = st.executeQuery(query);
		 rs.next();
		 String password=rs.getString("Password");
		 s.password=password;
		 return s;
		 }
		 catch (Exception ex) {
			System.out.println(ex);
		}
		 return null;
	 }
}

class Student
{
	String email;
	String password;
}