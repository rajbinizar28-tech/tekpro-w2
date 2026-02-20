public class Restaurant {

    private String[] nama_makanan;
    private double[] harga_makanan;
    private int[] stok;
    private int id = 0;

    public Restaurant() {
        nama_makanan = new String[10];
        harga_makanan = new double[10];
        stok = new int[10];
    }

    public void tambahMenuMakanan(String nama, double harga, int stokAwal) {
        if (id >= nama_makanan.length) {
            System.out.println("Menu penuh");
            return;
        }

        nama_makanan[id] = nama;
        harga_makanan[id] = harga;
        setStok(id, stokAwal);
        id++;
    }

    public void tampilMenuMakanan() {
        for (int i = 0; i < id; i++) {
            if (!isOutOfStock(i)) {
                System.out.println(
                        nama_makanan[i] + " [" + stok[i] + "] Rp. " + harga_makanan[i]
                );
            }
        }
    }

    private boolean isOutOfStock(int index) {
        return stok[index] == 0;
    }

    public void pesanMenu(String nama, int jumlah) {
        for (int i = 0; i < id; i++) {
            if (nama_makanan[i].equalsIgnoreCase(nama)) {

                if (stok[i] >= jumlah) {
                    setStok(i, stok[i] - jumlah);
                    System.out.println("Pesanan berhasil");
                } else {
                    System.out.println("Stok tidak mencukupi");
                }
                return;
            }
        }
        System.out.println("Menu tidak ada");
    }

    public int getStok(int index) {
        return stok[index];
    }

    public void setStok(int index, int stokBaru) {
        if (stokBaru >= 0) {
            stok[index] = stokBaru;
        } else {
            System.out.println("Stok tidak boleh negatif");
        }
    }
}
