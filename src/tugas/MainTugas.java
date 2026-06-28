package tugas;

// Nama: Dimma
// NPM : 2410010347

public class MainTugas {
    public static void main(String[] args) {
        // 1. Menyimpan daftar nama kategori dalam array String ukuran tetap (minimal 3)
        String[] kategori = {"Elektronik", "Pakaian", "Makanan"};
        System.out.println("=== Kategori Barang Toko ===");
        for (String kat : kategori) {
            System.out.println("- " + kat);
        }
        System.out.println();

        // 2. Membuat objek Gudang pertama dan menambah minimal 5 barang berbeda
        Gudang gudangUtama = new Gudang("barang.txt");
        gudangUtama.tambahBarang(new Barang("Laptop Asus", 8500000, 5));
        gudangUtama.tambahBarang(new Barang("Mouse Wireless", 150000, 15));
        gudangUtama.tambahBarang(new Barang("Keyboard Mekanik", 450000, 8));
        gudangUtama.tambahBarang(new Barang("Headset Gaming", 600000, 10));
        gudangUtama.tambahBarang(new Barang("Monitor LED", 1800000, 4));

        System.out.println("=== Menyimpan Data Barang Awal ===");
        gudangUtama.tampilkanSemua();
        gudangUtama.simpanKeBerkas();
        System.out.println();

        // 3. Membuat objek Gudang baru, memuat data dari berkas, dan hitung total nilainya
        Gudang gudangBaru = new Gudang("barang.txt");
        System.out.println("=== Memuat Ulang Data Pada Objek Gudang Baru ===");
        gudangBaru.muatDariBerkas();
        gudangBaru.tampilkanSemua();
        
        // Menampilkan total nilai persediaan gudang
        System.out.println("\nTotal Nilai Persediaan di Gudang: Rp " + gudangBaru.totalNilai());
    }
}