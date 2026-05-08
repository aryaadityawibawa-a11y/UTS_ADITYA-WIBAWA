public class Tunai extends Pembayaran {
    public Tunai(String nama, String pembayaranlewat) {
        super(nama, pembayaranlewat);
        int jumlah uang;

        public void double kembalian(int jumlah uang, int total pembayaran){
            int kembalian = jumlah uang - total pembayaran;
            System.out.println("Kembalian yang diberikan kepada " + nama + " adalah " + kembalian);
        }
    }
}