

package com.mycompany.btt9;

/**
 *
 * @author DuongVanQuy
 */
public class SachGiaoKhoa extends Sach{
    private  String tinhTrang;
    
    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang =tinhTrang;
    }
    
    public double thanhTien(){
        if(tinhTrang.equalsIgnoreCase("Moi"))
            return soLuong * donGia;
        if(tinhTrang.equalsIgnoreCase("Cu") )
            return soLuong * donGia* 0.5;
        return soLuong * donGia;
    }
    
    public void InThongTinSach(){
        super.InThongTinSach();
        System.out.println("    Tinh Trang: "+ tinhTrang);
        System.out.println("    Thanh tien : "+ thanhTien());
    }
    
    
}
