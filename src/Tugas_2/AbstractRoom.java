package Tugas_2;

/**
 * Kelas abstrak yang menjadi dasar untuk tipe kamar hotel.
 * Menyimpan informasi umum seperti nomor kamar, tipe, harga, dan status ketersediaan.
 */
public abstract class AbstractRoom {
    protected int nomorKamar;
    protected String tipeKamar;
    protected double hargaPerMalam;
    protected boolean tersedia;

    /**
     * Konstruktor untuk membuat objek AbstractRoom.
     *
     * @param nomorKamar   Nomor kamar hotel.
     * @param tipeKamar    Jenis atau tipe kamar.
     * @param hargaPerMalam Harga per malam kamar.
     */
    public AbstractRoom(int nomorKamar, String tipeKamar, double hargaPerMalam) {
        this.nomorKamar = nomorKamar;
        this.tipeKamar = tipeKamar;
        this.hargaPerMalam = hargaPerMalam;
        this.tersedia = true;
    }

    /**
     * Method abstrak untuk menampilkan informasi kamar.
     * Harus diimplementasikan oleh subclass.
     */
    public void showRoomInfo() {
    }
}
