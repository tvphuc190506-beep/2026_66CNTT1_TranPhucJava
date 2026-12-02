package BuoiTH1;

import java.time.LocalDate;

public class TruongPhongKiThuat extends TruongPhong {
    private static final double PHU_CAP_MOI_DU_AN = 2_000_000;

    private String chuyenNganh;
    private int soDuAn;

    public TruongPhongKiThuat() {
        super();
    }

    public TruongPhongKiThuat(String maTP, String hoTen, LocalDate ngaySinh, String soDienThoai,
                              LocalDate ngayBoNhiem, double heSoPhuCap,
                              String chuyenNganh, int soDuAn) {
        super(maTP, hoTen, ngaySinh, soDienThoai, ngayBoNhiem, heSoPhuCap);
        setChuyenNganh(chuyenNganh);
        setSoDuAn(soDuAn);
    }

    public double tinhPhuCapDuAn() {
        if (soDuAn < 0) {
            throw new IllegalArgumentException("So du an khong hop le.");
        }
        return soDuAn * PHU_CAP_MOI_DU_AN;
    }

    @Override
    public double tinhLuong() {
        return super.tinhLuong() + tinhPhuCapDuAn();
    }

    @Override
    public String getThongTin() {
        return super.getThongTin()
                + " | Chuyen nganh: " + chuyenNganh
                + " | So du an: " + soDuAn;
    }

    public void quanLyDuAn() {
        if (soDuAn <= 0) {
            throw new IllegalStateException(getHoTen() + " hien khong co du an nao de quan ly.");
        }
        System.out.println(getHoTen() + " dang quan ly " + soDuAn + " du an.");
    }

    public String getChuyenNganh() { return chuyenNganh; }
    public void setChuyenNganh(String chuyenNganh) {
        if (chuyenNganh == null || chuyenNganh.isBlank()) {
            throw new IllegalArgumentException("Chuyen nganh khong duoc de trong.");
        }
        this.chuyenNganh = chuyenNganh.trim();
    }

    public int getSoDuAn() { return soDuAn; }
    public void setSoDuAn(int soDuAn) {
        if (soDuAn < 0) {
            throw new IllegalArgumentException("So du an khong duoc am.");
        }
        this.soDuAn = soDuAn;
    }
}