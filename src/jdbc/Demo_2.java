package jdbc;
import java.sql.*;
import java.util.Scanner;
/*
 * 1.import package
 * 2.Load and Register Driver
 * 3.Create Connection
 * 4.Create a Statement
 * 5.Execute the Query
 * 6.process the result
 * 7.close
 */
public class Demo_2  {
	
	public static void Database(Connection con) throws Exception
	{
		String query="SELECT * FROM student";
		Statement st = con.createStatement();
		ResultSet rs=st.executeQuery(query);
		
		while(rs.next())
		{
			String data=rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3);
			System.out.println(data);
		}
		st.close();
		rs.close();
	}

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		
		String url = "jdbc:mysql://localhost:3306/data";
		String usname="root";
		String pass="Sujal@2004";
		System.out.println("Enter Roll number, name, marks, grade,city :");
		int rollno=sc.nextInt();
		String name=sc.next();
		int marks=sc.nextInt();
		String grade=sc.next();
		String city=sc.next();
		String query="INSERT INTO student VALUES (?,?,?,?,?)";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection(url, usname, pass);
		PreparedStatement st = con.prepareStatement(query);
		st.setInt(1,rollno);
		st.setString(2, name);
		st.setInt(3,marks);
		st.setString(4, grade);
		st.setString(5, city);
		
		int Count= st.executeUpdate();  //DML
		
		System.out.println(Count+"Rows affected\n");
		
		System.out.println("Oerall Records:");
		st.close();
		
		Database(con);
		con.close();

	}

}
