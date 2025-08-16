/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca.modelo;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author emanjarres
 */
public class ConexionDao {
      // Declaramos variables para la conexion con la base de datos;
    public static final String url="jdbc:mysql://localhost:3306/libreria";
    public static final String username ="root";
    public static final String pass="Sena2025..";
    
    // creamos una función para conectarnos a la base de datos
    
    public static Connection ObtenerConexion(){
          Connection conn = null;
            try {
                  Class.forName("com.mysql.cj.jdbc.Driver");
                  conn = DriverManager.getConnection(url,username,pass);
              } catch (Exception e) {
                  System.out.println("Error: " + e.getMessage());
              }

              return conn;
    }
   /* public static void main(String[] args){
        try{
            Connection conn = ConexionDao.ObtenerConexion();
            if(conn !=null){
                System.out.println("Conexion a la base de datos es exitosa");
            }else{
                System.out.println("No se pudo establecer la conexion a la base de datos");
            }
            
        }catch(Exception e){
            System.out.println("Error" + e.getMessage());
        }
    }
*/
}
