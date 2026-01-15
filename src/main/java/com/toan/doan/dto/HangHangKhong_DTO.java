package com.toan.doan.dto;

public class HangHangKhong_DTO {
    private String maHang, tenHang, quocGia;

    // không tham số
    public HangHangKhong_DTO() {
        this.maHang = "";
        this.tenHang = "";
        this.quocGia = "";
    }

    // có tham số
    public HangHangKhong_DTO(String maHang, String tenHang, String quocGia) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.quocGia = quocGia;
    }

    // copy
    public HangHangKhong_DTO(HangHangKhong_DTO hang) {
        this.maHang = hang.maHang;
        this.tenHang = hang.tenHang;
        this.quocGia = hang.quocGia;
    }

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {
        this.maHang = maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public String getQuocGia() {
        return quocGia;
    }

    public void setQuocGia(String quocGia) {
        this.quocGia = quocGia;
    }
}
