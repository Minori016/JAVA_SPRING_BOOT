package com.xuhoadon.superapp.infra;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {


    //CLASS NÀY CHỊU TRÁCH NHIỆM KẾT NỐI CSDL THÔNG QUA ĐỐI TƯỢNG ENITYT-MANAGER-FACTORY , HAO RAM , TỐN THỜI GIAN ,performance,TAẠO KẾT NỐI VỚI SQL SEVER/MYSQL => HEAVYCLASS
    // nó nên dc KHỞI TẠO SỚM , 1 LẦN , 1 INSTANCE , 1 VÙNG RAM, 1OBJECT, SINGLETON
    //CHƯA KỂ MỖI LẦN DC TẠO RA , CÓ KHI NÓ SẼ TẠO MỚI TABLE LUÔN (OPTION CREATE) HOẶC NÓ SCAN LẠI CẤU TRÚC TABLE COI CÓ THAY ĐỔI GÌ KHÔNG ĐỂ CẬP NHẬT ( OPTION UPDATE TRONG XML.)

    //KĨ THUẬT VIẾT CODE MÀ KHIẾN CHO CLASS KH NEW DC LẦN THỨ 2 , KH DC NEW NHIỀU OBJECT , LỠ MAY GỌI NHIỀU LẦN THẾ NÀO ĐÓ CÁI CLASS NÀY , CX CHỈ CÓ 1 VÙNG NEW DC TẠO RA
    //STATIC + PRIVATE CONSTRUCTOR
    //1 class kh có constructor => JVM TỰ TẠO GIÚP 1 CÁI CONSTRUCTOR RỖNG , NÊN VẪN NEW DC OKIE LUÔN!!!!
    // CẤM TẠO OBJECT TỪ MỌI CONSTRUCTOR !!!: CLASS KH CÓ CONSTRUCTOR , VÀ CONSTRUCTOR RỖNG THÌ MÌNH PHẾ LUÔN!!!!

    private static final EntityManagerFactory emf;
    //duy trì kết nối tới CSDL , ĐỌC FLIE PERSISTENCE.XML , ĐỂ TẠO DỰNG/UPDATE TABLE

    //HEAVY LOAD NẰM Ở BIẾN NÀY !!!!!
    // 1 đoạn lệnh trôi nổi kh thuộc class nào mà có static thì sẽ chạy đầu tiên
    static {
    try {
        emf = Persistence.createEntityManagerFactory("com.xuhoadon.superapp-PU"); // load thông tin sever từ file persistence.xml
    } catch (RuntimeException e) {
        throw new RuntimeException(e);
    }
    }
    //cấm new class này!!1
    //biến emf Factory chỉ có 1 con đường dc khởi tạo
    // sử từ public thành private!!!
    // KĨ THUẬT SINGLETON ĐÃ XONG - 1 OBJECT HEAVY ENTITY-MANAGER-FACTORY TRONG RAM
    private JpaUtil() {

        }

    //CÓ ÔNG NHÀ XƯỞNG FACTORY RỒI , ĐI MỜI GIÁM ĐỐC!!!
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    //Hàm thì để xuống database
    //vì nó là static nên chấm xài luôn!!!!!!
    //JpaUtil.getEntityManager();

    // đóng của nhà máy  kh cần chơi với CSDL NỮA , KH DUY TRÌ KẾT NỐI NỮA KHI APP SHUTDOWN!!!
    public static void shutdown() {
        emf.close();
    }
}
