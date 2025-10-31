# Program Pemesanan Kamar Hotel (Tugas 2)

Program ini dibuat menggunakan **Java OOP** untuk mensimulasikan sistem pemesanan kamar hotel.
Menerapkan konsep **abstraksi**, **enkapsulasi**, **inheritance**, **interface**, dan **record**.

---

## Struktur Package
AbstractRoom.java
Booking.java 
BookingRequest.java
Displayable.java
Hotel.java
Room.java

---

##  Deskripsi Kelas

| Kelas | Deskripsi |
|-------|------------|
| `Displayable` | Interface dengan satu method `showRoomInfo()` untuk menampilkan informasi kamar. |
| `AbstractRoom` | Kelas abstrak berisi atribut dasar kamar hotel (nomor, tipe, harga, status). |
| `Room` | Kelas konkret yang mewarisi `AbstractRoom` dan mengimplementasikan `Displayable`. |
| `Hotel` | Menyimpan daftar kamar hotel, menampilkan semua kamar, dan mencari kamar berdasarkan nomor. |
| `BookingRequest` | Record untuk menampung data pemesanan (nama tamu, kamar, dan jumlah malam). |
| `Booking` | Mengelola pemesanan kamar, menghitung total biaya, dan menyimpan informasi tamu. |

---

## Konsep OOP yang Digunakan

| Konsep | Implementasi |
|--------|---------------|
| **Abstraksi** | Kelas `AbstractRoom` menyembunyikan detail implementasi kamar. |
| **Enkapsulasi** | Atribut kelas disembunyikan menggunakan `private` dan `protected`. |
| **Inheritance** | Kelas `Room` mewarisi `AbstractRoom`. |
| **Polimorfisme** | Pemanggilan `showRoomInfo()` bisa dilakukan melalui referensi `AbstractRoom`. |
| **Interface** | `Displayable` mendefinisikan kontrak perilaku untuk kelas yang bisa ditampilkan. |
| **Record** | `BookingRequest` menyimpan data pemesanan secara ringkas dan immutable. |

---

## Cara Menggunakan Program

1. Buat objek `Hotel`.
2. Tampilkan daftar kamar dengan `tampilkanDaftarKamar()`.
3. Gunakan `cariKamar()` untuk memilih kamar.
4. Buat `BookingRequest` dan gunakan untuk membuat objek `Booking`.
5. Hitung total biaya dengan `hitungTotal()`.

### Contoh
```java
public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        hotel.tampilkanDaftarKamar();

        Room kamar = hotel.cariKamar(102);
        BookingRequest req = new BookingRequest("Vicky", kamar, 3);
        Booking booking = new Booking(req);

        System.out.printf("Total biaya untuk %s: Rp %.2f%n", booking.getNamaTamu(), booking.hitungTotal());
    }
}
