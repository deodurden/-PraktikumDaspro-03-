package jobsheet11.tugas;
import java.util.Scanner;

public class RekapLaundryNoAbsen {

    static Scanner input = new Scanner(System.in);

    
    static void inputLayanan(String[] layanan, int[] harga) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.nextLine();

            System.out.print("Harga per kg: Rp ");
            harga[i] = input.nextInt();
            input.nextLine();
        }
    }

    
    static void inputData(int[][] data, String[] layanan) {
        System.out.println("\n========== INPUT BERAT CUCIAN ==========");

        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat Hari ke-" + (j + 1) + ": ");
                data[i][j] = input.nextInt();
            }
        }
    }

    
    static void tampilData(int[][] data, String[] layanan) {
        System.out.println("\n========== REKAP BERAT CUCIAN ==========");

        System.out.printf("%-20s", "Layanan");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%12s", "Hari ke-" + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-20s", layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%12d", data[i][j]);
            }

            System.out.println();
        }
    }

    
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    
    static void layananTerbanyak(int[][] data, String[] layanan) {
        int indeksTerbesar = 0;
        int totalTerbesar = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int total = totalPerLayanan(data, i);

            if (total > totalTerbesar) {
                totalTerbesar = total;
                indeksTerbesar = i;
            }
        }

        System.out.println("\n========== LAYANAN TERBANYAK ==========");
        System.out.println("Nama layanan: " + layanan[indeksTerbesar]);
        System.out.println("Total berat : " + totalTerbesar + " kg");
    }

    
    static int hariTersibuk(int[][] data) {
        int indeksHari = 0;
        int totalTerbesar = 0;

        
        for (int i = 0; i < data.length; i++) {
            totalTerbesar += data[i][0];
        }

        
        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksHari = j;
            }
        }

        return indeksHari;
    }

    
    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;

        System.out.println("\n========== PENDAPATAN LAUNDRY ==========");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];

            System.out.println(layanan[i] + ": Rp " + pendapatan);

            totalPendapatan += pendapatan;
        }

        System.out.println("----------------------------------------");
        System.out.println("Total pendapatan: Rp " + totalPendapatan);
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();
        input.nextLine();

        
        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayanan(layanan, harga);
        inputData(data, layanan);

        tampilData(data, layanan);

        System.out.println("\n========== TOTAL BERAT PER LAYANAN ==========");

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println(
                layanan[i] + ": " + totalPerLayanan(data, i) + " kg"
            );
        }

        layananTerbanyak(data, layanan);

        int indeks = hariTersibuk(data);

        System.out.println("\n========== HARI TERSIBUK ==========");
        System.out.println("Hari ke-" + (indeks + 1));

        tampilPendapatan(data, layanan, harga);

        input.close();
    }
}
