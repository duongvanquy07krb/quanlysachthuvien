

package com.mycompany.btt9;

/**
 *
 * @author DuongVanQuy
 */
public class SachThamKhao extends Sach {
    private  double thue;
    
    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue =thue;
    }
    
    public double thanhTien(){
        return soLuong * donGia *(1 + thue);
    }
    
    public void InThongTinSach(){
        super.InThongTinSach();
        System.out.println("    Thue: "+ thue);
        System.out.println("    Thanh tien : "+ thanhTien());

    }
}
