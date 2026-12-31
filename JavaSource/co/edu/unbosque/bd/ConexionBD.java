package co.edu.unbosque.bd;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

	public ConexionBD() {
		// TODO Auto-generated constructor stub
	}
	
	public static Connection obtenerConexion() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/proyecto", "root", System.getenv("DB_PASSWORD"));
			return con;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	}
}
