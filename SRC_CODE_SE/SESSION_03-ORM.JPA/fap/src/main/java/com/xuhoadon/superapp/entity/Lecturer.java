package com.xuhoadon.superapp.entity;

import jakarta.persistence.*;

@Entity // em muốn map class này thành 1 table tương ứng số cột số field
@Table(name =" Lecturer") // viết lại tên table có thể khác tên class , thì dùng @table
public class Lecturer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // tự generate key là con số tự tăng
    //từ 1
    @Column(name ="Id")
    private Long id;

    @Column (name ="Name" , nullable = false , length = 50,columnDefinition = "NVARCHAR(50)")
    private String name; //nvarchar(50) not null


    @Column ( name = "Yob",  nullable =false)
    private int yob;


    @Column ( name = "Salary")
    private double salary;

    //lombok đe loại bỏ boiler-plate
    // bắt buộc phải có
    //constturor rỗng , full tham s , getter setter


    public Lecturer(String name, int yob, double salary) {
        // kh có id vì tự tăng ,, full tham so bot di bien tu tang :)
        this.name = name;
        this.yob = yob;
        this.salary = salary;
    }

    public Lecturer() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Lecturer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", yob=" + yob +
                ", salary=" + salary +
                '}';
    }
}
