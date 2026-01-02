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
public class RuangRapatKecil extends Ruang { //deklarasi kelas anak
    //Constructor;fungsi yang di jalankan pertama kali jika membuat objek
    public RuangRapatKecil(int durasiSewa, int kursi) {
        //digunakan untuk memangil constructor milik kelas induk yaitu runag
        super("Ruang Rapat Kecil", durasiSewa, 100000, kursi);
        //logika validasi mengecek hanya untuk class anak ini saja
        //jika jumlah kursi lebih dari 10 maka program akan mengirim peringatan
        if (kursi > 10) {
            System.out.println("[WARNING] Kapasitas Ruang Rapat Kecil maksimal 10 kursi!");
        }
    }
}

