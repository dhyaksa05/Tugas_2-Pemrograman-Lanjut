import java.util.*;

// Main Program
public class RestaurantOrderSystem {
    static Scanner scan = new Scanner(System.in);
    static List<Menu> daftarMenu = new ArrayList<>();

    public static void main(String[] args) {
        isiMenu();

        System.out.println("=== SISTEM PEMESANAN RESTORAN ===\n");

        System.out.print("Nama Pelanggan: ");
        String nama = scan.nextLine();

        System.out.print("No Meja: ");
        String meja = scan.nextLine();

        Nota nota = new Nota(nama, meja);

        boolean lagi = true;
        while (lagi) {
            tampilMenu();

            System.out.print("\nPilih kode menu: ");
            String kode = scan.nextLine();

            Menu menuDipilih = cariMenu(kode);
            if (menuDipilih == null) {
                System.out.println("Menu tidak ada!\n");
                continue;
            }

            System.out.print("Jumlah: ");
            int jumlah = scan.nextInt();
            scan.nextLine();

            Pesanan pesanan = new Pesanan(menuDipilih, jumlah);
            nota.tambahPesanan(pesanan);

            System.out.println("✓ Ditambahkan!\n");

            System.out.print("Pesan lagi? (y/n): ");
            lagi = scan.nextLine().equalsIgnoreCase("y");
        }

        nota.cetak();
    }

    static void isiMenu() {
        daftarMenu.add(new Menu("M1", "Nasi Goreng", 20000));
        daftarMenu.add(new Menu("M2", "Mie Ayam", 15000));
        daftarMenu.add(new Menu("M3", "Ayam Bakar", 25000));
        daftarMenu.add(new Menu("M4", "Soto Ayam", 18000));
        daftarMenu.add(new Menu("D1", "Es Teh", 5000));
        daftarMenu.add(new Menu("D2", "Es Jeruk", 7000));
        daftarMenu.add(new Menu("D3", "Jus Alpukat", 12000));
    }

    static void tampilMenu() {
        System.out.println("\n=== DAFTAR MENU ===");
        System.out.printf("%-5s %-20s %s\n", "Kode", "Nama", "Harga");
        System.out.println("-------------------------------------");
        for (Menu m : daftarMenu) {
            m.tampil();
        }
        System.out.println("-------------------------------------");
    }

    static Menu cariMenu(String kode) {
        for (Menu m : daftarMenu) {
            if (m.kode.equalsIgnoreCase(kode)) {
                return m;
            }
        }
        return null;
    }
}