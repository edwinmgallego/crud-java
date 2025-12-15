package org.example;

import java.sql.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Connection myConn = null;
        //Statement myStamt = null;
        PreparedStatement  myStamt = null;
        ResultSet myRes = null;
        try{
           // myConn = DriverManager.getConnection("jdbc:mysql//localhost:3306/project","root","");
              myConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/project", "root", "");
            System.out.println("genial ,  nos conectamos");
            String sql = "insert into employees (first_name, pa_surname) values(?,?)";

            myStamt= myConn.prepareStatement(sql);
            myStamt.setString(1, "edwin");
            myStamt.setString(2, "gallego");
           // myRes = myStamt.executeQuery("select * from employees");
            int rowsAffected = myStamt.executeUpdate();
            while(rowsAffected>0){
                System.out.println("se ha creado  un nuevo  cliente");
               // System.out.println(myRes.getString("first_name"));
            }
        } catch (SQLException e){
            e.printStackTrace();
            System.out.println("Error al conectar");



        }



    }
}