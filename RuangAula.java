/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ruangrapat.java;
import java.util.Scanner;
/**
 *
 * @author Lenovo
 */
public class RuangAula extends Ruang { //deklarasi RuangAula sebagai turunan dari class ruang
    //constructor meminta satu parameter yaitu durasi sewa
    public RuangAula(int durasiSewa) {
    // mengirim data ke constructor kelas induk 
        super("Ruang Aula", durasiSewa, 500000, 100);
    }

    @Override //mengambil metode tampilkan info milik induk
    public void tampilkanInfo() {
        //memangil fungsi yang ada di kelas ruang
        super.tampilkanInfo();
        // baris tambahan untuk informasi RuangAula
        System.out.println("Fasilitas    : Lengkap (Standard Aula)");
    }
}

