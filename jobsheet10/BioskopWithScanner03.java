package jobsheet10;
import java.util.Scanner;
public class BioskopWithScanner03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris,kolom,pilih;
        String nama,next;
        String[][] penonton = new String[4][2];

        while(true){
            System.out.println("==Menu Bioskop==");
            System.out.println("1. input data");
            System.out.println("2. daftar penonton");
            System.out.println("3. exit");
            System.out.println("pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch(pilih){
                case 1:
                    System.out.println("masukan nama penonton: ");
                    nama = sc.nextLine();

                    while(true){
                       
                
                        System.out.println("Masukan Baris: ");
                        baris = sc.nextInt();
                        System.out.println("Masukan Kolom: ");
                        kolom = sc.nextInt();
                        sc.nextLine();

                        if(baris<1 || baris>4||kolom<1||kolom>4){
                            System.out.println("Nomor kursi tidak tersedia");
                            continue;

                        }
                        if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi sudah terisi!");
                            System.out.println("Silakan pilih kursi lain.");
                            continue;
                        }
                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("Data penonton berhasil ditambahkan!");
                        break;
                

                
                    }
                    break;
                case 2:
                    System.out.println("== Daftar Penonton ==");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {

                            if (penonton[i][j] == null) {
                                System.out.print("***\t");
                            } else {
                                System.out.print(penonton[i][j] + "\t");
                            }
                        }
                        System.out.println();
                    }
                    break;
                 case 3:
                    System.out.println("Terima kasih!");
                    sc.close();
                    return;

                default:
                    System.out.println("Pilihan menu tidak tersedia!");


            

            }

        
            
            
        }
        
    }
    
}
