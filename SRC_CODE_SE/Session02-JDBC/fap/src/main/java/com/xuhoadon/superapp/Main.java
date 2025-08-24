package com.xuhoadon.superapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    // TA SẼ XÀI CÁC CLASS DC CUNG CAP BOI JDK CO TRONG THƯ VIỆN JDBC
        //JDBC NÀY SẼ TỰ ĐỘNG MÓC VỚI SQL SEVER JDBC DRIVER
        //CỦA HÃNG MS GIÚP ĐIỀU KHIỂN GÃ VÔ DIỆN SQL SEVER HẬU TRƯỜNG
        // TƯƠNG TỰ CHO MYSQL , TA CŨNG CẦN THÊM DRIVER
        Connection conn = null;
        try {

            String dbURL = "jdbc:sqlserver://localhost:1433;databaseName=HSF302;encrypt=true;trustServerCertificate=true";
            String user = "sa";
            String pass = "010605anGA@";
            //Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver"); ( JDBC HIỆN NAY TỰ ĐỘNG ĐI TÌM GIÚP RỒI KH CẦN MAPPING THỦ CÔNG NHƯ V NỮA , HOAC858 SQLSEVER DRIVER THÔNG QUA DẤU HIỆU URL Ở TRÊN)
            conn = DriverManager.getConnection(dbURL, user, pass);
           System.out.println("Connect to DB successfully");
           // KẾT NỐI THÀNH CÔNG THẰNG VÔ DIỆN - SEVER HẬU TRƯỜNG TH2I BẮT ĐẦU MÓC NỐI VỚI TABLE THÔNG QUA SQL

            //TẠO CLASS PREPAREDSTATEMENT DÙNG QUẢN LÍ CÂU SQL (WHERE , THAM SỐ )
            PreparedStatement stm = conn.prepareStatement("SELECT * FROM Subject");
            ResultSet rs = stm.executeQuery(); // thực thi câu SQL và trả về ResultSet
            //giống ArrayList; chứa nhều dòng/record , mỗi dòng là info của môn học
            //CODE|NAME|DECS|CREDITS|STUDYHOURS
            //Chơi JDBC PHẢI NHỚ TÊN CỘT!!!!MANG HƠI HƯỚNG DB FIRST , DB ORIENTED

            //VÒNG LẶP LẤY CÁC DÒNG , MỖI DÒNG CHỦ ĐỘNG NHỚ TÊN CỘT TABLE , LẤY CỘT
            //NHƯỢC ĐIỂM CỦA JDBC THUẦN
            while (rs.next()) {
                String code = rs.getString("Code"); // tên cột là gì , data type của tên cột là gì, phải nhớ ms lấy dc T.T
                String name = rs.getString("Name");
                int credits = rs.getInt("Credits");
                int hours = rs.getInt("StudyHours");
                //iN THEO KIỂU GHÉP
                //System.out.println(code + "| " + name + "| " + credits + " |" + hours);
                //in gióng lề
                System.out.printf("|%10s|%40s|%2d|%4d|\n",code,name,credits,hours);

            }
            conn.close();


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}