public class Product {
    // Encapsulate Field
    /**
     * Nama produk (protected untuk akses oleh subclass)
     */
    protected String name;

    /**
     * Harga produk dalam Rupiah (protected untuk akses oleh subclass)
     */
    protected int price;

    /**
     * Mendapatkan nama produk.
     *
     * @return nama produk
     */
    public String getName() {
        return name;
    }

    /**
     * Mendapatkan harga produk.
     *
     * @return harga produk dalam Rupiah
     */
    public int getPrice() {
        return price;
    }
}
