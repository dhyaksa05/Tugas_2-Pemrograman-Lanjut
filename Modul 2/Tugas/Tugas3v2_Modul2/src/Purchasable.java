/**
 * Interface untuk objek yang dapat dibeli.
 * Mendefinisikan method yang harus diimplementasikan oleh class
 * yang merepresentasikan item yang dapat dibeli.
 */
public interface Purchasable {
    /**
     * Mendapatkan nama item yang dapat dibeli.
     *
     * @return nama item
     */
    String getName();

    /**
     * Mendapatkan harga item yang dapat dibeli.
     *
     * @return harga item dalam Rupiah
     */
    int getPrice();
}