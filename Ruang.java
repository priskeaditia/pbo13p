/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ruangrapat.java;
import java.util.Scanner;
/**
 *
 * @author Lenovo
 */
public class Ruang {
    protected String namaRuang;
    protected int durasiSewa;
    protected double tarifPerJam;
    protected int jumlahKursi;
//Constructor mengisikan data
    public Ruang(String namaRuang, int durasiSewa, double tarifPerJam, int jumlahKursi) {
        this.namaRuang = namaRuang;
        this.durasiSewa = durasiSewa;
        this.tarifPerJam = tarifPerJam;
        this.jumlahKursi = jumlahKursi;
    }
//Metode untuk menghitung biaya
    public double hitungBiaya() {
        return durasiSewa * tarifPerJam;
    }
//Method untuk menampilkan data 
    public void tampilkanInfo() {
        System.out.println("Nama Ruang   : " + namaRuang);
        System.out.println("Durasi Sewa  : " + durasiSewa + " jam");
        //memangil hutung biaya() dalam tampilan info
        System.out.println("Jumlah Kursi : " + jumlahKursi);
    }
}

