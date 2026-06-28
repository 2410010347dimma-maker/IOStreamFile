package bagian2.bacatulis;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class LatihanMandiri2 {
    public static void main(String[] args) {
        
        // 1. Menulis 5 nama hari ke dalam berkas hari.txt dan membacanya kembali
        String[] hariAwal = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"}; 
        
        System.out.println("=== 1. Menulis & Membaca 5 Hari Awal ===");
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt"))) {
            for (String h : hariAwal) { 
                penulis.println(h); 
            }
            System.out.println("Berhasil menulis 5 nama hari.");
        } catch (IOException e) { 
            System.out.println("Gagal menulis: " + e.getMessage());
        }
        
        // Membaca dan menampilkan ke layar
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) { 
            String baris; 
            while ((baris = pembaca.readLine()) != null) { 
                System.out.println(baris); 
            }
        } catch (IOException e) { 
            System.out.println("Gagal membaca: " + e.getMessage()); 
        }
        
        System.out.println("\n=== 2. Menambah (Append) 2 Hari Lagi ===");
        // 2. Menambah (append) 2 nama hari lagi tanpa menghapus isi sebelumnya
        try (PrintWriter penulisAppend = new PrintWriter(new FileWriter("hari.txt", true))) {
            penulisAppend.println("Sabtu");
            penulisAppend.println("Minggu");
            System.out.println("Berhasil menambahkan Sabtu dan Minggu.");
        } catch (IOException e) {
            System.out.println("Gagal menambah data: " + e.getMessage());
        }
        
        // Menampilkan kembali seluruh isinya setelah di-append
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            String baris;
            while ((baris = pembaca.readLine()) != null) {
                System.out.println(baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca: " + e.getMessage());
        }
        
        System.out.println("\n=== 3. Menghitung Total Baris ===");
        // 3. Membaca berkas hari.txt lalu menghitung berapa banyak baris di dalamnya
        int jumlah = 0; 
        try (BufferedReader pembacaHitung = new BufferedReader(new FileReader("hari.txt"))) { 
            while (pembacaHitung.readLine() != null) { 
                jumlah++; 
            } 
            System.out.println("Jumlah total baris di hari.txt: " + jumlah); 
        } catch (IOException e) { 
            System.out.println("Gagal membaca: " + e.getMessage()); 
        }
    }
}