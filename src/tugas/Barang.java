package tugas;

public class Barang {
    private String nama;
    private double harga;
    private int stok;

    // Constructor untuk menginisialisasi data barang
    public Barang(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter agar atribut bisa dibaca dari class lain
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Mengubah data barang menjadi satu baris teks dengan pemisah semicolon (;)
    public String keBaris() {
        return nama + ";" + harga + ";" + stok;
    }

    // Mengembalikan informasi lengkap barang untuk ditampilkan ke layar
    public String info() {
        return nama + " (Harga: Rp " + harga + ", Stok: " + stok + ")";
    }
}