/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cot4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Year;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> dsSach;

    public DSSach() {
        this.dsSach = new ArrayList<>();
    }

    // 1. Kiểm tra dữ liệu hợp lệ
    private void kiemTraDuLieu(Sach s) throws IllegalArgumentException {
        int namHienTai = Year.now().getValue();
        if (s.getNamXuatBan() < 1900 || s.getNamXuatBan() > namHienTai) {
            throw new IllegalArgumentException("Nam xuat ban khong hop le (1900 - " + namHienTai + ")!");
        }
        if (s.getSoLuong() <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0!");
        }
        if (s.getDonGia() < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am!");
        }
    }

    // 2. Thêm sách
    public void themSach(Sach s) throws IllegalArgumentException {
        for (Sach item : dsSach) {
            if (item.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                throw new IllegalArgumentException("Ma sach '" + s.getMaSach() + "' da ton tai!");
            }
        }
        kiemTraDuLieu(s);
        dsSach.add(s);
    }

    // 3. Tìm kiếm sách theo mã
    public Sach timTheoMa(String maSach) throws Exception {
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        throw new Exception("Khong tim thay sach co ma: " + maSach);
    }

    // 4. Sửa thông tin sách
    public void suaSach(String maSach, String tenMoi, int soLuongMoi, double donGiaMoi) throws Exception {
        Sach s = timTheoMa(maSach);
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

    // 5. Xóa sách
    public void xoaSach(String maSach) throws Exception {
        Sach s = timTheoMa(maSach);
        dsSach.remove(s);
    }

    // 6. Hiển thị danh sách
    public void hienThiDanhSach() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach sach dang trong!");
            return;
        }
        for (Sach s : dsSach) {
            System.out.println(s);
        }
    }

    // 7. Thống kê tổng tiền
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

    // 8. Trung bình đơn giá sách tham khảo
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

    // 10. GHI FILE SACH.TXT (FileWriter + BufferedWriter)
    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : dsSach) {
                if (s instanceof SachGiaoKhoa) {
                    SachGiaoKhoa sgk = (SachGiaoKhoa) s;
                    bw.write(String.format("SGK;%s;%s;%s;%d;%d;%.0f;%s",
                            sgk.getMaSach(), sgk.getTenSach(), sgk.getNhaXuatBan(),
                            sgk.getNamXuatBan(), sgk.getSoLuong(), sgk.getDonGia(), sgk.getTinhTrang()));
                } else if (s instanceof SachThamKhao) {
                    SachThamKhao stk = (SachThamKhao) s;
                    bw.write(String.format("STK;%s;%s;%s;%d;%d;%.0f;%.0f",
                            stk.getMaSach(), stk.getTenSach(), stk.getNhaXuatBan(),
                            stk.getNamXuatBan(), stk.getSoLuong(), stk.getDonGia(), stk.getThue()));
                }
                bw.newLine();
            }
        }
    }

    // 11. ĐỌC FILE SACH.TXT (FileReader + BufferedReader + kiểm tra dữ liệu)
    public void docFile(String tenFile) throws IOException {
        dsSach.clear(); // Xóa danh sách cũ trước khi nạp từ file
        int dongSo = 0;
        int thanhCong = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                dongSo++;
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(";");
                if (parts.length != 8) {
                    System.out.println("Bo qua dong " + dongSo + ": sai dinh dang (thieu/thua cot).");
                    continue;
                }

                try {
                    String loai = parts[0].trim();
                    String ma = parts[1].trim();
                    String ten = parts[2].trim();
                    String nxb = parts[3].trim();
                    int nam = Integer.parseInt(parts[4].trim());
                    int sl = Integer.parseInt(parts[5].trim());
                    double gia = Double.parseDouble(parts[6].trim());

                    if ("SGK".equalsIgnoreCase(loai)) {
                        String tinhTrang = parts[7].trim();
                        themSach(new SachGiaoKhoa(ma, ten, nxb, nam, sl, gia, tinhTrang));
                        thanhCong++;
                    } else if ("STK".equalsIgnoreCase(loai)) {
                        double thue = Double.parseDouble(parts[7].trim());
                        themSach(new SachThamKhao(ma, ten, nxb, nam, sl, gia, thue));
                        thanhCong++;
                    } else {
                        System.out.println("Bo qua dong " + dongSo + ": loai sach khong hop le (" + loai + ").");
                    }
                } catch (Exception e) {
                    System.out.println("Bo qua dong " + dongSo + " do du lieu loi: " + e.getMessage());
                }
            }
        }
        System.out.println("Da doc thanh cong " + thanhCong + " cuon sach tu file " + tenFile);
    } 
}
