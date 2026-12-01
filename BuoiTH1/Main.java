package BuoiTH1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<TruongPhong> danhSach = new ArrayList<>();

        TruongPhong tp = new TruongPhong(
                "TP000", "Le Van Cuong", LocalDate.of(1980, 3, 10), "0987654321",
                LocalDate.of(2018, 4, 1), 0.3);

        TruongPhongKiThuat kt = new TruongPhongKiThuat(
                "TP001", "Nguyen Van An", LocalDate.of(1985, 5, 20), "0901234567",
                LocalDate.of(2020, 1, 15), 0.5, "Phan mem", 3);

        TruongPhongNhanSu ns = new TruongPhongNhanSu(
                "TP002", "Tran Thi Binh", LocalDate.of(1988, 9, 12), "0912345678",
                LocalDate.of(2021, 6, 1), 0.4, 25, "SHRM");

        danhSach.add(tp);
        danhSach.add(kt);
        danhSach.add(ns);

        System.out.println("===== DANH SACH TRUONG PHONG =====");
        for (TruongPhong t : danhSach) {
            System.out.println(t.getThongTin());
            System.out.printf("  Luong co ban:      %,.0f VND%n", TruongPhong.LUONG_CO_BAN);
            System.out.printf("  Phu cap chuc vu:   %,.0f VND%n", t.tinhPhuCapChucVu());

            if (t instanceof TruongPhongKiThuat) {
                System.out.printf("  Phu cap du an:     %,.0f VND%n",
                        ((TruongPhongKiThuat) t).tinhPhuCapDuAn());
            } else if (t instanceof TruongPhongNhanSu) {
                System.out.printf("  Phu cap nhan vien: %,.0f VND%n",
                        ((TruongPhongNhanSu) t).tinhPhuCapNhanVien());
            }

            System.out.printf("  TONG LUONG:        %,.0f VND%n", t.tinhLuong());
            t.duyetYeuCau();
            System.out.println("--------------------------------");
        }

        kt.quanLyDuAn();
        ns.tuyenDung();
    }
}