/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Cot3;

/**
 *
 * @author Phạm Bá Cường
 */
public class Main {
    public static void main(String[] args) {
        DSSach ql = new DSSach();

        // 1. Thêm sách hợp lệ
        try {
            ql.themSach(new SachGiaoKhoa("SGK01", "Toan 12", "NXB Giao Duc", 2024, 10, 20000, "moi"));
            ql.themSach(new SachGiaoKhoa("SGK02", "Vat Ly 12", "NXB Giao Duc", 2022, 5, 18000, "cu"));
            ql.themSach(new SachThamKhao("STK01", "Lap Trinh Java", "NXB KHKT", 2024, 4, 100000, 15000));
            ql.themSach(new SachThamKhao("STK02", "Co So Du Lieu", "NXB Tre", 2023, 3, 90000, 10000));
        } catch (IllegalArgumentException e) {
            System.out.println("Loi them sach: " + e.getMessage());
        }

        // 2. Test ngoại lệ: nhập sai số lượng âm
        System.out.println("=== TEST NGOAI LE DU LIEU ===");
        try {
            ql.themSach(new SachThamKhao("STK03", "Mang May Tinh", "NXB Tre", 2024, -5, 80000, 5000));
        } catch (IllegalArgumentException e) {
            System.out.println("Da bat duoc loi: " + e.getMessage());
        }

        // 3. Hiển thị danh sách
        System.out.println("\n=== DANH SACH SACH HIEN TAI ===");
        ql.hienThiDanhSach();

        // 4. Thống kê và lọc
        System.out.println("\n=== THONG KE ===");
        ql.thongKeTongTien();
        System.out.printf("Trung binh don gia Sach Tham Khao: %,.0f VND\n\n", ql.tinhTrungBinhDonGiaSTK());
        ql.xuatSGKTheoNXB("NXB Giao Duc");

        // 5. Test sửa, xóa và ngoại lệ không tìm thấy sách
        System.out.println("\n=== TEST SUA / XOA / TIM KIEM ===");
        try {
            ql.suaSach("SGK01", "Toan 12 Nang Cao", 15, 25000);
            System.out.println("Sua thanh cong SGK01!");
            ql.xoaSach("MA_KHONG_TON_TAI"); // Cố tình xóa mã sai để test lỗi
        } catch (Exception e) {
            System.out.println("Da bat duoc loi: " + e.getMessage());
        }
    }  
}
