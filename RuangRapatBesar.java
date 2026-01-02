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
public class RuangRapatBesar extends Ruang { //deklarasi class ruang rapat besar yang mewarisi semua sifat dari class ruang
    //variabel private hanya bisa diakses dan di ubah di dalam class ini saja
    private String fasilitasTambahan = "Tidak ada"; 
    private double biayaFasilitas = 0; //default biaya awal tambahan
//constructore yang meminta dursi,kursi dan fasilitas yang memilih 1 atau 1
    public RuangRapatBesar(int durasiSewa, int kursi, int pilihanFasilitas) {
        //mengirim data ke class ruang
        super("Ruang Rapat Besar", durasiSewa, 200000, kursi);
        if (kursi > 25) {
            System.out.println("[WARNING] Kapasitas Ruang Rapat Besar maksimal 25 kursi!");
        }
        //logika percabangan if else  yang dapat menentukan fasilitas berdasarkanpilihan
        if (pilihanFasilitas == 1) {
            fasilitasTambahan = "Sound System";
            biayaFasilitas = 50000;
        } else if (pilihanFasilitas == 2) {
            fasilitasTambahan = "Proyektor";
            biayaFasilitas = 100000;
        }
    }

    @Override //biaya hitung, menganti biaya  dari class induk
    public double hitungBiaya() {
        return (durasiSewa * tarifPerJam) + biayaFasilitas;
    }

    @Override// menampilkan info menambahkan  info yang akan di tambahkan
    public void tampilkanInfo() {
        //menjalankan printah cetak nama durasi,dan kursi dari class induk
        super.tampilkanInfo();
        //menampilkan class baru khusus untuk menampilkan fasilitas tambahan
        System.out.println("Fasilitas    : " + fasilitasTambahan);
    }
}
