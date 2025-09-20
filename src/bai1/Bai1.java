package bai1;

import java.util.Scanner;

public class Bai1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Nhap phan so 1
        System.out.print("Nhap tu so phan so 1: ");
        int tu1 = sc.nextInt();
        System.out.print("Nhap mau so phan so 1: ");
        int mau1 = sc.nextInt();
        PhanSo sp1_313 = new PhanSo(tu1, mau1);
        // Nhap phan so 2
        System.out.print("Nhap tu so phan so 2: ");
        int tu2 = sc.nextInt();
        System.out.print("Nhap mau so phan so 2: ");
        int mau2 = sc.nextInt();
        PhanSo sp2_313 = new PhanSo(tu2, mau2);
        // Tinh toan
        PhanSo spTong_313 = sp1_313.cong(sp2_313);
        PhanSo spHieu_313 = sp1_313.tru(sp2_313);
        PhanSo spTich_313 = sp1_313.nhan(sp2_313);
        PhanSo spThuong_313 = sp1_313.chia(sp2_313);
        // Xuat ket qua
        System.out.println("sp1 = " + sp1_313 + (sp1_313.laToiGian() ? " (toi gian)" : " (chua toi gian)"));
        System.out.println("sp2 = " + sp2_313 + (sp2_313.laToiGian() ? " (toi gian)" : " (chua toi gian)"));
        System.out.println("Tong = " + spTong_313);
        System.out.println("Hieu = " + spHieu_313);
        System.out.println("Tich = " + spTich_313);
        System.out.println("Thuong = " + spThuong_313);
        // Rut gon neu can
        System.out.println("Tong rut gon = " + spTong_313);
        System.out.println("Hieu rut gon = " + spHieu_313);
        System.out.println("Tich rut gon = " + spTich_313);
        System.out.println("Thuong rut gon = " + spThuong_313);
    }
}
