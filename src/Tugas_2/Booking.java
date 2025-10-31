package Tugas_2;

/**
 * Kelas yang merepresentasikan proses pemesanan kamar hotel.
 * Berisi informasi tamu, kamar yang dipesan, dan durasi menginap.
 */
public class Booking {
    private final String namaTamu;
    private final Room kamar;
    private final int jumlahMalam;

    /**
     * Konstruktor untuk membuat objek Booking dari BookingRequest.
     *
     * @param bookingRequest data permintaan pemesanan.
     */
    public Booking(BookingRequest bookingRequest) {
        this.namaTamu = bookingRequest.namaTamu();
        this.kamar = bookingRequest.kamar();
        this.jumlahMalam = bookingRequest.jumlahMalam();
    }

    /**
     * Menghitung total biaya menginap berdasarkan harga kamar dan jumlah malam.
     *
     * @return total biaya dalam satuan rupiah.
     */
    public double hitungTotal() {
        return getKamar().getHargaPerMalam() * getJumlahMalam();
    }

    /**
     * Mendapatkan nama tamu.
     *
     * @return nama tamu.
     */
    public String getNamaTamu() {
        return namaTamu;
    }

    /**
     * Mendapatkan kamar yang dipesan.
     *
     * @return objek Room.
     */
    public Room getKamar() {
        return kamar;
    }

    /**
     * Mendapatkan jumlah malam menginap.
     *
     * @return jumlah malam.
     */
    public int getJumlahMalam() {
        return jumlahMalam;
    }
}

