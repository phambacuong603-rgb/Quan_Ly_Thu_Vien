/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Cot1;

/**
 *
 * @author Phạm Bá Cường
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Sach s1 = new Sach("S01", "Lap Trinh Java", "NXB Giao Duc", 2024, 10, 85000);

        Sach s2 = new Sach();
        s2.setMaSach("S02");
        s2.setTenSach("Co So Du Lieu");
        s2.setNhaXuatBan("NXB KHKT");
        s2.setNamXuatBan(2023);
        s2.setSoLuong(5);
        s2.setDonGia(120000);

        System.out.println("=== DANH SACH SACH (COT 1) ===");
        System.out.println(s1);
        System.out.println(s2);
    }   
}
