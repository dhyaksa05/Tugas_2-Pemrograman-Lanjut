import java.util.ArrayList;
import java.util.List;

// Class Nota
class Nota {
    String namaPelanggan;
    String noMeja;
    List<Pesanan> listPesanan = new ArrayList<>();

    public Nota(String nama, String meja) {
        this.namaPelanggan = nama;
        this.noMeja = meja;
    }

    void tambahPesanan(Pesanan p) {
        listPesanan.add(p);
    }

    int hitungTotal() {
        int total = 0;
        for (Pesanan p : listPesanan) {
            int harga = p.menu.harga;
            int jumlah = p.jumlah;
            int subtotal = harga * jumlah;
            total += subtotal;
        }
        return total;
    }


    int hitungPajak() {
        int total = hitungTotal();
        int persen = 10;
        int pajak = total * persen / 100;
        return pajak;
    }


    int hitungGrandTotal() {
        int total = hitungTotal();
                int pajak = hitungPajak();
                int grandTotal = total + pajak;
                return grandTotal;
    }

    void cetak() {
        System.out.println("\n========================================");
        System.out.println("      RESTORAN SEDERHANA");
        System.out.println("========================================");
        System.out.println("Nama    : " + namaPelanggan);
        System.out.println("No Meja : " + noMeja);
        System.out.println("========================================");
        System.out.println("PESANAN:");

        for (Pesanan p : listPesanan) {
            System.out.printf("%-20s %2d x Rp %,8d = Rp %,10d\n",
                    p.menu.nama, p.jumlah, p.menu.harga, p.hitungSubtotal());
        }

        System.out.println("========================================");
        System.out.printf("Subtotal        : Rp %,10d\n", hitungTotal());
        System.out.printf("Pajak 10%%       : Rp %,10d\n", hitungPajak());
        System.out.println("========================================");
        System.out.printf("TOTAL BAYAR     : Rp %,10d\n", hitungGrandTotal());
        System.out.println("========================================\n");
    }
}
