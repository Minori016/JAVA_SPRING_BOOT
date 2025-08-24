package com.xuhoadon.fap;

//import com.xuhoadon.fap.entity.Student;
//import com.xuhoadon.fap.entity.Subject;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.xuhoadon.fap.entity.*; // ở cùng thư mục thì dùng .sao cho nó lẹ ní!!!!!

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws JsonProcessingException {

        Subject swt = new Subject("SWT301","SOFTWARE TESTING",3,45);
        Subject hsf = new Subject("HSF302","HIBERNATE & SPRING FRAMEWORK",3,45);
        //SHOW INFO 2 MÔN
        System.out.println("SWT INFO:"+swt.toString());
        System.out.println("HSF INFO:"+hsf); // gọi thầm tên em toString();

        // tạo mới HỒ SƠ SINH VIÊN


        Student binh = new Student("SE000001","Nguyễn Văn An",2004,8.5);
        Student an = new Student("SE193347","LƯƠNG HOÀNG AN",2005,9);
        //SHOW INFO 2 BẠN SV
        System.out.println("An:"+an.toString());
        System.out.println("Binh"+binh);

        //be gửi fe , tao sever móc từ db lên cho mày chuỗi json nè
        //chơi với json , từ object thành json và ngược lại

        //CẦN TẠO OBJECT QUẢN LÍ JSON TỪ THƯ VIỆN JACKSON
        ObjectMapper mapper = new ObjectMapper(); // từ dependency cua jackson

        String anJson = mapper.writeValueAsString(an);
        System.out.println("LẦN ĐẦU TIÊN CHUYỆN ẤY , JSON TỪ OBJECT MÀ RA :"+anJson);


        // từ json thành object , giả bộ fe gửi be,tao có form nhập user submit info , tao gửi mày be json , mày lo thành object đi , để xuống db
        String cuongJson = """
                {"id":"SE3","name":"CƯƠỜNG VÕ","yob":2008,"gpa":8.8}"""; // phải thêm 1 dấu nháy đôi vì nếu kh sẽ bị chèn kí tự lạ

        //JDK 15 , RAWSTRING CÓ SAO LƯU VẬY , CÓ KÍ TỰ ĐẶC BIỆT , GIỮ NGUYÊN THÌ THÊM BẰNG DẤU NHÁY BA VÀO

        //student cuong = new student(..) // ai chơi kì vậy
        Student cuong = mapper.readValue(cuongJson,Student.class);
                                                //đưa chuỗi conver thành object thuộc class nào???
        System.out.println("CƯỜNG TỪ JSON MÀ RA :"+cuong.toString());
    }


}

//JSON : JavaScript Object Notation
//Kĩ thuật biểu diễn thông tin của 1 object theo cú pháp ngôn ngữ JavaScript

//C# , JAVA : OBJECT CÓ DẠNG NHƯ SAU
// Subject swt = new Subject("SWT301","SOFTWARE TESTING",3,45);
//Student binh = new Student("SE000001","Nguyễn Văn An",2004,8.5);
//CODE TRÊN LÀ 1 MÔN HỌC CỤ THỂ , 1 SV CỤ THỂ , NHƯNG NHÌN TEXT KHÔNG DỄ HIỂU , KH TỰ MÔ TẢ
//--SELF EXPLAINATION
// KHÓ HIỂU CON SỐ 3,45 , 8.6 NGHĨA LÀ GÌ , ĐOÁN THÔI

//JAVASCRIPT THÌ MORE SELF EXPLAINATION , NHÌN EM , HIỂU EM LIỀN
//{"code":"SWT301","name":"sofware testing","credits":3,"hours":45}
//{"id" :"se1" , "name":"an nguyen","yob":2004,"gpa" : 8.6}

// trở thành chuẩn truyền THÔNG TIN , NHIÊU ĐÂY ĐÃ TỰ HIỂU , KH CẦN GIẢI THÍCH THÊM
// ĐẶC BIỆT DC ƯA THÍCH TRONG WEB API
// TRONG MÔ HÌNH LÀM WEB APP 2 CỤC FE VÀ BE
//FRONT-END -----JSON------BACK-END
//              AXIOS (REACt)

//TRONG CODE THÌ TOÀN OBJECT
//RA NGOÀI TRÊN MẠNG THÌ LÀ JSON , HTTP THÌ LÀ JSON
//CẦN 1 THƯ VIỆN ĐỂ GIÚP CONVERT QUA LẠI GIỮA JSON-OBJECT
//JACKSON , GSON XUẤT HIỆN