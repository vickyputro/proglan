package Tugas_2;

/**
 * Kelas yang merepresentasikan hotel dengan daftar kamar yang tersedia.
 * Menyediakan fitur untuk menampilkan daftar kamar dan mencari kamar berdasarkan nomor.
 */
public class Hotel {
    private Room[] daftarKamar;

    /**
     * Konstruktor untuk membuat hotel dengan 3 kamar default.
     */
    public Hotel() {
        daftarKamar = new Room[3];
        daftarKamar[0] = new Room(101, "Standar", 300000);
        daftarKamar[1] = new Room(102, "Deluxe", 500000);
        daftarKamar[2] = new Room(103, "Suite", 800000);
    }

    /**
     * Menampilkan daftar seluruh kamar hotel ke layar.
     */
    public void tampilkanDaftarKamar() {
        System.out.println("\n=== Daftar Kamar Hotel ===");
        for (AbstractRoom r : daftarKamar) {
            r.showRoomInfo();
        }
    }

    /**
     * Mencari kamar berdasarkan nomor kamar.
     *
     * @param nomorKamar nomor kamar yang dicari.
     * @return objek Room jika ditemukan, null jika tidak ada.
     */
    public Room cariKamar(int nomorKamar) {
        for (Room r : daftarKamar) {
            if (r.getNomorKamar() == nomorKamar) {
                return r;
            }
        }
        return null;
    }
}
