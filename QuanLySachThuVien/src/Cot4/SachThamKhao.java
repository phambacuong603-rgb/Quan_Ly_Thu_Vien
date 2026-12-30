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
public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, int namXuatBan, int soLuong, double donGia, double thue) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue >= 0) {
            this.thue = thue;
        }
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + String.format(" | Thue: %,.0f | Thanh tien: %,.0f VND",
                thue, tinhThanhTien());
    }
}
