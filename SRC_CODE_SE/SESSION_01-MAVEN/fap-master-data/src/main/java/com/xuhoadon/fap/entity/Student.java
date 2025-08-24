package com.xuhoadon.fap.entity;

import lombok.*;
@AllArgsConstructor
@NoArgsConstructor

@Data
/// thay bằng @data là đủ!!!!
public class Student {
    private String id; // mã sinh viên
    private String name; // tên /
    private int yob; // năm sinh
    private double gpa;// điểm trung bình

    // đoạn code boiler plate nhàm chán : 2 ctor , get/set , toString
    //TA KHONG THÈM LÀM THEO CÁCH TRUYỀN , NHỮNG VẪN PHẢI LÀM THEO CÁCH NÀO ĐÓ > TA DÙNG THÊM 1 THƯ VIỆN TRÊN MẠNG GIÚP TA GENERATE ĐÁM NÀY 1 CÁCH TỰ ĐỘNG => LOMBOK DEPENDENCY
    // ĐỒ CHÙA KH PHẢI CHÍNH HÃNG , KHÔNG PHẢI CHÍNH HÃNG JDK
    //C# THÌ CÓ HÀNG CHÍNH HÃNG => GỌI LÀ KĨ THUẬT PROPERTY CÓ SẴN TRONG .NET SDK
    // TA ĐI TẢI THƯ VIỆN LOMBOK QUA FILE POM.XML
    // TỰ DC ADD VÀO PROJECT , TA CHỈ VIỆC XÀI CÁC CLASS CÓ TRONG THƯ VIỆN TẢI VỀ!!
    //LÊN KHO TỔNG MVNRESPOSITORY.COM => TÌM THƯ VIỆN , TÌM HỒ SƠ , ADD VÀO POM.XML => CLICK CTRL - SHIFT - 0 ĐỂ TẢI VÀ ADD

    // ĐI THI PE , XIN KHẢO THÍ , GIÁM KHẢO CHO MÌNH VÀO INTERNET ĐỂ ĐỒNG BỘ THƯ VIỆN VỀ MÁY - BẮT BUỘC!!!!

}
