package com.xuhoadon.superapp.repository;

import com.xuhoadon.superapp.entity.Student;
import com.xuhoadon.superapp.infra.JpaUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class StudentRepo {

    //CLASS NÀY CHỨA CÁC HÀM CRUD TRỰC TIẾP TABLE STUDENT - REPO : NHÀ KHO DỮ LIỆU
    // MUỐN CRUD TABLE THÌ PHẢI NHỜ VẢ ÔNG ENTITY-MANAGER DC CUNG CẤP TỪ JPA Từ Jpa
    //FLOW : UI ----- SERVICE --- REPO(ĐÂY) -----JPAUTIL ( ENTITY - MANAGER - VÀ FACTORY ) ----TABLE


    //CÁC HÀM CRUD Ở ĐÂY THƯỜNG ĐẶT TÊN NGẮN GỌN , HƯỚNG HÀNH ĐỘNG GIỐNG NHƯ LỆNH SQL CHUẨN (INSERT,UPDATE , DELETE )
    // TÊN HÀM GỌI Ý : save() , update()  delete() rmove() find() findAll() findById()
    //tùy hàm , nhưng nếu có thay đổi trong table ( insert , update , delete ) thì
    //hàm sẽ nhận vào object(insert , update( hoặc key (delte) delete đưa object vẫn dc vì vào trong object
    // get FIELD KEY ĐỂ XÓA
    // NHỚ DÙNG TRANSACTION THÌ THAY ĐỔI DATA TRONG TABLE ( INSERT , UPDATE , DELETE )
    //SELECT KH CẦN , VÌ KH THAY ĐỔI DATA

    //HÀM INSERT XUỐNG TABLE
    public void save(Student obj) {
        //Gọi EntityManager nhờ giúp , kèm trasaction !!!! - có thay đổi data
        EntityManager em = JpaUtil.getEntityManager(); //đoạn lệnh trôi nổi static {}
        //chạy duy nhất 1 lần , khởi động heavyconnection!!!!!!
        em.getTransaction().begin();
        em.persist(obj);
        em.getTransaction().commit();
        //trycatch khi save bị  lỗi -- từ từ/
        em.close(); // giám đốc đã xong viếc


    }
    //HÀM LẤY TẤT CẢ SINH VIÊN - JPQL SELECT s FROM Students s
    public List<Student> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        return em.createQuery("FROM Student", Student.class).getResultList();

    }

    //SỬA THÔNG TIN SINH VINH - CẬP NHẬP
    public void update(Student obj) {
        EntityManager em = JpaUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(obj); //merge() nghia4a là tích hợp object đưa vào trong EM
        //EM nó sẽ đổ ngang , copy ngang obj vào trong obj ứng với dòng trong table
        // nếu bạn cố tình đưa object mà key không tồn tại trong table , sẽ insert mới!!
        em.getTransaction().commit();
    }

    public void delete(Student obj) {
        EntityManager em = JpaUtil.getEntityManager();
        em.getTransaction().begin();
        em.remove(obj);
        em.getTransaction().commit();
    }

    public void delete(String id) {
        EntityManager em = JpaUtil.getEntityManager();
        em.getTransaction().begin();

        Student x = em.find(Student.class, id); // tìm ku sv có id = id đưa vào , gọi là x và remove x , remove obj giống như trên!!!
        em.remove(x);
        //viết gộp nè cu :
        //em.remove(em.find(Student.class, id));
        em.getTransaction().commit();
    }

    // to do at home : làm thêm hàm WHERE THEO CỘT NÀO ĐÓ , FINDBY ID

    public Student findById(String id) {
        EntityManager em = JpaUtil.getEntityManager();
        return em.find(Student.class, id);

    }
}
