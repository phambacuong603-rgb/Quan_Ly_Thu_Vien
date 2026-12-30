/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Cot2;
import java.util.ArrayList;
/**
 *
 * @author Phạm Bá Cường
 */
public class Main {
    public static void main(String[] args) {
        ArrayList<Sach> dsSach = new ArrayList<>();

        dsSach.add(new SachGiaoKhoa("SGK01", "Toan 12", "NXB Giao Duc", 2024, 10, 20000, "moi"));
        dsSach.add(new SachGiaoKhoa("SGK02", "Vat Ly 12", "NXB Giao Duc", 2022, 5, 18000, "cu"));
        dsSach.add(new SachThamKhao("STK01", "Lap Trinh Java", "NXB KHKT", 2024, 4, 100000, 15000));
        dsSach.add(new SachThamKhao("STK02", "Co So Du Lieu", "NXB Tre", 2023, 3, 90000, 10000));

        double tongTien = 0;

        System.out.println("=== DANH SACH SACH (COT 2 - DA HINH) ===");
        for (Sach s : dsSach) {
            System.out.println(s);
            tongTien += s.tinhThanhTien();
        }

        System.out.printf("\n==> TONG THANH TIEN TAT CA SACH: %,.0f VND\n", tongTien);
    }
}
