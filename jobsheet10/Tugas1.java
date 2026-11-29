
package jobsheet10;

import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int survey[][] = new int[10][6];

        // a. Menyimpan hasil survey
        for (int i = 0; i < survey.length; i++) {
            System.out.println("Responden ke-" + (i + 1));

            for (int j = 0; j < survey[i].length; j++) {
                System.out.print("Pertanyaan ke-" + (j + 1) + ": ");
                survey[i][j] = sc.nextInt();
            }
        }

        // b. Rata-rata setiap responden
        System.out.println("\nRata-rata setiap responden");

        for (int i = 0; i < survey.length; i++) {
            double totalPersiswa = 0;

            for (int j = 0; j < survey[i].length; j++) {
                totalPersiswa += survey[i][j];
            }

            System.out.println("Responden ke-" + (i + 1)
                    + ": " + totalPersiswa / survey[i].length);
        }

        // c. Rata-rata setiap pertanyaan
        System.out.println("\nRata-rata setiap pertanyaan");

        for (int j = 0; j < 6; j++) {
            double totalPertanyaan = 0;

            for (int i = 0; i < 10; i++) {
                totalPertanyaan += survey[i][j];
            }

            System.out.println("Pertanyaan ke-" + (j + 1)
                    + ": " + totalPertanyaan / 10);
        }

        sc.close();
    }
}
