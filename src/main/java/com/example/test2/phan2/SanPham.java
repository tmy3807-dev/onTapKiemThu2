package com.example.test2.phan2;

public class SanPham {
    private String ma;
    private String ten;
    private Integer soLuong;
    private String danhMuc;

    public SanPham() {
    }

    public SanPham(String ma, String ten, Integer soLuong, String danhMuc) {
        this.ma = ma;
        this.ten = ten;
        this.soLuong = soLuong;
        this.danhMuc = danhMuc;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public Integer getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
    }

    public String getDanhMuc() {
        return danhMuc;
    }

    public void setDanhMuc(String danhMuc) {
        this.danhMuc = danhMuc;
    }
}
