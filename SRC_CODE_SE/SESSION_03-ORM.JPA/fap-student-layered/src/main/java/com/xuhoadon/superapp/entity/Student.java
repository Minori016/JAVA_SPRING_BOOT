package com.xuhoadon.superapp.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name ="Student") // nếu muốn đặt tên table khác tên class
public class Student {
    @Id
    @Column(name ="Id", columnDefinition = "CHAR(8)") // VARCHAR(255)
    private String id; // key tự tăng thì là Long id

    @Column(name ="Name", columnDefinition = "NVARCHAR(50)", length = 50,nullable = false)
    private String name;

    @Column(name ="Yob",columnDefinition = "CHAR(8)", nullable = false)
    private String yob;

    @Column(name ="Gpa", columnDefinition = "CHAR(8)")

    private  double gpa;


    public Student() {
    }

    public Student(String id, String name, String yob, double gpa) {
        this.id = id;
        this.name = name;
        this.yob = yob;
        this.gpa = gpa;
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

    public String getYob() {
        return yob;
    }

    public void setYob(String yob) {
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
                ", yob='" + yob + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}

//constructor rỗng, full tham số. nếu key tự tăng thì key kh dc đưa vào constructor

//get()/set()/toString()


