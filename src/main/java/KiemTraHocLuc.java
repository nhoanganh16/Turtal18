public class KiemTraHocLuc {
    public String KiemTraHL(float diem){
        if(diem <0 || diem > 10){
            throw new IllegalArgumentException("Diem hop le tu 0 -> 10");
        }
        if(diem >= 8){
            return "Xuất sắc";
        }else if(diem >= 6){
            return "Giỏi";
        }else if(diem >= 4){
            return "Trung bình";
        }else {
            return "Yếu";
        }
    }
}
