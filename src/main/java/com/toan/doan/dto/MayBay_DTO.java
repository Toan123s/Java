package com.toan.doan.dto;

public class MayBay_DTO {
    private String maMayBay, loaiMayBay, maHang;
    private int sucChua;

    // không tham số
    public MayBay_DTO() {
        this.maMayBay = "";
        this.loaiMayBay = "";
        this.maHang = "";
        this.sucChua = "";
    }

    // có tham số
    public MayBay_DTO(String maMayBay, String loaiMayBay, String maHang, int sucChua) {
        this.maMayBay = maMayBay;
        this.loaiMayBay = loaiMayBay;
        this.maHang = maHang;
        this.sucChua = sucChua;
    }

    // copy
    public MayBay_DTO(MayBay_DTO mb) {
        this.maMayBay = mb.maMayBay;
        this.loaiMayBay = mb.loaiMayBay;
        this.maHang = mb.maHang;
        this.sucChua = mb.sucChua;
    }

    public String getMaMayBay() {
        return maMayBay;
    }

    public void setMaMayBay(String maMayBay) {
        this.maMayBay = maMayBay;
    }

    public String getLoaiMayBay() {
        return loaiMayBay;
    }

    public void setLoaiMayBay(String loaiMayBay) {
        this.loaiMayBay = loaiMayBay;
    }

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {
        this.maHang = maHang;
    }

    public int getSucChua() {
        return sucChua;
    }

    public void setSucChua(int sucChua) {
        this.sucChua = sucChua;
    }
}
