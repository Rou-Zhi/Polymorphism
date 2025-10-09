public class Main {
    public static void main(String[] args) {
        Buku b = new Buku();

        double totalPembelian1 = b.hitungTotalPembelian(2);
        double totalPembelian2 = b.hitungTotalPembelian(5, 2);
        double totalPembelian3 = b.hitungTotalPembelian(3, 2);

        System.out.println("Total Pembelian 1: Rp " + totalPembelian1);
        System.out.println("Total Pembelian 2: Rp " + totalPembelian2);
        System.out.println("Total Pembelian 3: Rp " + totalPembelian3);
    }
}