package com.example.test2.phan2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {

    private SanPhamService sanPhamService;
    private SanPham sanPham;


    @BeforeEach
    void setUp() {
        sanPham = new SanPham();
        sanPhamService = new SanPhamService();
    }

    @Test
    public void testAddTuongDuong_HopLe(){
        sanPhamService.addSP(new SanPham("1", "Ten", 3, "the loai"));
        assertEquals(1,sanPhamService.getAllList().size());
    }

    @AfterEach
    void tearDown() {
        sanPham = null;
        sanPhamService = null;
    }

}