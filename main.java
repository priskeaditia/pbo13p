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
public class main {
    public static void main(String[] args) {
        //Scanner untuk membaca dari Syetem.in
        Scanner input = new Scanner(System.in);
        // menampilkan menu ke layar penguna
        System.out.println("=== SISTEM SEWA RUANGAN ===");
        System.out.println("1. Ruang Rapat Kecil");
        System.out.println("2. Ruang Rapat Besar");
        System.out.println("3. Ruang Aula");
        System.out.print("Pilihan: ");
        // menyimpan angka pilihan menu ke variabel
        int pil = input.nextInt();
        //menanyakan durasi sewa untuk semua jenis ruangan
        System.out.print("Durasi (jam): ");
        int durasi = input.nextInt();
        //polimorfisme mendeklarasi variabel sewa dengan tipe class indul
        //bisa menampung class anak manapun
        Ruang sewa = null;
        //Seitch case; menentukan objek yang akan dibuat berdasarkan pilihan
        switch(pil) {
            case 1:
                //meminta input kurdo dan buat objek RuangRapatKecil
                System.out.print("Jumlah Kursi: ");
                sewa = new RuangRapatKecil(durasi, input.nextInt());
                break;
            case 2:
                //minta input data kursi danpilih fasilitas tambahan
                System.out.print("Jumlah Kursi: ");
                int k = input.nextInt();
                System.out.print("Fasilitas (1.Sound / 2.Proyektor): ");
                // membuat objek RuangRapatBesar dengan data durasi ,kursi dan juga fasilitas
                sewa = new RuangRapatBesar(durasi, k, input.nextInt());
                break;
            case 3:
                // jika pilih 3;buat objek aula hanya butuh durasi saja
                sewa = new RuangAula(durasi);
                break;
        }

        if (sewa != null) { //agar program tidak eror
            System.out.println("\n--- HASIL PESANAN ---");
            //akan secara otomatis menjalankan metode milik class anak yang di pilih
            sewa.tampilkanInfo();
            //memangil biaya hitung ,yang hasil sesuai rumus yang di masisng masing jelas anak
            System.out.println("Total Bayar  : Rp " + sewa.hitungBiaya());
        }
    }
}

