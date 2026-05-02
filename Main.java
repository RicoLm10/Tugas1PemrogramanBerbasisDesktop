import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//
        Scanner scanner = new Scanner(System.in);
        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
//
        Menu[] daftarMenu = new Menu[8];
        daftarMenu[0] = new Menu("Nasi Padang", 10000, "Makanan");
        daftarMenu[1] = new Menu("Ayam Goreng", 8000, "Makanan");
        daftarMenu[2] = new Menu("Ayam Bakar", 9000, "Makanan");
        daftarMenu[3] = new Menu("Krupuk Kulit", 5000, "Makanan");
        daftarMenu[4] = new Menu("Teh", 3000, "Minuman");
        daftarMenu[5] = new Menu("Es Teh", 5000, "Minuman");
        daftarMenu[6] = new Menu("Es Jeruk", 7000, "Minuman");
        daftarMenu[7] = new Menu("Kopi Hitam", 3000, "Minuman");
//
        System.out.println("=== MENU MAKANAN ===");
        System.out.println("1. " + daftarMenu[0].getNama() + " - Rp " + nf.format(daftarMenu[0].getHarga()));
        System.out.println("2. " + daftarMenu[1].getNama() + " - Rp " + nf.format(daftarMenu[1].getHarga()));
        System.out.println("3. " + daftarMenu[2].getNama() + " - Rp " + nf.format(daftarMenu[2].getHarga()));
        System.out.println("4. " + daftarMenu[3].getNama() + " - Rp " + nf.format(daftarMenu[3].getHarga()));

        System.out.println("=== MENU MINUMAN ===");
        System.out.println("5. " + daftarMenu[4].getNama() + " - Rp " + nf.format(daftarMenu[4].getHarga()));
        System.out.println("6. " + daftarMenu[5].getNama() + " - Rp " + nf.format(daftarMenu[5].getHarga()));
        System.out.println("7. " + daftarMenu[6].getNama() + " - Rp " + nf.format(daftarMenu[6].getHarga()));
        System.out.println("8. " + daftarMenu[7].getNama() + " - Rp " + nf.format(daftarMenu[7].getHarga()));

        System.out.print("Pilih menu 1: ");
        int pilih1 = scanner.nextInt();
        System.out.print("Jumlah: ");
        int jumlah1 = scanner.nextInt();

        System.out.print("Pilih menu 2: ");
        int pilih2 = scanner.nextInt();
        System.out.print("Jumlah: ");
        int jumlah2 = scanner.nextInt();

        System.out.print("Pilih menu 3: ");
        int pilih3 = scanner.nextInt();
        System.out.print("Jumlah: ");
        int jumlah3 = scanner.nextInt();

        System.out.print("Pilih menu 4: ");
        int pilih4 = scanner.nextInt();
        System.out.print("Jumlah: ");
        int jumlah4 = scanner.nextInt();

        int subtotal = 0;
        int totalMinuman = 0;

        int total1 = 0, total2 = 0, total3 = 0, total4 = 0;
//
        if (pilih1 >= 1 && pilih1 <= 8 && jumlah1 > 0) {
            total1 = daftarMenu[pilih1 - 1].getHarga() * jumlah1;
            subtotal += total1;
            if ("Minuman".equals(daftarMenu[pilih1 - 1].getKategori())) {
                totalMinuman += total1;
            }
        }

        if (pilih2 >= 1 && pilih2 <= 8 && jumlah2 > 0) {
            total2 = daftarMenu[pilih2 - 1].getHarga() * jumlah2;
            subtotal += total2;
            if ("Minuman".equals(daftarMenu[pilih2 - 1].getKategori())) {
                totalMinuman += total2;
            }
        }

        if (pilih3 >= 1 && pilih3 <= 8 && jumlah3 > 0) {
            total3 = daftarMenu[pilih3 - 1].getHarga() * jumlah3;
            subtotal += total3;
            if ("Minuman".equals(daftarMenu[pilih3 - 1].getKategori())) {
                totalMinuman += total3;
            }
        }

        if (pilih4 >= 1 && pilih4 <= 8 && jumlah4 > 0) {
            total4 = daftarMenu[pilih4 - 1].getHarga() * jumlah4;
            subtotal += total4;
            if ("Minuman".equals(daftarMenu[pilih4 - 1].getKategori())) {
                totalMinuman += total4;
            }
        }

        String minumanGratis = "";
        int hargaMinumanGratis = 0;
//
        if (totalMinuman > 50000) {
            System.out.println("\nSELAMAT! Anda mendapat 1 minuman gratis!");
            System.out.println("1. " + daftarMenu[4].getNama());
            System.out.println("2. " + daftarMenu[5].getNama());
            System.out.println("3. " + daftarMenu[6].getNama());
            System.out.println("4. " + daftarMenu[7].getNama());

            System.out.print("Pilih (1-4): ");
            int pilihGratis = scanner.nextInt();

            if (pilihGratis == 1) {
                minumanGratis = daftarMenu[4].getNama();
                hargaMinumanGratis = daftarMenu[4].getHarga();
            } else if (pilihGratis == 2) {
                minumanGratis = daftarMenu[5].getNama();
                hargaMinumanGratis = daftarMenu[5].getHarga();
            } else if (pilihGratis == 3) {
                minumanGratis = daftarMenu[6].getNama();
                hargaMinumanGratis = daftarMenu[6].getHarga();
            } else if (pilihGratis == 4) {
                minumanGratis = daftarMenu[7].getNama();
                hargaMinumanGratis = daftarMenu[7].getHarga();
            }
        }

        double diskon = subtotal > 100000 ? 0.10 : 0.0;
        double diskonAmount = subtotal * diskon;

        double subtotalSetelahPromo = subtotal - diskonAmount - hargaMinumanGratis;
        double pajak = subtotalSetelahPromo * 0.10;
        int biayaPelayanan = 20000;
//
        double totalAkhir = subtotalSetelahPromo + pajak + biayaPelayanan;

        System.out.println("\n=== STRUK ===");

        if (total1 > 0)
            System.out.println(daftarMenu[pilih1 - 1].getNama() + " x " + jumlah1 + " = Rp " + nf.format(total1));
        if (total2 > 0)
            System.out.println(daftarMenu[pilih2 - 1].getNama() + " x " + jumlah2 + " = Rp " + nf.format(total2));
        if (total3 > 0)
            System.out.println(daftarMenu[pilih3 - 1].getNama() + " x " + jumlah3 + " = Rp " + nf.format(total3));
        if (total4 > 0)
            System.out.println(daftarMenu[pilih4 - 1].getNama() + " x " + jumlah4 + " = Rp " + nf.format(total4));

        System.out.println("-------------------");
        System.out.println("Subtotal: Rp " + nf.format(subtotal));

        if (diskon > 0)
            System.out.println("Diskon: Rp " + nf.format((int) diskonAmount));

        if (!minumanGratis.equals(""))
            System.out.println("Gratis " + minumanGratis + " (-Rp " + nf.format(hargaMinumanGratis) + ")");
            System.out.println("Pajak: Rp " + nf.format((int) pajak));
            System.out.println("Biaya Pelayanan: Rp " + nf.format(biayaPelayanan));
            System.out.println("Total Akhir: Rp " + nf.format((int) totalAkhir));

        scanner.close();
    }
}