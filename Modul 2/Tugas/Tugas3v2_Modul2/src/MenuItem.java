public class MenuItem extends Product implements Purchasable {
    /**
     * Constructor untuk membuat objek MenuItem.
     *
     * @param name nama minuman
     * @param price harga minuman dalam Rupiah
     */
    MenuItem(String name, int price) {
            this.setName(name);
            this.setPrice(price);
        }
    /**
     * Mengatur nama menu item.
     *
     * @param name nama minuman yang akan diset
     */
    public void setName(String name) {
            this.name = name;
        }
    /**
     * Mengatur harga menu item.
     *
     * @param price harga minuman dalam Rupiah
     */
    public void setPrice(int price) {
            this.price = price;
        }
    }

