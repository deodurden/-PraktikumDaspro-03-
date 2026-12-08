package jobsheet11;


public class RekapLaundry03 {

    static String[] layanan = {
        "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"
    };

    static int[] harga = {6000, 8000, 5000, 12000};

    static String[] hari = {
        "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"
    };

    // Mengisi data berat cucian sesuai tabel soal
    static void inputData(int[][] data) {
        int[][] dataAwal = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = dataAwal[i][j];
            }
        }
    }

    // Menampilkan seluruh data dalam bentuk tabel
    static void tampilData(int[][] data) {
        System.out.println("\n========== REKAP BERAT CUCIAN ==========");

        System.out.printf("%-16s", "Layanan");

        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%8s", hari[j]);
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-16s", layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%8d", data[i][j]);
            }

            System.out.println();
        }
    }

    // Menghitung total berat satu layanan selama 6 hari
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    // Menampilkan layanan dengan total berat tertinggi
    static void layananTerbanyak(int[][] data) {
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
        System.out.println("Nama layanan : " + layanan[indeksTerbesar]);
        System.out.println("Total berat  : " + totalTerbesar + " kg");
    }

    // Mengembalikan indeks hari dengan total cucian terbesar
    static int hariTersibuk(int[][] data) {
        int indeksHari = 0;
        int totalTerbesar = 0;

        // Menghitung total cucian pada hari pertama
        for (int i = 0; i < data.length; i++) {
            totalTerbesar += data[i][0];
        }

        // Membandingkan dengan hari berikutnya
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

    // Menghitung pendapatan setiap layanan dan total pendapatan
    static void tampilPendapatan(int[][] data) {
        int totalPendapatan = 0;

        System.out.println("\n========== PENDAPATAN LAUNDRY ==========");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];

            System.out.println(layanan[i] + " : Rp " + pendapatan);

            totalPendapatan += pendapatan;
        }

        System.out.println("----------------------------------------");
        System.out.println("Total pendapatan: Rp " + totalPendapatan);
    }

    public static void main(String[] args) {
        int[][] data = new int[layanan.length][hari.length];

        inputData(data);
        tampilData(data);

        System.out.println("\n========== TOTAL BERAT PER LAYANAN ==========");

        for (int i = 0; i < layanan.length; i++) {
            System.out.println(
                layanan[i] + " : " + totalPerLayanan(data, i) + " kg"
            );
        }

        layananTerbanyak(data);

        int indeksHari = hariTersibuk(data);

        System.out.println("\n========== HARI TERSIBUK ==========");
        System.out.println("Hari: " + hari[indeksHari]);

        tampilPendapatan(data);
    }
}

