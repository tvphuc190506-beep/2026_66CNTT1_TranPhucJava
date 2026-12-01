package BuoiTH1;

import java.time.LocalDate;

public class TruongPhongNhanSu extends TruongPhong {
    private static final double PHU_CAP_MOI_NHAN_VIEN = 100_000;

    private int soNhanVienQuanLy;
    private String chungChiNhanSu;

    public TruongPhongNhanSu() {
        super();
    }

    public TruongPhongNhanSu(String maTP, String hoTen, LocalDate ngaySinh, String soDienThoai,
                             LocalDate ngayBoNhiem, double heSoPhuCap,
                             int soNhanVienQuanLy, String chungChiNhanSu) {
        super(maTP, hoTen, ngaySinh, soDienThoai, ngayBoNhiem, heSoPhuCap);
        this.soNhanVienQuanLy = soNhanVienQuanLy;
        this.chungChiNhanSu = chungChiNhanSu;
    }

    // Luong = luong cua truong phong + phu cap theo so nhan vien quan ly
    public double tinhPhuCapNhanVien() {
        return soNhanVienQuanLy * PHU_CAP_MOI_NHAN_VIEN;
    }

    @Override
    public double tinhLuong() {
        return super.tinhLuong() + tinhPhuCapNhanVien();
    }

    @Override
    public String getThongTin() {
        return super.getThongTin()
                + " | So NV quan ly: " + soNhanVienQuanLy
                + " | Chung chi: " + chungChiNhanSu;
    }

    public void tuyenDung() {
        System.out.println(getHoTen() + " dang thuc hien tuyen dung nhan vien moi.");
    }

    public int getSoNhanVienQuanLy() { return soNhanVienQuanLy; }
    public void setSoNhanVienQuanLy(int soNhanVienQuanLy) { this.soNhanVienQuanLy = soNhanVienQuanLy; }

    public String getChungChiNhanSu() { return chungChiNhanSu; }
    public void setChungChiNhanSu(String chungChiNhanSu) { this.chungChiNhanSu = chungChiNhanSu; }
}