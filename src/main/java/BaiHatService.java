import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> listBH = new ArrayList<>();

    private void validate(BaiHat bh){
        if(bh == null){
            throw new IllegalArgumentException("Khong duoc bo trong bai hat");
        }
        if(bh.getMa() == null || bh.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong ma bai hat");
        }
        if(bh.getTen() == null || bh.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong ten bai hat");
        }
        if(bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong ten ca si bai hat");
        }
        if(bh.getThoiLuong() < 2.50f || bh.getThoiLuong() > 7.00f){
            throw new IllegalArgumentException("Thoi luong bai hat phai tu 2.50 -> 7.00");
        }
        if(bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong the loai bai hat");
        }
    }
    public boolean addBaiHat(BaiHat bh){
        validate(bh);
        for(BaiHat bh1 : listBH){
            if(bh1.getMa().equals(bh.getMa())){
                throw new IllegalArgumentException("Ma bai hat da ton tai bai hat");
            }
        }
        listBH.add(bh);
        return true;
    }
}
