package com.xuhoadon.superapp;

import com.xuhoadon.superapp.entity.Student;
import com.xuhoadon.superapp.service.StudentService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //FLOW : UI(ĐÂY) ----- SERVICE --- REPO-----JPAUTIL ( ENTITY - MANAGER - VÀ FACTORY ) ----TABLE
        StudentService studentService = new StudentService();

        //1. TẠO MỚI HỒ SƠ SINH VIÊN
//        Student an = new Student("SE193347", "LƯƠNG HOÀNG AN", "2005", 9.5);
//        studentService.createStudent(an);
//        Student binhle = new Student("SE3", "BÌNH LÊ ", "2005",8.9);
//        studentService.createStudent(binhle);



        //2. SHOWALL
        System.out.println("THE LIST STUDENT");

        studentService.getAllStudent().forEach( x ->
                    System.out.println(x) // gọi thầm tên em toString();
        );


        //3.UPDATE 1 HỒ SƠ SINH VIÊN
//         Student an = new Student("SE193347", "LƯƠNG TOÀN AN", "2005", 15);
//         studentService.updateStudent(an);
//        System.out.println("THE LIST STUDENTS AFTER UPDATE");
//        studentService.getAllStudent().forEach(x -> System.out.println(x));

        //4. REMOVE SINH VIÊN
        studentService.deleteStudentById("SE193347");
        System.out.println("THE LIST STUDENT AFTER DELETE");
        studentService.getAllStudent().forEach(x -> System.out.println(x));
        }

}