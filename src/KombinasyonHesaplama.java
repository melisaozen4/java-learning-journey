
import java.util.Scanner;

public class KombinasyonHesaplama {
    public static void main(String[] args) {

        int n, r;
        int nFaktoriyel = 1;
        int rFaktoriyel = 1;
        int nrFaktoriyel = 1;
        int sonuc;

        Scanner input = new Scanner(System.in);

        System.out.print("Toplam eleman sayisini giriniz: ");
        n = input.nextInt();

        System.out.print("Secilecek eleman sayisini giriniz: ");
        r = input.nextInt();

        if (n < 0 || r < 0 || r > n) {
            System.out.println("Hatali veri girdiniz!");
        } else {

            // n faktoriyel hesaplama
            for (int i = 1; i <= n; i++) {
                nFaktoriyel = nFaktoriyel * i;
            }

            // r faktoriyel hesaplama
            for (int i = 1; i <= r; i++) {
                rFaktoriyel = rFaktoriyel * i;
            }

            // (n-r) faktoriyel hesaplama
            for (int i = 1; i <= (n-r); i++) {
                nrFaktoriyel = nrFaktoriyel * i;
            }

            // Kombinasyon hesaplama
            sonuc = nFaktoriyel / (rFaktoriyel * nrFaktoriyel);

            System.out.println("Kombinasyon sonucu: " + sonuc);
        }
    }
}