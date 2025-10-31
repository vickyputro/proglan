import java.util.ArrayList;
import java.util.Scanner;

// ===== CLASS MODEL =====
class MenuMakanan {
    String nama;
    double harga;

    MenuMakanan(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }
}

// ===== CLASS PESANAN =====
class Pesanan {
    MenuMakanan menu;
    int jumlah;

    Pesanan(MenuMakanan menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    double hitungSubtotal() {
        return menu.harga * jumlah;
    }
}

// ===== PROGRAM UTAMA =====
public class NotaRestoran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Daftar menu
        ArrayList<MenuMakanan> daftarMenu = new ArrayList<>();
        daftarMenu.add(new MenuMakanan("Nasi Goreng", 12000));
        daftarMenu.add(new MenuMakanan("Mie Ayam", 10000));
        daftarMenu.add(new MenuMakanan("Es Teh", 3000));
        daftarMenu.add(new MenuMakanan("Es Jeruk", 5000));

        // Simpan pesanan
        ArrayList<Pesanan> daftarPesanan = new ArrayList<>();

        System.out.println("=== MENU RESTORAN ===");
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.println((i + 1) + ". " + daftarMenu.get(i).nama + " - Rp " + daftarMenu.get(i).harga);
        }

        // Input pesanan
        char lagi;
        do {
            System.out.print("Pilih nomor menu: ");
            int pilih = input.nextInt();
            System.out.print("Jumlah: ");
            int jml = input.nextInt();
            daftarPesanan.add(new Pesanan(daftarMenu.get(pilih - 1), jml));

            System.out.print("Tambah pesanan lagi? (y/n): ");
            lagi = input.next().charAt(0);
        } while (lagi == 'y' || lagi == 'Y');

        // Hitung total
        double total = 0;
        System.out.println("\n=== NOTA PEMESANAN ===");
        for (Pesanan p : daftarPesanan) {
            System.out.println(p.menu.nama + " x" + p.jumlah + " = Rp " + p.hitungSubtotal());
            total += p.hitungSubtotal();
        }

        // Misalnya kita punya diskon 10% jika total > 50000
        double diskon = (total > 50000) ? total * 0.10 : 0;
        double totalBayar = total - diskon;


        System.out.println();
        System.out.println("Total        : Rp " + total);
        System.out.println("Diskon       : Rp " + diskon);
        System.out.println("Total Bayar  : Rp " + totalBayar);
        System.out.println("============================");
        System.out.println("Terima kasih telah memesan!");

        input.close();
    }
}
