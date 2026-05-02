package jdbc;
import java.sql.*;


/*
 * 1. Import Package   --> java.sql
 * 2. Load and Register Driver  --> com.mysql.jdbc.Driver
 * 3. Create Connection 
 * 4. Create a statement
 * 5. Execute the Query
 * 6. Process the result
 * 7. close
 * 
 */

public class Demo_1 {

	public static void main(String[] args) throws Exception {
		
		String url = "jdbc:mysql://localhost:3306/data";
		String psw="Sujal@2004";
		String usname="root";
		String qury="SELECT * FROM student ";
	    Class.forName("com.mysql.cj.jdbc.Driver");
	    Connection con = DriverManager.getConnection(url,usname,psw);
        Statement st = con.createStatement();
        ResultSet rs= st.executeQuery(qury);
        
       while( rs.next()) {
        String userData= rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3);
        System.out.println(userData);
       }
        st.close();
        con.close();
	}

}
