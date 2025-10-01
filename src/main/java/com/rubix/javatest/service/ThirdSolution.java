package com.rubix.javatest.service;


import org.springframework.stereotype.Service;

@Service
public class ThirdSolution {

    private String nama;
    private String nim;
    private int nilai;

    public void setData(String nama, String nim, int nilai) {
        this.nama = nama;
        this.nim = nim;
        this.nilai = nilai;
    }

    public void printStatus() {
        String status = (nilai > 70) ? "Lulus" : "Tidak Lulus";
        System.out.println("Nama  : " + nama);
        System.out.println("NIM   : " + nim);
        System.out.println("Nilai : " + nilai);
        System.out.println("Status: " + status);
    }

    public void QuestionNumber3(){
        System.out.println("question number 3 start ----------");
        ThirdSolution m1 = new ThirdSolution();
        m1.setData("Andi", "123456", 85);
        m1.printStatus();

        System.out.println();

        ThirdSolution m2 = new ThirdSolution();
        m2.setData("Budi", "654321", 60);
        m2.printStatus();
        System.out.println("question number 3 finish ----------");
    }
}
