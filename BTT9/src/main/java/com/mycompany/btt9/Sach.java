

package com.mycompany.btt9;

/**
 *
 * @author DuongVanQuy
 */
public class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;
    
    public Sach(){}
    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan){
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.nhaXuatBan= nhaXuatBan;
        this.soLuong = soLuong;
    }
    
    public double thanhTien(){
        return 0;
    }

   
    public void InThongTinSach(){
        System.out.println("--Thong tin sach: ");
        System.out.println("    Ma Sach: " + maSach);
        System.out.println("    Ngay Nhap: " + ngayNhap);
        System.out.println("    Don Gia:" + donGia);
        System.out.println("    Nha Xuat Ban: "+ nhaXuatBan);
    }
}
