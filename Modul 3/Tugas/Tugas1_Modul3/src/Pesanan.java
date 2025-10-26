// Class Pesanan
class Pesanan {
    Menu menu;
    int jumlah;

    public Pesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    // Custom Live Template: calc - perhitungan subtotal
    int hitungSubtotal() {
        int harga = menu.harga;
        int qty = jumlah;
        int subtotal = harga * qty;
        return subtotal;
    }
}
