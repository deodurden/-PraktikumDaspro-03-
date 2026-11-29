
package jobsheet10;
import java.util.Scanner;

public class SIAKAD03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs, jumlahMatkul;

        System.out.print("Masukkan jumlah mahasiswa: ");
        jumlahMhs = sc.nextInt();

        System.out.print("Masukkan jumlah mata kuliah: ");
        jumlahMatkul = sc.nextInt();

        int nilai[][] = new int[jumlahMhs][jumlahMatkul];

        for (int i = 0; i<nilai.length;i++) {
            System.out.println("input nilai mahasiswa ke-"+(i+1));
            double totalPersiswa = 0;

            for(int j = 0; j<nilai[i].length;j++){
                System.out.println("nilai mata kuliah"+(j+1)+":");
                nilai[i][j] = sc.nextInt();
                totalPersiswa += nilai[i][j];
            }

            System.out.println("nilai rata rata:"+totalPersiswa/jumlahMatkul);
        }

        System.out.println("=================");
        System.out.println("rata rata nilai setiap mata kuliah");

        for(int j = 0; j<jumlahMatkul;j++){
            double totalPermatkul = 0;
            for(int i = 0; i<jumlahMhs;i++){
                totalPermatkul+=nilai[i][j];
            }
            System.out.println("mata kuliah "+ (j+1)+ ": "+totalPermatkul/jumlahMhs);
        }
    }
}
