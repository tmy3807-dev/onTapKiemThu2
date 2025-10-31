package com.example.test2.phan1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TongTest {

    Tong tong;
    @BeforeEach
    void setUp() {
        tong = new Tong();
    }

    @Test
    void tinhTongSoLe_10(){
        assertEquals(tong.tinhTongSoLe(10), 25);
    }

    @Test
    void tinhTongSoLe_6(){
        assertEquals(tong.tinhTongSoLe(6), 9);
    }

    @Test
    void tinhTongSoLe_12(){
        assertEquals(tong.tinhTongSoLe(12), 36);
    }

    @Test
    void tinhTongSoLe_14(){
        assertEquals(tong.tinhTongSoLe(14), 49);
    }

    @Test
    void tinhTongSoLe_18(){
        assertEquals(tong.tinhTongSoLe(18), 81);
    }

    @AfterEach
    void tearDown() {
        tong = null;
    }
}