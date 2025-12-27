package com.example;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SinhVien implements Comparable<SinhVien> {
    private String id, msv, ten, lop, email, sdt;   // ID co dang 001 ->  ....
    private Date bd;    // Ngay sinh
    private float toan, ly, hoa;

    public SinhVien(String id, String msv, String ten, String lop, String email, String sdt, Date bd, float toan, float ly, float hoa) {
        this.id = id;
        this.msv = msv;
        this.ten = ten;
        this.lop = lop;
        this.email = email;
        this.sdt = sdt;
        this.bd = bd;
        this.toan = toan;
        this.ly = ly;
        this.hoa = hoa;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMsv() {
        return msv;
    }

    public void setMsv(String msv) {
        this.msv = msv;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public Date getBd() {
        return bd;
    }

    public void setBd(Date bd) {
        this.bd = bd;
    }

    public float getToan() {
        return toan;
    }

    public void setToan(float toan) {
        this.toan = toan;
    }

    public float getLy() {
        return ly;
    }

    public void setLy(float ly) {
        this.ly = ly;
    }

    public float getHoa() {
        return hoa;
    }

    public void setHoa(float hoa) {
        this.hoa = hoa;
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#.#");
        df.setMinimumFractionDigits(3);
        df.setMaximumFractionDigits(3);
        return id + " " + msv + " " + ten + " " + new SimpleDateFormat("dd/MM/yyyy").format(bd) + " " + lop + " " + email + " " + df.format(toan + ly + hoa);
    }

    @Override
    public int compareTo(SinhVien o) {
        if(Float.compare(o.toan + o.ly + o.hoa, toan + ly + hoa) != 0) {
            return Float.compare(o.toan + o.ly + o.hoa, toan + ly + hoa);
        }
        if(ten.compareTo(o.ten) != 0) {
            return ten.compareTo(o.ten);
        }
        return o.bd.compareTo(bd);
    }
}
