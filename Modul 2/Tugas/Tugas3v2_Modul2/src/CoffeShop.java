import java.util.Scanner;

class CoffeeShop {

    /**
     * Konstanta untuk opsi keluar dari program
     */
    public static final int EXIT_OPTION = 0;

    /**
     * Konstanta untuk pilihan menu minuman minimum
     */
    public static final int MIN_DRINK_MENU = 1;

    /**
     * Konstanta untuk pilihan menu minuman maksimum
     */
    public static final int MAX_DRINK_MENU = 5;

    /**
     * Konstanta untuk pilihan menu makanan minimum
     */
    public static final int MIN_SNACK_MENU = 1;

    /**
     * Konstanta untuk pilihan menu makanan maksimum
     */
    public static final int MAX_SNACK_MENU = 5;

    /**
     * Method utama untuk menjalankan program Coffee Shop.
     * Menampilkan menu minuman dan makanan ringan, menerima input pengguna,
     * menghitung total pembelian, dan memproses pembayaran.
     *
     * @param args argumen command line (tidak digunakan)
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MenuItem[] drinkMenu = initializeDrinkMenu();
        MenuItem[] snackMenu = initializeSnackMenu();

        int total = 0;

        System.out.println("===== SELAMAT DATANG DI COFFEE SHOP =====");
        System.out.println("\n===== MENU MINUMAN =====");
        for (int i = 0; i < drinkMenu.length; i++) {
            System.out.println((i + 1) + ". " + drinkMenu[i].getName() + " - Rp" + drinkMenu[i].getPrice());
        }

        System.out.println("\n===== MENU MAKANAN RINGAN =====");
        for (int i = 0; i < snackMenu.length; i++) {
            System.out.println((i + 1) + ". " + snackMenu[i].getName() + " - Rp" + snackMenu[i].getPrice());
        }

        while (true) {
            System.out.println("\n===== PILIH KATEGORI =====");
            System.out.println("1. Minuman");
            System.out.println("2. Makanan Ringan");
            System.out.println("0. Selesai");
            System.out.print("Pilihan: ");
            int category = sc.nextInt();

            if (category == EXIT_OPTION) {
                break;
            } else if (category == 1) {
                // Pilih minuman
                System.out.print("\nPilih menu minuman (1-5) atau 0 untuk kembali: ");
                int menuChoice = sc.nextInt();

                if (menuChoice == EXIT_OPTION) {
                    continue;
                } else if (menuChoice >= MIN_DRINK_MENU && menuChoice <= MAX_DRINK_MENU) {
                    MenuItem item = drinkMenu[menuChoice - 1];
                    System.out.print("Jumlah: ");
                    int quantity = sc.nextInt();
                    int subtotal = item.getPrice() * quantity;
                    total += subtotal;
                    System.out.println("✓ " + item.getName() + " x" + quantity + " = Rp" + subtotal);
                } else {
                    System.out.println("Pilihan tidak valid!");
                }
            } else if (category == 2) {
                // Pilih makanan ringan
                System.out.print("\nPilih menu makanan (1-5) atau 0 untuk kembali: ");
                int menuChoice = sc.nextInt();

                if (menuChoice == EXIT_OPTION) {
                    continue;
                } else if (menuChoice >= MIN_SNACK_MENU && menuChoice <= MAX_SNACK_MENU) {
                    MenuItem item = snackMenu[menuChoice - 1];
                    System.out.print("Jumlah: ");
                    int quantity = sc.nextInt();
                    int subtotal = item.getPrice() * quantity;
                    total += subtotal;
                    System.out.println("✓ " + item.getName() + " x" + quantity + " = Rp" + subtotal);
                } else {
                    System.out.println("Pilihan tidak valid!");
                }
            } else {
                System.out.println("Kategori tidak valid!");
            }
        }

        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Total Harga: Rp" + total);

        if (total > 0) {
            System.out.print("Uang yang dibayarkan: Rp");
            int amountPaid = sc.nextInt();

            if (amountPaid >= total) {
                int change = amountPaid - total;
                System.out.println("Kembalian: Rp" + change);
                System.out.println("\nTerima kasih telah berkunjung!");
            } else {
                System.out.println("Uang tidak cukup!");
            }
        } else {
            System.out.println("Anda tidak membeli apapun.");
        }

        sc.close();
    }

    /**
     * Inisialisasi array MenuItem untuk menu minuman coffee shop.
     * Method ini menerapkan refactoring technique "Extract Method" untuk
     * memisahkan logika inisialisasi menu dari method main.
     *
     * @return array MenuItem yang berisi menu minuman
     */
    private static MenuItem[] initializeDrinkMenu() {
        MenuItem[] menu = {
                new MenuItem("Espresso", 15000),
                new MenuItem("Americano", 18000),
                new MenuItem("Cappuccino", 22000),
                new MenuItem("Latte", 25000),
                new MenuItem("Mocca", 28000)
        };
        return menu;
    }

    /**
     * Inisialisasi array MenuItem untuk menu makanan ringan.
     *
     * @return array MenuItem yang berisi menu makanan ringan
     */
    private static MenuItem[] initializeSnackMenu() {
        MenuItem[] menu = {
                new MenuItem("Croissant", 12000),
                new MenuItem("Donut", 10000),
                new MenuItem("Cheese Cake", 20000),
                new MenuItem("Sandwich", 18000),
                new MenuItem("Cookies", 8000)
        };
        return menu;
    }
}