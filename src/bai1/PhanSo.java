/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai1;

/**
 *
 * @author LE VIET HUNG
 */
class PhanSo {
    private int tu;
    private int mau;

    public PhanSo() {
        this.tu = 0;
        this.mau = 1;
    }

    public PhanSo(int tu, int mau) {
        if (mau == 0) {
            throw new IllegalArgumentException("Mẫu số không được bằng 0");
        }
        this.tu = tu;
        this.mau = mau;
        rutGon(); 
    }

    private int gcd(int a, int b) {
        if (b == 0) return Math.abs(a);
        return gcd(b, a % b);
    }

    public boolean laToiGian() {
        return gcd(tu, mau) == 1;
    }

    // Rút gọn phân số
    public void rutGon() {
        int g = gcd(tu, mau);
        tu /= g;
        mau /= g;
        if (mau < 0) { 
            tu = -tu;
            mau = -mau;
        }
    }

    public PhanSo cong(PhanSo ps) {
        int tuMoi = this.tu * ps.mau + ps.tu * this.mau;
        int mauMoi = this.mau * ps.mau;
        return new PhanSo(tuMoi, mauMoi);
    }

    public PhanSo tru(PhanSo ps) {
        int tuMoi = this.tu * ps.mau - ps.tu * this.mau;
        int mauMoi = this.mau * ps.mau;
        return new PhanSo(tuMoi, mauMoi);
    }

    public PhanSo nhan(PhanSo ps) {
        int tuMoi = this.tu * ps.tu;
        int mauMoi = this.mau * ps.mau;
        return new PhanSo(tuMoi, mauMoi);
    }

    public PhanSo chia(PhanSo ps) {
        if (ps.tu == 0) {
            throw new IllegalArgumentException("Không thể chia cho phân số có tử = 0");
        }
        int tuMoi = this.tu * ps.mau;
        int mauMoi = this.mau * ps.tu;
        return new PhanSo(tuMoi, mauMoi);
    }

    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}