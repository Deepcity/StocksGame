package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

class Mysql {
    public static Connection getConn() {
        return conn;
    }

    Mysql() throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306/JavaMysql";
        String user = "root";
        String password = "4562780141";
        try {
            conn = DriverManager.getConnection(url,user,password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
//        Class.forName("com.mysql.jdbc.Driver");
    }
    static void InitTable() throws SQLException {
        conn.setAutoCommit(false);
        try{
            conn.commit();
            String sql = "create table login(" +
                    "username varchar(20) PRIMARY key ," +
                    "password varchar(20)" +
                    ");";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);

            stmt.close();
        }catch (Exception e)
        {
            conn.rollback();
        }

        try{
            conn.commit();
            String sql = "create table gamedata(" +
                    "username VARCHAR(20) PRIMARY key," +
                    "balance double," +
                    "remain double," +
                    "    FOREIGN KEY (username) REFERENCES login(username)" +
                    ")";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);

            stmt.close();
        }catch (Exception e)
        {
            conn.rollback();
        }

        try{
            conn.commit();
            String sql = "create table Asset(" +
                    "   username VARCHAR(20) PRIMARY key," +
                    "   university boolean," +
                    "   house boolean," +
                    "   car boolean," +
                    "   finalTar boolean," +
                    "   firms boolean," +
                    "   debuff boolean," +
                    "   organization  boolean," +
                    "   FOREIGN KEY (username) REFERENCES login(username)" +
                    ")";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);

            stmt.close();
        }catch(Exception e){
            conn.rollback();
        }

        try{
            conn.commit();
            String sql = "create table Source(" +
                    "username VARCHAR(20) PRIMARY key," +
                    "frombank double," +
                    "fromstock double," +
                    "fromself double," +
                    "fromasset double," +
                    "fromaomen double," +
                    "FOREIGN key (username) REFERENCES login(username)" +
                    ")";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);

            stmt.close();
        }catch(Exception e){
            conn.rollback();
        }

        try{
            conn.commit();
            String sql = "create table Setting(" +
                    "username VARCHAR(20) PRIMARY key," +
                    "gaojinrate double," +
                    "rate DOUBLE," +
                    "initF double," +
                    "FOREIGN key (username) REFERENCES login(username)" +
                    ")";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);

            stmt.close();
        }catch(Exception e){
            conn.rollback();
        }
    }
    private static Connection conn;

}
