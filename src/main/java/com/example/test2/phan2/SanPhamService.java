package com.example.test2.phan2;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    List<SanPham> sanPhamList =  new ArrayList<>();

    public List<SanPham> getAllList() {
        return sanPhamList;
    }

    public void addSP(SanPham sanPham){
        if(sanPham == null){
            throw new IllegalArgumentException("SP is null");
        }
        if (sanPham.getMa() == null || sanPham.getMa().trim().isBlank()||
                sanPham.getTen() == null || sanPham.getTen().trim().isBlank()||
                sanPham.getDanhMuc() == null || sanPham.getDanhMuc().trim().isBlank()
        ){
            throw new IllegalArgumentException("Sp is null");
        }
        if (sanPham.getSoLuong() < 1 || sanPham.getSoLuong() > 10 ||
                sanPham.getSoLuong() == null ){
            throw new IllegalArgumentException("So luong nam trong khoang 1 - 10");
        }
        sanPhamList.add(sanPham);
    }
}

