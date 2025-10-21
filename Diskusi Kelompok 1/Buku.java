public class Buku {
    private static double hargaFisik = 100000;
    private static double hargaEBook = 75000;

    public double hitungTotalPembelian(int jumlahFisik, int jumlahEBook) {
        return (hargaFisik * jumlahFisik) + (hargaEBook * jumlahEBook);
    }

    public double hitungTotalPembelian(int jumlahFisik) {
        return (hargaFisik * jumlahFisik);
    }
}
