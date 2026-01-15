package com.toan.doan.dto;

public class SanBay_DTO {
    private String maSanBay, tenSanBay, viTri;

    // không tham số
    public SanBay_DTO(){
        maSanBay = "";
        tenSanBay = "";
        viTri = "";
    }

    // có tham số
    public SanBay_DTO(String maSanBay, String tenSanBay, String viTri){
        this.maSanBay = maSanBay;
        this.tenSanBay = tenSanBay;
        this.viTri = viTri;
    }

    // copy
    public SanBay_DTO(SanBay_DTO sb){
        maSanBay = sb.maSanBay;
        tenSanBay = sb.tenSanBay;
        viTri = sb.viTri;
    }

    // getter/setter
    public String getMaSanBay() {
        return maSanBay;
    }

    public void setMaSanBay(String maSanBay) {
        this.maSanBay = maSanBay;
    }

    public String getTenSanBay() {
        return tenSanBay;
    }

    public void setTenSanBay(String tenSanBay) {
        this.tenSanBay = tenSanBay;
    }

    public String getViTri() {
        return viTri;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }

}
