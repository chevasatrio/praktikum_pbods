package classes;

// Satu baris tabel barang = satu objek Barang
public class Barang {

    private final int id;
    private final String nama;

    public Barang(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }
}
