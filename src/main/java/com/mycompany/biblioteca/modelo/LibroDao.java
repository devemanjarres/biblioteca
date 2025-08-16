/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca.modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author emanjarres
 */
public class LibroDao {
    // declaracion de variables 
    private Connection conn = null;
    private PreparedStatement stmt = null;
    private ResultSet rs = null;
    
    // se crea un nuevo metodo que permita listar todos los libros registrados en la tabla libro
    public ArrayList<Libro> ListarTodosLibros(){
        ArrayList <Libro> lb = new ArrayList<>();
        try
        {
         conn = ConexionDao.ObtenerConexion();
         String sql ="SELECT * FROM libro";
         stmt = conn.prepareStatement(sql);
         rs = stmt.executeQuery();
         // usamos ciclo
         while(rs.next()){
             Libro libro = new Libro();
             libro.setId(rs.getInt("id_libro"));
             libro.setTitulo(rs.getString("titulo"));
             libro.setTitulo(rs.getString("autor"));
             libro.setPrecio(rs.getFloat("precio"));
             lb.add(libro);
         }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            try{
                if(conn !=null){
                    conn.close();
                }
                if(rs !=null){
                    rs.close();
                }
                if(stmt !=null){
                    stmt.close();
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        }
        return lb;
    }
}
