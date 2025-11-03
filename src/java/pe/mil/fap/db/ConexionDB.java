/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.mil.fap.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author dukz
 */
public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/dbanimal?useSSL=false&serverTimezone=UTC";
    private static final String USER = "uanimal";
    private static final String PASSWORD = "123456";

    public Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    /*
    public static void main(String[] args) {
        try {
            ConexionDB conexionDB = new ConexionDB();
            Connection conn = conexionDB.getConnection();
            if (conn != null) {
                System.out.println("Conectado a [" + URL + "]");
                conn.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    */
}
