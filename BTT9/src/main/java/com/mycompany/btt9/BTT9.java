

package com.mycompany.btt9;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author DuongVanQuy
 */
public class BTT9 {
    
    public static void main(String[] args) {
        SachGiaoKhoa toan12 = new SachGiaoKhoa("T001", "22/11/2025", 25000, 17, "NXB giao duc", "moi");
        SachGiaoKhoa ly11 = new SachGiaoKhoa("L011", "4/7/2005", 17000, 15, "NXB giao duc", "cu");
        SachGiaoKhoa hoa12 = new SachGiaoKhoa("H001", "25/7/2005", 22000, 9, "NXB su pham", "cu");
        SachThamKhao tincoban = new SachThamKhao("N025", "12/5/2007", 43000, 12, "NXB Tre", 0.1);
        SachThamKhao toancaocap = new SachThamKhao("T021", "6/12/2022", 38000, 14, "NXB giao duc", 0.1);
        
        ArrayList <Sach> ds= new ArrayList<>();
        ds.add(toan12);
        ds.add(ly11);
        ds.add(hoa12);
        ds.add(tincoban);
        ds.add(toancaocap);
        
        for( Sach sach: ds){
            sach.InThongTinSach();
        }
        TongThanhTien(ds);
        TBdonGia(ds);
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten NXB can tim SGK: ");
        String nxbCanTim = sc.nextLine();
        XuatTheoNXB(ds, nxbCanTim);
    }

    public static void TongThanhTien(ArrayList<Sach> ds){
        double tongTienSachGiaoKhoa = 0;
        double tongTienSachThamKhao = 0;
        for( Sach sach: ds){
            if( sach instanceof SachGiaoKhoa){
                tongTienSachGiaoKhoa = tongTienSachGiaoKhoa  + sach.thanhTien();}
            else if( sach instanceof SachThamKhao )  {    
                tongTienSachThamKhao = tongTienSachThamKhao + sach.thanhTien();}
        }    
        System.out.println("Tong tien sach giao khoa: "+ tongTienSachGiaoKhoa);
        System.out.println("Tong tien sach tham khao: " + tongTienSachThamKhao);

    }
    
    public static void TBdonGia(ArrayList<Sach> ds){
        double tongDonGia =0;
        int dem = 0;
        for( Sach sach: ds){
            if( sach instanceof SachThamKhao )  {
                tongDonGia = tongDonGia+ sach.donGia;
                dem += 1;
            }
        }
        if (dem > 0) {
            System.out.println("Trung binh cong don gia Sach Tham Khao: " + (tongDonGia / dem));
        } else {
            System.out.println("Khong co Sach Tham Khao nao trong danh sach.");
        }
    } 
    public static void XuatTheoNXB(ArrayList<Sach>ds, String  nxb){
        System.out.println("Danh sach cac sach giao khoa " + nxb + ": ");
        boolean timThay = false;
        for( Sach sach: ds){
            if( sach instanceof SachGiaoKhoa  && sach.nhaXuatBan.equalsIgnoreCase(nxb)) {
                sach.InThongTinSach();
                timThay = true;
            }
        }
        if (!timThay) {
        System.out.println("Khong tim thay sach giao khoa nao cua NXB nay.");
    }
    }
        
}