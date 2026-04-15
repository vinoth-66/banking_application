package com.bank.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseSetup {
	
public static Connection getConnection(){
		
		Connection con = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankdb", "root", "root");
			
		} catch (ClassNotFoundException | SQLException e) {
			 
			System.out.println(e.getMessage());
		}
		
		return con;
		
	}

}
