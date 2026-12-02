package BuoiTH1;

import java.time.LocalDate;

public class TruongPhongNhanSu extends TruongPhong {
    private static final double PHU_CAP_MOI_NHAN_VIEN = 500_000;

    private int soNhanVienQuanLy;
    private String chungChiNhanSu;

    public TruongPhongNhanSu() {
        super();
    }

    public TruongPhongNhanSu(String maTP, String hoTen, LocalDate ngaySinh, String soDienThoai,
                             LocalDate ngayBoNhiem, double heSoPhuCap,
                             int soNhanVienQuanLy, String chungChiNhanSu) {
        super(maTP, hoTen, ngaySinh, soDienThoai, ngayBoNhiem, heSoPhuCap);
        setSoNhanVienQuanLy(soNhanVienQuanLy);
        setChungChiNhanSu(chungChiNhanSu);
    }

    public double tinhPhuCapNhanVien() {
        if (soNhanVienQuanLy < 0) {
            throw new IllegalArgumentException("So nhan vien quan ly khong hop le.");
        }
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
        if (chungChiNhanSu == null || chungChiNhanSu.isBlank()) {
            throw new IllegalStateException(getHoTen() + " can co chung chi nhan su de tuyen dung.");
        }
        System.out.println(getHoTen() + " dang thuc hien tuyen dung nhan vien moi.");
    }

    public int getSoNhanVienQuanLy() { return soNhanVienQuanLy; }
    public void setSoNhanVienQuanLy(int soNhanVienQuanLy) {
        if (soNhanVienQuanLy < 0) {
            throw new IllegalArgumentException("So nhan vien quan ly khong duoc am.");
        }
        this.soNhanVienQuanLy = soNhanVienQuanLy;
    }

    public String getChungChiNhanSu() { return chungChiNhanSu; }
    public void setChungChiNhanSu(String chungChiNhanSu) {
        if (chungChiNhanSu == null || chungChiNhanSu.isBlank()) {
            throw new IllegalArgumentException("Chung chi nhan su khong duoc de trong.");
        }
        this.chungChiNhanSu = chungChiNhanSu.trim();
    }
}