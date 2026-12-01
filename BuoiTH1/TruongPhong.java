package BuoiTH1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TruongPhong {
    protected static final double LUONG_CO_BAN = 10_000_000;

    private String maTP;
    private String hoTen;
    private LocalDate ngaySinh;
    private String soDienThoai;
    private LocalDate ngayBoNhiem;
    private double heSoPhuCap;

    public TruongPhong() {
    }

    public TruongPhong(String maTP, String hoTen, LocalDate ngaySinh, String soDienThoai,
                       LocalDate ngayBoNhiem, double heSoPhuCap) {
        this.maTP = maTP;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.soDienThoai = soDienThoai;
        this.ngayBoNhiem = ngayBoNhiem;
        this.heSoPhuCap = heSoPhuCap;
    }

    // Luong = luong co ban + phu cap chuc vu
    // Phu cap chuc vu = luong co ban * he so phu cap
    public double tinhLuong() {
        return LUONG_CO_BAN + tinhPhuCapChucVu();
    }

    public double tinhPhuCapChucVu() {
        return LUONG_CO_BAN * heSoPhuCap;
    }

    public String getThongTin() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Ma TP: " + maTP
                + " | Ho ten: " + hoTen
                + " | Ngay sinh: " + ngaySinh.format(f)
                + " | SDT: " + soDienThoai
                + " | Ngay bo nhiem: " + ngayBoNhiem.format(f)
                + " | He so phu cap: " + heSoPhuCap;
    }

    public void duyetYeuCau() {
        System.out.println(hoTen + " da duyet yeu cau.");
    }

    public String getMaTP() { return maTP; }
    public void setMaTP(String maTP) { this.maTP = maTP; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }

    public LocalDate getNgayBoNhiem() { return ngayBoNhiem; }
    public void setNgayBoNhiem(LocalDate ngayBoNhiem) { this.ngayBoNhiem = ngayBoNhiem; }

    public double getHeSoPhuCap() { return heSoPhuCap; }
    public void setHeSoPhuCap(double heSoPhuCap) { this.heSoPhuCap = heSoPhuCap; }
}