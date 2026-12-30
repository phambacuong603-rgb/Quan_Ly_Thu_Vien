/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cot3;


import java.time.Year;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> dsSach;

    public DSSach() {
        this.dsSach = new ArrayList<>();
    }

    // 1. Kiểm tra dữ liệu hợp lệ (năm xuất bản, số lượng, đơn giá)
    private void kiemTraDuLieu(Sach s) throws IllegalArgumentException {
        int namHienTai = Year.now().getValue();
        if (s.getNamXuatBan() < 1900 || s.getNamXuatBan() > namHienTai) {
            throw new IllegalArgumentException("Nam xuat ban khong hop le (phai tu 1900 den " + namHienTai + ")!");
        }
        if (s.getSoLuong() <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0!");
        }
        if (s.getDonGia() < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am!");
        }
    }

    // 2. Thêm sách (kiểm tra trùng mã + kiểm tra dữ liệu)
    public void themSach(Sach s) throws IllegalArgumentException {
        for (Sach item : dsSach) {
            if (item.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                throw new IllegalArgumentException("Ma sach '" + s.getMaSach() + "' da ton tai!");
            }
        }
        kiemTraDuLieu(s);
        dsSach.add(s);
    }

    // 3. Tìm kiếm sách theo mã (ném ngoại lệ nếu không thấy)
    public Sach timTheoMa(String maSach) throws Exception {
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        throw new Exception("Khong tim thay sach co ma: " + maSach);
    }

    // 4. Sửa thông tin sách theo mã
    public void suaSach(String maSach, String tenMoi, int soLuongMoi, double donGiaMoi) throws Exception {
        Sach s = timTheoMa(maSach); // Tự ném ngoại lệ nếu không tìm thấy
        if (soLuongMoi <= 0) {
            throw new IllegalArgumentException("So luong moi phai lon hon 0!");
        }
        if (donGiaMoi < 0) {
            throw new IllegalArgumentException("Don gia moi khong duoc am!");
        }
        s.setTenSach(tenMoi);
        s.setSoLuong(soLuongMoi);
        s.setDonGia(donGiaMoi);
    }

    // 5. Xóa sách theo mã
    public void xoaSach(String maSach) throws Exception {
        Sach s = timTheoMa(maSach);
        dsSach.remove(s);
    }

    // 6. Hiển thị toàn bộ danh sách
    public void hienThiDanhSach() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach sach dang trong!");
            return;
        }
        for (Sach s : dsSach) {
            System.out.println(s);
        }
    }

    // 7. Thống kê tổng tiền từng loại sách và tổng tất cả
    public void thongKeTongTien() {
        double tongSGK = 0;
        double tongSTK = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
            }
        }
        System.out.printf("- Tong tien Sach Giao Khoa: %,.0f VND\n", tongSGK);
        System.out.printf("- Tong tien Sach Tham Khao: %,.0f VND\n", tongSTK);
        System.out.printf("- TONG TIEN TAT CA SACH:    %,.0f VND\n", (tongSGK + tongSTK));
    }

    // 8. Tính trung bình đơn giá sách tham khảo
    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        return (dem == 0) ? 0 : (tongDonGia / dem);
    }

    // 9. Xuất sách giáo khoa theo nhà xuất bản
    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;
        System.out.println("=== SACH GIAO KHOA CUA NXB: " + nxb + " ===");
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong co sach giao khoa nao thuoc NXB " + nxb);
        }
    }
}
