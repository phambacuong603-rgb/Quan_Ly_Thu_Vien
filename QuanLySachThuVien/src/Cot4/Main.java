/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Cot4;
import java.util.Scanner;
/**
 *
 * @author Phạm Bá Cường
 */
public class Main {
    private static final String TEN_FILE = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();
        int chon = -1;

        do {
            System.out.println("\n========= QUAN LY THU VIEN (COT 4) =========");
            System.out.println("1. Them sach moi (SGK / STK)");
            System.out.println("2. Hien thi danh sach sach");
            System.out.println("3. Tim kiem sach theo ma");
            System.out.println("4. Sua thong tin sach theo ma");
            System.out.println("5. Xoa sach theo ma");
            System.out.println("6. Thong ke tong tien & TB don gia STK");
            System.out.println("7. Xuat sach giao khoa theo NXB");
            System.out.println("8. Ghi danh sach ra file " + TEN_FILE);
            System.out.println("9. Doc danh sach tu file " + TEN_FILE);
            System.out.println("0. Thoat chuong trinh");
            System.out.print("==> Chon chuc nang: ");

            try {
                chon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so tu 0 den 9!");
                continue;
            }

            switch (chon) {
                case 1:
                    nhapThemSach(sc, ql);
                    break;
                case 2:
                    ql.hienThiDanhSach();
                    break;
                case 3:
                    System.out.print("Nhap ma sach can tim: ");
                    try {
                        Sach s = ql.timTheoMa(sc.nextLine());
                        System.out.println("Tim thay: " + s);
                    } catch (Exception e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Nhap ma sach can sua: ");
                        String ma = sc.nextLine();
                        System.out.print("Nhap ten moi: ");
                        String tenMoi = sc.nextLine();
                        System.out.print("Nhap so luong moi: ");
                        int slMoi = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhap don gia moi: ");
                        double giaMoi = Double.parseDouble(sc.nextLine());
                        ql.suaSach(ma, tenMoi, slMoi, giaMoi);
                        System.out.println("Cap nhat thanh cong!");
                    } catch (Exception e) {
                        System.out.println("Loi sua sach: " + e.getMessage());
                    }
                    break;
                case 5:
                    System.out.print("Nhap ma sach can xoa: ");
                    try {
                        ql.xoaSach(sc.nextLine());
                        System.out.println("Da xoa sach thanh cong!");
                    } catch (Exception e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;
                case 6:
                    ql.thongKeTongTien();
                    System.out.printf("- Trung binh don gia STK:   %,.0f VND\n", ql.tinhTrungBinhDonGiaSTK());
                    break;
                case 7:
                    System.out.print("Nhap ten Nha Xuat Ban: ");
                    ql.xuatSGKTheoNXB(sc.nextLine());
                    break;
                case 8:
                    try {
                        ql.ghiFile(TEN_FILE);
                        System.out.println("Ghi file " + TEN_FILE + " thanh cong!");
                    } catch (Exception e) {
                        System.out.println("Loi ghi file: " + e.getMessage());
                    }
                    break;
                case 9:
                    try {
                        ql.docFile(TEN_FILE);
                        ql.hienThiDanhSach();
                    } catch (Exception e) {
                        System.out.println("Loi doc file: " + e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh. Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);

        sc.close();
    }

    private static void nhapThemSach(Scanner sc, DSSach ql) {
        try {
            System.out.print("Chon loai sach (1: Sach Giao Khoa, 2: Sach Tham Khao): ");
            int loai = Integer.parseInt(sc.nextLine());
            System.out.print("Ma sach: ");
            String ma = sc.nextLine();
            System.out.print("Ten sach: ");
            String ten = sc.nextLine();
            System.out.print("Nha xuat ban: ");
            String nxb = sc.nextLine();
            System.out.print("Nam xuat ban: ");
            int nam = Integer.parseInt(sc.nextLine());
            System.out.print("So luong: ");
            int sl = Integer.parseInt(sc.nextLine());
            System.out.print("Don gia: ");
            double gia = Double.parseDouble(sc.nextLine());

            if (loai == 1) {
                System.out.print("Tinh trang (moi/cu): ");
                String tt = sc.nextLine();
                ql.themSach(new SachGiaoKhoa(ma, ten, nxb, nam, sl, gia, tt));
            } else if (loai == 2) {
                System.out.print("Thue: ");
                double thue = Double.parseDouble(sc.nextLine());
                ql.themSach(new SachThamKhao(ma, ten, nxb, nam, sl, gia, thue));
            } else {
                System.out.println("Loai sach khong hop le!");
                return;
            }
            System.out.println("Them sach thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi nhap du lieu: " + e.getMessage());
        }
    }   
}
