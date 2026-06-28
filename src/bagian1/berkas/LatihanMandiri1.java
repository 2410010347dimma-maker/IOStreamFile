package bagian1.berkas;

import java.io.File;
import java.io.IOException;

public class LatihanMandiri1 {
    public static void main(String[] args) {
        // 1. Membuat objek File yang menunjuk laporan.txt dan menampilkan info ukurannya
        File fileLaporan = new File("laporan.txt");
        if (fileLaporan.exists()) {
            System.out.println("Berkas laporan.txt ada, ukuran: " + fileLaporan.length() + " byte");
        } else {
            System.out.println("Berkas laporan.txt tidak ditemukan.");
        }

        System.out.println("-----------------------------------");

        // 2. Membuat sebuah folder baru bernama arsip menggunakan method mkdir()
        File folderArsip = new File("arsip");
        if (folderArsip.mkdir()) {
            System.out.println("Folder 'arsip' berhasil dibuat!");
        } else {
            System.out.println("Folder 'arsip' gagal dibuat (atau sudah ada sebelumnya).");
        }

        System.out.println("-----------------------------------");

        // 3. Membuat file sementara.txt, cek status, hapus, lalu cek status lagi
        File fileSementara = new File("sementara.txt");
        try {
            if (fileSementara.createNewFile()) {
                System.out.println("Sebelum dihapus, apakah ada? " + fileSementara.exists());
                
                if (fileSementara.delete()) {
                    System.out.println("Berkas sementara.txt berhasil dihapus.");
                    System.out.println("Sesudah dihapus, apakah ada? " + fileSementara.exists());
                } else {
                    System.out.println("Gagal menghapus berkas.");
                }
            }
        } catch (IOException e) {
            System.out.println("Kesalahan IO: " + e.getMessage());
        }
    }
}