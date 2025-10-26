// Class Menu
class Menu {
    String kode;
    String nama;
    int harga;

    public Menu(String kode, String nama, int harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    void tampil() {
        System.out.printf("%-5s %-20s Rp %,8d\n", kode, nama, harga);
    }
}
