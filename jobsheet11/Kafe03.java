package jobsheet11;
import java.util.Scanner;

public class Kafe03 {

    public static int hitungTotalHarga03(int pilihanMenu, int banyakItem) {

        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        return hargaItems[pilihanMenu - 1] * banyakItem;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {

        int diskon = 0;

        if (kodePromo.equals("DISKON50")) {
            diskon += total * 50 / 100;

        } else if (kodePromo.equals("DISKON30")) {
            diskon += total * 30 / 100;

        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += total * 10 / 100;
        }

        return diskon;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalBayar = 0;
        int pilihanMenu;

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("0. Selesai");

        do {
            System.out.print("\nPilih menu: ");
            pilihanMenu = sc.nextInt();

            if (pilihanMenu >= 1 && pilihanMenu <= 6) {

                System.out.print("Jumlah item: ");
                int banyakItem = sc.nextInt();

                totalBayar += hitungTotalHarga03(pilihanMenu, banyakItem);

            } else if (pilihanMenu != 0) {

                System.out.println("Menu tidak tersedia");

            }

        } while (pilihanMenu != 0);

        System.out.println("\nTotal keseluruhan: Rp " + totalBayar);

        sc.close();

    }
    
}