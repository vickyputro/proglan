package Tugas_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Hotel hotel = new Hotel();

        System.out.println("=== Program Pemesanan Kamar Hotel ===");
        tampilanHeader(hotel);

        System.out.print("\nMasukkan nama tamu: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nomor kamar yang ingin dipesan: ");
        int nomor = input.nextInt();

        Room kamar = hotel.cariKamar(nomor);
        if (kamar == null) {
            System.out.println("Kamar tidak ditemukan!");
            return;
        }

        if (!kamar.isTersedia()) {
            System.out.println("Kamar sudah dipesan!");
            return;
        }

        System.out.print("Berapa malam akan menginap: ");
        int malam = input.nextInt();

        Booking booking = new Booking(new BookingRequest(nama, kamar, malam));
        kamar.setTersedia(false);

        booking.getKamar().tampilkanDetail(booking);
        System.out.println("\nPemesanan berhasil! Terima kasih telah memesan di Hotel Kami.");
    }

    private static void tampilanHeader(Hotel hotel) {
        hotel.tampilkanDaftarKamar();
    }
}

