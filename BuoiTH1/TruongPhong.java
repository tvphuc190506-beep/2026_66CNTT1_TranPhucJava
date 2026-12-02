package BuoiTH1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class TruongPhong implements IAction {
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
        setMaTP(maTP);
        setHoTen(hoTen);
        setNgaySinh(ngaySinh);
        setSoDienThoai(soDienThoai);
        setNgayBoNhiem(ngayBoNhiem);
        setHeSoPhuCap(heSoPhuCap);
    }

    public double tinhLuong() {
        double luong = LUONG_CO_BAN + tinhPhuCapChucVu();
        if (luong < 0) {
            throw new ArithmeticException("Tong luong khong hop le!");
        }
        return luong;
    }

    public double tinhPhuCapChucVu() {
        return LUONG_CO_BAN * heSoPhuCap;
    }

    public String getThongTin() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String ns = (ngaySinh != null) ? ngaySinh.format(f) : "Chua cap nhat";
        String nbn = (ngayBoNhiem != null) ? ngayBoNhiem.format(f) : "Chua cap nhat";

        return "Ma TP: " + maTP
                + " | Ho ten: " + hoTen
                + " | Ngay sinh: " + ns
                + " | SDT: " + soDienThoai
                + " | Ngay bo nhiem: " + nbn
                + " | He so phu cap: " + heSoPhuCap;
    }

    @Override
    public void duyetYeuCau() {
        if (hoTen == null || hoTen.isBlank()) {
            throw new IllegalStateException("Khong the duyet yeu cau khi thieu ten truong phong.");
        }
        System.out.println(hoTen + " da duyet yeu cau.");
    }

    public String getMaTP() { return maTP; }
    public void setMaTP(String maTP) {
        if (maTP == null || maTP.isBlank()) {
            throw new IllegalArgumentException("Ma truong phong khong duoc de trong.");
        }
        this.maTP = maTP.trim();
    }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) {
        if (hoTen == null || hoTen.isBlank()) {
            throw new IllegalArgumentException("Ho ten khong duoc de trong.");
        }
        this.hoTen = hoTen.trim();
    }

    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) {
        if (ngaySinh == null || ngaySinh.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ngay sinh khong hop le.");
        }
        this.ngaySinh = ngaySinh;
    }

    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) {
        if (soDienThoai == null || !soDienThoai.matches("\\d{10,11}")) {
            throw new IllegalArgumentException("So dien thoai phai gom 10-11 chu so.");
        }
        this.soDienThoai = soDienThoai;
    }

    public LocalDate getNgayBoNhiem() { return ngayBoNhiem; }
    public void setNgayBoNhiem(LocalDate ngayBoNhiem) {
        if (ngayBoNhiem == null) {
            throw new IllegalArgumentException("Ngay bo nhiem khong duoc de trong.");
        }
        if (this.ngaySinh != null && ngayBoNhiem.isBefore(this.ngaySinh)) {
            throw new IllegalArgumentException("Ngay bo nhiem khong duoc truoc ngay sinh.");
        }
        this.ngayBoNhiem = ngayBoNhiem;
    }

    public double getHeSoPhuCap() { return heSoPhuCap; }
    public void setHeSoPhuCap(double heSoPhuCap) {
        if (heSoPhuCap < 0) {
            throw new IllegalArgumentException("He so phu cap khong duoc am.");
        }
        this.heSoPhuCap = heSoPhuCap;
    }
}