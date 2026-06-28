package bagian3.kontak;

public class MainKontak {
    public static void main(String[] args) {
        // 1. Membuat objek BukuKontak pertama dan mengisinya dengan data awal
        BukuKontak buku = new BukuKontak("kontak.txt");
        buku.tambahKontak(new Kontak("Andi", "0811111", "andi@email.com"));
        buku.tambahKontak(new Kontak("Budi", "0822222", "budi@email.com"));
        buku.tambahKontak(new Kontak("Citra", "0833333", "citra@email.com"));

        System.out.println("=== KONDISI AWAL ===");
        buku.tampilkanSemua();
        buku.simpanKeBerkas();

        System.out.println("\n=== MENGUJI LATIHAN MANDIRI (CARI & HAPUS) ===");
        // Uji Pencarian Kontak (Latihan Mandiri 1)
        buku.cariKontak("Budi");
        
        // Uji Penghapusan Kontak (Latihan Mandiri 3)
        buku.hapusKontak("Andi");

        System.out.println("\n=== MEMBUAT OBJEK BARU & MEMUAT DARI FILE ===");
        // 2. Membuat objek BukuKontak baru yang kosong untuk membuktikan data tersimpan di file
        BukuKontak bukuLain = new BukuKontak("kontak.txt");
        bukuLain.muatDariBerkas();
        bukuLain.tampilkanSemua();
        System.out.println("Jumlah kontak di objek baru: " + bukuLain.jumlahKontak());
    }
}