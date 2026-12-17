import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService baiHatService;
    @BeforeEach
    void setUp() {
        baiHatService = new BaiHatService();
    }
    @Test
    void addBaihat_HL_thoiLuong_2_50(){
        BaiHat baiHat = new BaiHat("BH1", "Hoa Hong", "Nguyen Hoang Anh", 2.50f, "Rap");
        assertTrue(baiHatService.addBaiHat(baiHat));
    }
    @Test
    void addBaihat_HL_thoiLuong_2_51(){
        BaiHat baiHat = new BaiHat("BH2", "Hoa Hong", "Nguyen Hoang Anh", 2.51f, "Rap");
        assertTrue(baiHatService.addBaiHat(baiHat));
    }
    @Test
    void addBaihat_HL_thoiLuong_6_59(){
        BaiHat baiHat = new BaiHat("BH3", "Hoa Hong", "Nguyen Hoang Anh", 6.59f, "Rap");
        assertTrue(baiHatService.addBaiHat(baiHat));
    }
    @Test
    void addBaihat_HL_thoiLuong_7_00(){
        BaiHat baiHat = new BaiHat("BH4", "Hoa Hong", "Nguyen Hoang Anh", 7.00f, "Rap");
        assertTrue(baiHatService.addBaiHat(baiHat));
    }
    @Test
    void addBaihat_KHL_thoiLuong_7_10(){
        assertThrows(IllegalArgumentException.class, () -> baiHatService.addBaiHat(new BaiHat("BH5", "Hoa Hong", "Nguyen Hoang Anh", 7.10f, "Rap")));
    }
    @Test
    void addBaihat_KHL_thoiLuong_2_49(){
        assertThrows(IllegalArgumentException.class, () -> baiHatService.addBaiHat(new BaiHat("BH6", "Hoa Hong", "Nguyen Hoang Anh", 2.49f, "Rap")));
    }
    @Test
    void addBaihat_KHL_trung_ma(){
        BaiHat baiHat1 = new BaiHat("BH7", "Hoa Hong", "Nguyen Hoang Anh", 7.00f, "Rap");
        assertTrue(baiHatService.addBaiHat(baiHat1));
        BaiHat baiHat2 = new BaiHat("BH7", "Hoa Hong", "Nguyen Hoang Anh", 7.00f, "Rap");
        assertThrows(IllegalArgumentException.class, () -> baiHatService.addBaiHat(baiHat2));
    }
    @Test
    void addBaihat_KHL_bo_trong_ten_baihat(){
        assertThrows(IllegalArgumentException.class, () -> baiHatService.addBaiHat(new BaiHat("BH8", "", "Nguyen Hoang Anh", 2.59f, "Rap")));
    }
    @Test
    void addBaihat_KHL_bo_trong_ten_ca_si(){
        assertThrows(IllegalArgumentException.class, () -> baiHatService.addBaiHat(new BaiHat("BH8", "Hoa Hong", "", 2.59f, "Rap")));
    }
    @Test
    void addBaihat_KHL_bo_trong_the_loai(){
        assertThrows(IllegalArgumentException.class, () -> baiHatService.addBaiHat(new BaiHat("BH9", "Hoa Hong", "Nguyen Hoang Anh", 2.59f, "")));
    }







}