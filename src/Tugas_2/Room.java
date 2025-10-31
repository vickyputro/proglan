package Tugas_2;

/**
 * Kelas konkrit yang merepresentasikan kamar hotel.
 * Mewarisi dari AbstractRoom dan mengimplementasikan interface Displayable.
 */
public class Room extends AbstractRoom implements Displayable {

    /**
     * Membuat objek Room baru.
     *
     * @param nomorKamar   Nomor kamar hotel.
     * @param tipeKamar    Jenis kamar.
     * @param hargaPerMalam Harga per malam kamar.
     */
    public Room(int nomorKamar, String tipeKamar, double hargaPerMalam) {
        super(nomorKamar, tipeKamar, hargaPerMalam);
    }

    /**
     * Mendapatkan nomor kamar.
     *
     * @return nomor kamar hotel.
     */
    public int getNomorKamar() {
        return nomorKamar;
    }

    /**
     * Mendapatkan harga per malam kamar.
     *
     * @return harga per malam.
     */
    public String getTipeKamar() {
        return tipeKamar;
    }

    public double getHargaPerMalam() {
        return hargaPerMalam;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    /**
     * Menampilkan informasi kamar seperti nomor, tipe, harga, dan status.
     */
    @Override
    public void showRoomInfo() {
        System.out.println("Kamar " + nomorKamar + " | Tipe: " + tipeKamar +
                " | Harga: Rp" + String.format("%.2f", hargaPerMalam) +
                " | Status: " + (tersedia ? "Tersedia" : "Dipesan"));
    }

    public void tampilkanDetail(Booking booking) {
        System.out.println("\n=== Detail Pemesanan ===");
        System.out.println("Nama Tamu   : " + booking.getNamaTamu());
        System.out.println("Nomor Kamar : " + getNomorKamar());
        System.out.println("Tipe Kamar  : " + getTipeKamar());
        System.out.println("Lama Inap   : " + booking.getJumlahMalam() + " malam");
        System.out.println("Total Bayar : Rp" + String.format("%.2f", booking.hitungTotal()));
    }
}
