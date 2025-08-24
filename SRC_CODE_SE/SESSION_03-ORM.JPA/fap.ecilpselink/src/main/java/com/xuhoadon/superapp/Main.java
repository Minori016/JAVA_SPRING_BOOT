package com.xuhoadon.superapp;

import com.xuhoadon.superapp.entity.Lecturer;
import com.xuhoadon.superapp.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // học thêm về JPQL : JAVA PERSISTENCE QUERY LANGUAGE
    // LÀ PHIÊN BẢN ĐỘ TỪ SQL NHƯNG DÀNH CHO THẾ GIỚI OOP , OBJECT
    // HIBERNATE CŨNG CÓ PHIÊN BẢN RIÊNG NỮA CỦA NÓ GỌI HQL
    // SQL : SELECT * FROM LECTURER
    // JPQL : FROM Lecturer
    // SELECT lec FROM Lecturer lec
    // với 1 dòng / record lấy từ table Lecturer
    // ta new nó trong RAM , new Lecturer() và gọi vùng new này là lect
    // tức là: lec = new Lecturer()
    //
    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("com.xuhoadon.eclipelink-PU"); // gửi thông số

    public static void main(String[] args) {

         //InsertStudents();   // tạo bảng , chèn data qua OOP , CODE FIRST
        //getAllStudents();   // select * from style OOP, CODE FIRST
         insertLecturers();
        //getAllLecturers();
         //searchLecturers();
        //remove();
        //findById();
        //update();

    }


    // khi làm các hành động , xóa sửa , thêm , ảnh hưởng v thay đổi hiện trạng db
    // ta phải nhét nó vào transaction để theo dõi



    public static void update() {
        EntityManager em = emf.createEntityManager();
        //tìm theo key chỉ ra 1 dong!!!!
        em.getTransaction().begin();
        Lecturer x = em.find(Lecturer.class, 5);//giá trị PK MUỐN TÌM
        Student y = em.find(Student.class, "SE3"); // ID STUDENT LÀ CHUỖI
        x.setSalary(999_99999);
        y.setGpa(9.98);
        //em.remove(x);
        //em.remove(y);


        em.getTransaction().commit(); // khóa sổ 2 hành động
        System.out.println("Update successfully!!!!!");

    }
    public static void remove() {
        EntityManager em = emf.createEntityManager();
        //tìm theo key chỉ ra 1 dong!!!!
        em.getTransaction().begin();
        Lecturer x = em.find(Lecturer.class, 1);//giá trị PK MUỐN TÌM
        Student y = em.find(Student.class, "SE193347"); // ID STUDENT LÀ CHUỖI

        em.remove(x);
        em.remove(y);
        em.getTransaction().commit(); // khóa sổ 2 hành động
        System.out.println("Delete successfully!!!!!");

    }
    //EntityManager là ông sếp quản lí các Enity ~ chính là các class có @Entity và quản lí các object tạo từ class Enity : sếp có thể thêm persit() , xóa remove() ;
    //cập nhận merge() ; tìm theo PK find() vì ta luôn có nhu cầu thao tác trên 1 dòng/row/record
    //cụ thể trong table

    //SWP admin , có màn hình quản lí user , phân loại , show table có nhieều dòng , phân trang , filter , cuối dòng có cột Actions : UPDATE , DELETE > xử lí đúng 1 dòng đang select => theo PK
    //ngoài ra có hàm createQuery() tìm lin h hoạt theo điều kiện nào đó

    public static void findById() {
        EntityManager em = emf.createEntityManager();
        //tìm theo key chỉ ra 1 dong!!!!

        Lecturer x = em.find(Lecturer.class, 1);//giá trị PK MUỐN TÌM
        Student y = em.find(Student.class, "SE193347"); // ID STUDENT LÀ CHUỖI
        System.out.println("Lecturer: " + x); // gọi thầm tên em toString;
        System.out.println("Student: " + y); // gọi thầm tên em toString;

    }

    // luôn cần có người quản lí các Entity
    // viết câu SQL theo style object, gọi là JPQL, HQL
    // khá giống SQL truyền thống nhưng là làm việc trên object (class Entity)
    // chứ không quan tâm tên cột trong table như JDBC đã học!!!

    // SQL: SELECT * FROM LECTURER
    // JPQL: FROM Lecturer
    // SELECT lec FROM Lecturer lec
    // với mỗi dòng/record lấy từ table Lecturer
    // ta new nó trong RAM, new Lecturer() và gọi vùng new này là
    // lec, tức là lec = new Lecturer()
    // và lặp lại cho toàn bộ record trong table Lecturer
    // ADD KẾT QUẢ ĐỌC TỪ TABLE VÀO KẾT QUẢ CUỐI CÙNG LỆNH SELECT Lec
    // SELECT Lec tức là lấy từng object lec được new từ từng dòng trong table Lecturer
    // QUERY ĐỘNG THAM SỐ WHERE : TRUYỀN TỪ WEB PAGE/FORM > ĐẾN ĐÂY CÓ 1 VALUE NÀO ĐÓ
    // JPQL : SELECT x FROM Lecturer x WHERE x.salary = :pSalary

    // WHERE
    // SQL : SELECT * FROM Lecturer WHERE salary = 20000000
    // JPQL: SELECT x FROM Lecturer x WHERE x.salary = 20000000 // tên field trong class
    //                         x. là biến object nhé!! không phải cột trong table
    //CÓ QUYỀN DÙNG THÊM AND,OR NHƯ SQL CHUẨN
    //CÓ QUYỀN DÙNG TOÁN TỬ LIKE SO SÁNH GẦN ĐÚNG LUÔN!
    //SQL CHUẨN : SELECT * FROM Lectuer WHERE Name LIKE '%AN%' -- Tên chứa chữ An
                                                   //LIKE 'AN%' -- TÊN BẮT ĐẦU CHỮ AN
    //PSQL: SELECT lec FROM Lecturer lec WHERE lec.name LIKE :pName
    //setParameter("pName", "%AN%").setParameter(...)

    public static void searchLecturers() {
        EntityManager em = emf.createEntityManager();

//        List<Lecturer> result = em.createQuery(
//                        "SELECT x FROM Lecturer x WHERE x.salary = :pSalary",
//                        Lecturer.class)
//                .setParameter("pSalary", 2_000_000) // tham số động
//                .getResultList();

        List<Lecturer> result = em.createQuery(
                        "SELECT x FROM Lecturer x WHERE x.yob = :pYob",
                        Lecturer.class)
                .setParameter("pYob", 1987) // tham số động
                .getResultList();

        System.out.println("The list of lecturers: " + result.size() + " record(s)");
        for (Lecturer x : result) { // toán tử với mọi - chữ A ngược trong toán học
            System.out.println(x); // gọi thầm tên em toString()
        }
        em.close();
    }

    public static void getAllLecturers() {
        EntityManager em = emf.createEntityManager();

        List<Lecturer> result = em.createQuery(
                        "SELECT x FROM Lecturer x",
                        Lecturer.class)
                .getResultList();

        // Lecturer là class và từ đó sinh ra object,
        // class Lecturer đã được map thành table Lecturer ở bên khai báo @Entity
        System.out.println("The list of lecturers: " + result.size() + " record(s)");
        for (Lecturer x : result) {
            System.out.println(x); // gọi thầm tên em toString()
        }
        em.close();
    }

    public static void insertLecturers() {
        // lôi cổ ông sếp quản lí các entity để tạo table , chèn data vào table Lecturer
        // đi làm thật, cấm create trên máy khách hàng nếu ta fix bug, update app vì toang hết data khách hàng

        Lecturer an = new Lecturer("An Nguyễn", 1990, 20_000_00);
        Lecturer binhle = new Lecturer("Binh Le", 1990, 35_000_00);
        Lecturer minhphan = new Lecturer("Minh Phan", 1987, 45_000_00);

        EntityManager em = emf.createEntityManager();

        // vì có thay đổi trên csdl (table, data) nên ta cần transaction
        // nguyên lí ACID: do all or nothing
        em.getTransaction().begin(); // bắt đầu transaction
        em.persist(an);
        em.persist(binhle);
        em.persist(minhphan);
        em.getTransaction().commit(); // hoặc cả 2 xuống DB, hoặc không ai cả
        em.close();
    }

    // spring data / spring boot
    // INSERT TẠO MỚI SINH VIÊN
    public static void InsertStudents() {
        EntityManager em = emf.createEntityManager();

        // chuẩn bị data Student - object nhen -- OOP
        Student an = new Student("SE193347", "LƯƠNG HOÀNG AN", 2004, 8.6);
        Student binh = new Student("SE2", "LƯƠNG  BÌNH", 2004, 8.56);
        Student sang = new Student("SE3", "Ngao Sang Sang", 2004, 9.78);

        // GỌI SẾP EntityManager giúp CRUD
        em.getTransaction().begin(); // bắt buộc phải có transaction khi có sự thay đổi trong DB
        em.persist(an);
        em.persist(binh);
        em.persist(sang);
        em.getTransaction().commit(); // hoặc cả 3 xuống DB, hoặc không ai cả
        em.close(); // sa thải ông sếp vì đã xong
    }

    // SELECT * ĐỂ LẤY HẾT DATA
    public static void getAllStudents() {
        EntityManager em = emf.createEntityManager();

        List<Student> result = em.createQuery("SELECT s FROM Student s", Student.class)
                .getResultList(); // hậu trường là SELECT * FROM STUDENT SQL truyền thống

        System.out.println("The list of students is:");
        for (Student x : result) {
            System.out.println(x); // gọi thầm tên em toString() của Student
        }

        em.close();

    }

}
