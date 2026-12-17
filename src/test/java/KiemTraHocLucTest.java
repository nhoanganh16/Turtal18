import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraHocLucTest {
    private KiemTraHocLuc kiemTraHocLuc;
    @BeforeEach
    void setUp(){
        kiemTraHocLuc = new KiemTraHocLuc();
    }
    @Test
    void HL_bien8(){
        String thucTe = kiemTraHocLuc.KiemTraHL(8.0f);
        String mongMuon = "Xuất sắc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    void HL_bien10(){
        String thucTe = kiemTraHocLuc.KiemTraHL(10.0f);
        String mongMuon = "Xuất sắc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    void HL_bien6(){
        String thucTe = kiemTraHocLuc.KiemTraHL(6.0f);
        String mongMuon = "Giỏi";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    void HL_bien4(){
        String thucTe = kiemTraHocLuc.KiemTraHL(4.0f);
        String mongMuon = "Trung bình";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    void HL_bien3_9(){
        String thucTe = kiemTraHocLuc.KiemTraHL(3.9f);
        String mongMuon = "Yếu";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    void HL_bien0(){
        String thucTe = kiemTraHocLuc.KiemTraHL(0.0f);
        String mongMuon = "Yếu";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    void KHL_bien10_1(){
        assertThrows(IllegalArgumentException.class, () -> kiemTraHocLuc.KiemTraHL(10.1f));
    }
    @Test
    void KHL_bienam(){
        assertThrows(IllegalArgumentException.class, () -> kiemTraHocLuc.KiemTraHL(-1f));
    }

}