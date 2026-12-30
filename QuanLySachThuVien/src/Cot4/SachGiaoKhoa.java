/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cot4;

import Cot3.*;
import Cot2.*;

/**
 *
 * @author Phạm Bá Cường
 */
public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, int namXuatBan, int soLuong, double donGia, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() + String.format(" | Tinh trang: %-4s | Thanh tien: %,.0f VND",
                tinhTrang, tinhThanhTien());
    }
}