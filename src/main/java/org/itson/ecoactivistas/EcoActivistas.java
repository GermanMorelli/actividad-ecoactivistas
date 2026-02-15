/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.itson.ecoactivistas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author LABORATORIOS
 */
public class EcoActivistas {

    public static final String URL = "";
    public static final String USER = "";
    public static final String PASS = "";
    
    public static Connection getConexion() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASS);
    }
    
    public static void main(String[] args) {
        
    }
}
