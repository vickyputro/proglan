package Tugas_2;

/**
 * Record yang merepresentasikan permintaan pemesanan kamar hotel.
 *
 * @param namaTamu     Nama tamu yang akan memesan kamar.
 * @param kamar         Objek Room yang dipilih.
 * @param jumlahMalam   Lama menginap dalam satuan malam.
 */
public record BookingRequest(String namaTamu, Room kamar, int jumlahMalam) {
}