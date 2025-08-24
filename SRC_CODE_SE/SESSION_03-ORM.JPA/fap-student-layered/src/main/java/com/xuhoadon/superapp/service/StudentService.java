package com.xuhoadon.superapp.service;

import com.xuhoadon.superapp.entity.Student;
import com.xuhoadon.superapp.infra.JpaUtil;
import com.xuhoadon.superapp.repository.StudentRepo;
import jakarta.persistence.EntityManager;

import java.util.List;

public class StudentService {
    //CLASS NÀY ĐỨNG GIỮA , HỨNG INFO TỪ USER/NGƯỜI DÙNG , TẠO OBJECT . ĐẨY XUỐNG // CHO REPO LO GIÚP
    //NÓ CUNG4N HỜ REPO LẤY OBJECT TỪ TABLE , ĐẨY NGƯỢC LÊN UI CHO USER XEM
    // CHẮC CHẮN NÓ PHẢI KHAI BÁO BIẾN REPO ĐỂ REPO GIÚP VÀ CHỈ CẦN 1 BIẾN
    // REPO DÙNG CHUNG CHO TẤT CẢ CÁC HÀM , DO MÌNH GỌI BÊN TRONG REPO
    //FLOW : UI ----- SERVICE --- REPO(ĐÂY) -----JPAUTIL ( ENTITY - MANAGER - VÀ FACTORY ) ----TABLE

    //.save() . findAll()...
    //CLASS NÀY PHẢI CHUẨN BỊ OBJECT ĐỂ ĐƯA XUỐNG REPO
    // TÊN HÀM CLASS NÀY ĐẶT THƯỜNG GẦN GŨI USER HƠN , DO GẦN USER HƠN DB , MÌNH LÀ SERVICE CUNG CẤP DATA CHO USER , NHẬN THẦU DATA TỪ USER
    // TÊN HÀM GƠỢI Ý :
    //createStudent() , getAllStudents() updateStudent() delteStudent()
    private StudentRepo studentRepo = new StudentRepo();


    public void createStudent(Student obj) {
        // cần repo, dùng riêng , dùng chung oke!!!
        //TODO: CHECK TRÙNG , KEY , EMAIL , VALIADATE
        studentRepo.save(obj);

    }
    public List<Student> getAllStudent() {
      return studentRepo.findAll();
    }

    public void updateStudent(Student obj) {
        studentRepo.update(obj);
    }

    public void deleteStudent(Student obj) {
        studentRepo.delete(obj);
    }

    public void deleteStudentById(String id) {
        studentRepo.delete(id);
    }

}
