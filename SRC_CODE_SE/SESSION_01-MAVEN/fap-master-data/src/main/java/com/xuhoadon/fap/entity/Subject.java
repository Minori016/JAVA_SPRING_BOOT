package com.xuhoadon.fap.entity;

//class này dùng để lưu thong tin các môn học
public class Subject {
    private String code; // mã môn SWT30,HSF302
    private String name; // tên môn học
    private int credit; // số tín chỉ
    private double hours; //số giờ học

    // khi chơi với table , class này sẽ map thành cấu trúc table
    // - new subject("swt301" , "sofware testing", 3 , 45);
    // tương ướng với từng dòng trong table~ insert into
    // class ------------- TABLE SUBJECT (ĐẾN TỪ ERD)

    // NEW  SUBJECT(...) --------------INSERT INTO SUBJECT VALUES.....

    // BẮT BUỘC CLASS PHẢI CÓ NHỮNG THỨ SAU KHI CHƠI VỚI CSDL
    //--CONSTRUCTOR RỖNG (EMPTY CONSTUCTOR - CTOR KHÔNG THAM SỐ , KHÔNG CÂU LỆNH )
    // - CTOR FULL THAM SỐ ( ĐỔ TOÀN BỘ INFO VÀO TRONG OBJECT)
    //GETTER() SETTER()


    //--TOSTRING()


    // PHẢI CHUỘT , GENERATE => CHỌN MỤC TƯƠN ỨNG
    //TOÀN BỘ ĐOẠN CODE NÀY RẤT QUAN TRỌNG VÌ GIÚP TA TẠO RA OBJECT
    //1 CÁCH LINH HOẠT ( TẠO - NEW , CHỈNH SỬA , SET . HỎI INFO - GET , SHOW INFO- TOSTRING)
    // NHƯNG NHÀM CHÁN , KHÔNG THÈM TƯ DUY GÌ THÊM
    // ĐOẠN CODE NHÀM CHÁN , NHỮNG VẪN PHẢI LÀM , KHÔNG THỂ THIẾU => GỌI LÀ BOILER PLATE!!!


    public Subject(String code, String name, int credit, double hours) {
        this.code = code;
        this.name = name;
        this.credit = credit;
        this.hours = hours;
    }

    public Subject() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    @Override
    public String toString() {
        return "Subject{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", credit=" + credit +
                ", hours=" + hours +
                '}';
    }
}
