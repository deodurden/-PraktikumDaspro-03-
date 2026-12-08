package jobsheet11;
public class PengunjungCafe03 {

    
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("\nDaftar Nama Pengunjung:");

        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    
    static void daftarPengunjungForEach(String... namaPengunjung) {
        System.out.println("\nDaftar Pengunjung (For-each):");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    
    static void daftarPengunjungMeja(int nomorMeja, String... namaPengunjung) {
        System.out.println("\nNomor Meja: " + nomorMeja);
        System.out.println("Daftar Pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    
    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }

        return total;
    }

    public static void main(String[] args) {

        
        daftarPengunjung("Ali", "Budi", "Citra");

        
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        
        daftarPengunjung();

        
        daftarPengunjungForEach("Ali", "Budi", "Citra");

       
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);

        
        daftarPengunjungMeja(5, "Andi", "Budi", "Citra");

        
        int total1 = hitungTotalBelanja(15000);

        int total3 = hitungTotalBelanja(
            15000, 20000, 10000
        );

        int total5 = hitungTotalBelanja(
            15000, 20000, 10000, 12000, 8000
        );

        System.out.println("\nTotal belanja 1 argumen: Rp " + total1);
        System.out.println("Total belanja 3 argumen: Rp " + total3);
        System.out.println("Total belanja 5 argumen: Rp " + total5);

    }
}
