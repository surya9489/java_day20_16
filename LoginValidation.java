package validate_login_credentials;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class LoginValidation 
{
	static final String DB_URL = "jdbc:mysql://localhost:3306/studentlogin";
	static final String USER = "root";
	static final String PASS = "surya@9489";
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a UserName: ");
		String UserName = sc.nextLine();
		
		System.out.println("Enter a UserPassword: ");
		String UserPassword = sc.nextLine();
		
		String sql = "SELECT * FROM Studentlogin WHERE UserName=? AND UserPassword=?";
		
		try(
				Connection conn = DriverManager.getConnection(DB_URL,USER,PASS);
				PreparedStatement ps=conn.prepareStatement(sql);
			)
		{
			ps.setString(1, UserName);
			ps.setString(2, UserPassword);
			
			ResultSet rs = ps.executeQuery();
					
					
			if(rs.next())
			{
				System.out.println("Login successfully...");
			}
			else
			{
				System.out.println("Invalid UserName or UserPassword");
			}
		}
		catch(SQLException e)
		{
			 e.printStackTrace();
			 System.out.println(e);
		}
		
	}
}
