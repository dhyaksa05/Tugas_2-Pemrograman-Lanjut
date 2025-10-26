Dokumentasi Class dan Method
1. CoffeeShop.java
   Deskripsi Class:
   Class utama yang menjalankan program coffee shop. Berfungsi sebagai entry point aplikasi dan menangani seluruh alur transaksi dari pengguna.
   Constants (Konstanta)
   javapublic static final int EXIT_OPTION = 0

Deskripsi: Konstanta untuk opsi keluar dari program
Tipe: int
Nilai: 0
Kegunaan: Digunakan untuk mengecek apakah user ingin menyelesaikan pesanan

javapublic static final int MIN_MENU = 1

Deskripsi: Konstanta untuk batas minimum pilihan menu
Tipe: int
Nilai: 1
Kegunaan: Validasi input minimum dari user

javapublic static final int MAX_MENU = 5

Deskripsi: Konstanta untuk batas maksimum pilihan menu
Tipe: int
Nilai: 5
Kegunaan: Validasi input maksimum dari user

Methods
public static void main(String[] args)

Deskripsi: Method utama yang menjalankan program coffee shop. Menampilkan menu, menerima input pengguna, menghitung total pembelian, dan memproses pembayaran.
Parameter:

args (String[]) - Array argumen command line (tidak digunakan)


Return Type: void
Fungsi:

Menginisialisasi Scanner untuk input
Memanggil initializeMenu() untuk membuat array menu
Menampilkan daftar menu minuman
Melakukan loop untuk menerima pesanan
Menghitung subtotal setiap pesanan
Menampilkan total harga
Memproses pembayaran dan menghitung kembalian
Menutup Scanner


Refactoring Applied:

Replace Magic Number with Symbolic Constant
Rename Variable (menuChoice untuk clarity)



private static MenuItem[] initializeMenu()

Deskripsi: Method untuk menginisialisasi array MenuItem yang berisi daftar menu minuman beserta harganya.
Parameter: Tidak ada
Return Type: MenuItem[] - Array yang berisi 5 objek MenuItem
Return Value: Array dengan menu:

Espresso (Rp 15.000)
Americano (Rp 18.000)
Cappuccino (Rp 22.000)
Latte (Rp 25.000)
Mocca (Rp 28.000)


Fungsi: Memisahkan logic inisialisasi menu dari method main untuk meningkatkan readability dan maintainability
Refactoring Applied: Extract Method


2. MenuItem.java
   Deskripsi Class:
   Class yang merepresentasikan item menu minuman di coffee shop. Class ini mewarisi (extends) class Product dan mengimplementasikan (implements) interface Purchasable.
   Inheritance: extends Product
   Interface: implements Purchasable
   Constructor
   MenuItem(String name, int price)

Deskripsi: Constructor untuk membuat objek MenuItem dengan nama dan harga
Parameter:

name (String) - Nama minuman yang akan dibuat
price (int) - Harga minuman dalam Rupiah


Fungsi: Menginisialisasi objek MenuItem dengan memanggil setter method setName() dan setPrice()
Contoh Penggunaan:

java  MenuItem espresso = new MenuItem("Espresso", 15000);
Methods
public void setName(String name)

Deskripsi: Method untuk mengatur/mengubah nama menu item
Parameter:

name (String) - Nama minuman yang akan diset


Return Type: void
Fungsi: Mengubah nilai attribute name yang diwarisi dari class Product
Akses: public - dapat dipanggil dari class lain

public void setPrice(int price)

Deskripsi: Method untuk mengatur/mengubah harga menu item
Parameter:

price (int) - Harga minuman dalam Rupiah


Return Type: void
Fungsi: Mengubah nilai attribute price yang diwarisi dari class Product
Akses: public - dapat dipanggil dari class lain


3. Product.java
   Deskripsi Class:
   Class parent (superclass) yang menyimpan informasi dasar produk. Class ini bersifat general dan dapat digunakan untuk berbagai jenis produk.
   Inheritance Role: Superclass untuk MenuItem
   Attributes (Fields)
   protected String name

Deskripsi: Menyimpan nama produk
Tipe Data: String
Access Modifier: protected - dapat diakses oleh subclass (MenuItem)
Encapsulation: Field ini di-encapsulate dengan protected modifier
Kegunaan: Menyimpan nama minuman

protected int price

Deskripsi: Menyimpan harga produk
Tipe Data: int
Access Modifier: protected - dapat diakses oleh subclass (MenuItem)
Encapsulation: Field ini di-encapsulate dengan protected modifier
Kegunaan: Menyimpan harga dalam Rupiah
Note: Menggunakan int sehingga tidak support harga desimal

Methods
public String getName()

Deskripsi: Getter method untuk mendapatkan nama produk
Parameter: Tidak ada
Return Type: String
Return Value: Nilai dari attribute name
Fungsi: Memberikan akses read-only ke attribute name dari luar class
Encapsulation Role: Bagian dari enkapsulasi - akses field melalui method
Akses: public - dapat dipanggil dari class manapun

public int getPrice()

Deskripsi: Getter method untuk mendapatkan harga produk
Parameter: Tidak ada
Return Type: int
Return Value: Nilai dari attribute price dalam Rupiah
Fungsi: Memberikan akses read-only ke attribute price dari luar class
Encapsulation Role: Bagian dari enkapsulasi - akses field melalui method
Akses: public - dapat dipanggil dari class manapun


4. Purchasable.java
   Deskripsi Class:
   Interface yang mendefinisikan kontrak (contract) untuk objek-objek yang dapat dibeli. Interface ini memastikan class yang mengimplementasinya memiliki method getName() dan getPrice().
   Type: Interface
   Implemented By: MenuItem
   Method Signatures
   String getName()

Deskripsi: Method signature untuk mendapatkan nama item yang dapat dibeli
Parameter: Tidak ada
Return Type: String
Return Value: Nama item
Implementation: Harus diimplementasikan oleh class yang implements interface ini
Fungsi: Menjamin setiap item yang dapat dibeli memiliki nama
Note: Ini adalah abstract method (tanpa body/implementasi)

int getPrice()

Deskripsi: Method signature untuk mendapatkan harga item yang dapat dibeli
Parameter: Tidak ada
Return Type: int
Return Value: Harga item dalam Rupiah
Implementation: Harus diimplementasikan oleh class yang implements interface ini
Fungsi: Menjamin setiap item yang dapat dibeli memiliki harga
Note: Ini adalah abstract method (tanpa body/implementasi)