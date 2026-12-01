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
        this.chuyenNganh = chuyenNganh;
        this.soDuAn = soDuAn;
    }

    // Luong = luong cua truong phong + phu cap theo so du an
    public double tinhPhuCapDuAn() {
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
        System.out.println(getHoTen() + " dang quan ly " + soDuAn + " du an.");
    }

    public String getChuyenNganh() { return chuyenNganh; }
    public void setChuyenNganh(String chuyenNganh) { this.chuyenNganh = chuyenNganh; }

    public int getSoDuAn() { return soDuAn; }
    public void setSoDuAn(int soDuAn) { this.soDuAn = soDuAn; }
}