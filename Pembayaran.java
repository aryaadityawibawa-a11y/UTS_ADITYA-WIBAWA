public abstract class Pembayaran {
    String nama;
    String pembayaranlewat;
    public Pembayaran(String nama, String pembayaranlewat) {
        this.nama = nama;
        this.pembayaranlewat = pembayaranlewat;

        public void get(String nama, String pembayaranlewat){
            System.out.println("Pembayaran berhasil dilakukan oleh " + nama + " dengan metode pembayaran " + pembayaranlewat);
            
        }
    }

}