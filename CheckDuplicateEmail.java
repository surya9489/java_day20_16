package check_duplicate_email;

import java.sql.*;
import java.util.Scanner;

public class CheckDuplicateEmail 
{

	    static final String DB_URL = "jdbc:mysql://localhost:3306/studentemail";
	    static final String USER = "root";
	    static final String PASS = "surya@9489";

	    public static void main(String[] args) 
	    {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter Name: ");
	        String name = sc.nextLine();

	        System.out.println("Enter Email: ");
	        String email = sc.nextLine();

	        String checkSql = "SELECT * FROM StudentEmail WHERE UserEmail = ?";
	        String insertSql = "INSERT INTO StudentEmail (UserName, UserEmail) VALUES (?, ?)";

	        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) 
	        {

	        	String check = "SELECT COUNT(*) FROM StudentEmail WHERE UserEmail = ?";
	        	PreparedStatement pscheck = conn.prepareStatement(check);
	        	
	        	pscheck.setString(1, email);
	        	ResultSet rs = pscheck.executeQuery();
	        	rs.next();
	        	int count = rs.getInt(1);

	        	if (count > 0) 
	        	{
	        	    System.out.println("Email already exists!");
	        	} 
	        	else 
	        	{
	        	    String insert = "INSERT INTO StudentEmail (UserName, UserEmail) VALUES(?, ?)";
	        	    PreparedStatement psInsert = conn.prepareStatement(insert);
	        	    
	        	    psInsert.setString(1, name);
	        	    psInsert.setString(2, email);
	        	    psInsert.executeUpdate();
	        	    System.out.println("User inserted successfully!");
	        	}


	        } 
	        catch (SQLException e) 
	        {
	            e.printStackTrace();
	        } 
	  }
	    
}


