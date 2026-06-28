package bagian3.kontak;

public class Kontak {
    // Atribut ditandai private agar aman (Encapsulation)
    private String nama;
    private String nomor;
    private String email; // Tambahan Latihan Mandiri

    // Constructor untuk membuat objek kontak baru
    public Kontak(String nama, String nomor, String email) {
        this.nama = nama;
        this.nomor = nomor;
        this.email = email;
    }

    // Getter untuk membaca atribut dari luar kelas
    public String getNama() {
        return nama;
    }

    public String getNomor() {
        return nomor;
    }

    public String getEmail() {
        return email;
    }

    // Mengubah objek menjadi satu baris teks dengan pemisah titik koma (;) untuk disimpan ke file
    public String keBaris() {
        return nama + ";" + nomor + ";" + email;
    }

    // Mengembalikan keterangan kontak untuk ditampilkan ke layar
    public String info() {
        return nama + " | " + nomor + " | " + email;
    }
}