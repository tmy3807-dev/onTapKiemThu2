package com.example.test2.phan1;

public class Tong {
    public Integer tinhTongSoLe(int n){
        int tongSoLe = 0;
        for (int i=0;i<=n;i++){
            if(i%2!=0){
                tongSoLe+=i;
            }
        }
        return tongSoLe;
    }
}
