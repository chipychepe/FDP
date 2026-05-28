package com.feria.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

	public static Connection conectar() {
	    Connection con = null;
	    try {
	        // 1. Forzar la carga del driver en memoria
	        Class.forName("com.mysql.cj.jdbc.Driver"); 
	        
	        // 2. Intentar la conexión
	        con = DriverManager.getConnection("jdbc:mysql://200.41.173.226:3306/feria", "proyectos", "Fatima5totc");
	        System.out.println("Conexion exitosa");
	    } catch (ClassNotFoundException e) {
	        System.out.println("❌ No se encontró el driver JDBC");
	        e.printStackTrace();
	    } catch (SQLException e) {
	        System.out.println("❌ Error de SQL: " + e.getMessage());
	        e.printStackTrace();
	    }
	    return con;
	}

}