/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal;

import Conexion.CreateConnection;
import java.sql.SQLException;
//libreria para manipular datos
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;


public class ProyectoFinal {
    public static void main(String[] args)throws SQLException  {
        CreateConnection conexionPostgres = new CreateConnection ();
        Connection  con = conexionPostgres.getConection();
       // conexionPostgres.getConection();
        try {
            Statement smt = con.createStatement();
String qry  = "insert into public.cliente (nombre,apellido,limite_credito)"+
   "values ('Pedro', 'Pedrito', 1000";
             int filasInsertadas = smt.executeUpdate(qry);
             System.out.println("Total de Registros");
             smt.close();
        }   catch ( SQLException e){
            e.getMessage();

        
        
            }  
       
    }
    
}
