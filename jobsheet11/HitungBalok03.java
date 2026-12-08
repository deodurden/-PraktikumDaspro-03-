package jobsheet11;
public class HitungBalok03 {

    
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

   
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (
            hitungLuas(p, l) +
            hitungLuas(p, t) +
            hitungLuas(l, t)
        );

        return luasPermukaan;
    }

    public static void main(String[] args) {

        int[][] balok = {
            {4, 3, 5},
            {6, 4, 2},
            {7, 3, 2}
        };

        for (int i = 0; i < balok.length; i++) {

            int p = balok[i][0];
            int l = balok[i][1];
            int t = balok[i][2];

            int volume = hitungVolume(t, p, l);
            int luasPermukaan =
                hitungLuasPermukaanBalok(p, l, t);

            System.out.println("\nBalok ke-" + (i + 1));
            System.out.println("Panjang: " + p);
            System.out.println("Lebar: " + l);
            System.out.println("Tinggi: " + t);
            System.out.println("Volume: " + volume);
            System.out.println("Luas permukaan: " + luasPermukaan);
        }
    }
}
