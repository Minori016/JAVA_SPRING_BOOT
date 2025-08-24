package com.xuhoadon.superapp.entity;
//Class này sẽ ánh xạ/ biến đổi tương đương , map thành table tương ứng
 import jakarta.persistence.*; // vi cung thu vien nen co the * de thay thế cho 4 dòng dưới
 //import org.hibernate.annotations.Nationalized;
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;

@Entity
@Table(name ="Student") // nếu kh có khai báo này thì mapping lấy tên class thành tên table
public class Student {

    @Id
    @Column (name ="Id",columnDefinition = "CHAR(8)") // nếu kh có khai báo này , thì mặc định lấy tên filed làm tên cột
    private String id; //camelCase , id tự nhập ( id tự tăng tính sau)
    //@Nationalized // thiếu khai báo này thì STRING => VARCHAR
    // KH LƯU TIẾNG VIỆT DC ĐÂU , ĐỂ STRING > NVARCHAR THÌ CẦN THÊM KHAI BÁO @NATIONALIZE
    // NẾU 0 LÀM THÌ TIẾNG VIỆT RA DẤU ? THAY THẾ CHO DẤU '\~
    //ta dùng @nationalized của hibernate sẽ mất i tiính khả chuyển khi code này sẽ kh chơi dc với nhà thầu khác ECLIPELINK...

    //độ varchar mà chơi nhiều nhà cung cấp ORM/JPA QUA COLUMNDEFINITION NHƯ Ở TRÊN
    @Column (name ="Name" , nullable = false , length = 50,columnDefinition = "NVARCHAR(50)")
    private String name;

    @Column (name ="Yob",nullable = false)
    private int yob;

    @Column (name ="Gpa")
    private double gpa;

    // bắt buộc phải có constructor rỗng và constructor full tham số
    //Get/SET/TOSTRING()
    //BOILER-PLATE , LOMBOK
    //THEM DEPENDENCY LOMBOK SAU...


    public Student(String id, String name, int yob, double gpa) {
        this.id = id;
        this.name = name;
        this.yob = yob;
        this.gpa = gpa;
    }

    public Student() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYob() {
        return yob;
    }

    public void setYob(int yob) {
        this.yob = yob;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", yob=" + yob +
                ", gpa=" + gpa +
                '}';
    }
}
