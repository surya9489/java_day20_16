package employee_salary;

import java.sql.*;
import java.util.Scanner;

public class IncreaseSalary 
{
		static final String DB_URL = "jdbc:mysql://localhost:3306/employeesalary";
	    static final String USER = "root";
	    static final String PASS = "surya@9489"; 

	    public static void main(String[] args) 
	    {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Department: ");
	        String dept = sc.nextLine();

	        String updateSql = "UPDATE Employee SET salary = salary * 1.10 WHERE department = ?";

	        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
	             PreparedStatement psUpdate = conn.prepareStatement(updateSql)) 
	        {

	            psUpdate.setString(1, dept);

	            int rowsUpdated = psUpdate.executeUpdate();
	            if (rowsUpdated > 0) 
	            {
	                System.out.println("Salary increased by 10% for department: " + dept);
	            } 
	            else 
	            {
	                System.out.println("No employees found in department: " + dept);
	            }

	        }
	        catch (SQLException e) 
	        {
	            e.printStackTrace();
	        } 
	    }
}

