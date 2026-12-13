import java.util.Scanner;
public class CiftVeDordunKatlariniToplama {
    public static void main(String[] args) {
        int sayi, toplam = 0;
        Scanner input = new Scanner(System.in);

        do {
            System.out.print("lutfen bir sayi giriniz: ");
            sayi = input.nextInt();
            if (sayi % 4 == 0) {
                toplam += sayi;
            }
        }
            while (sayi % 2 == 0);

            System.out.println("toplam sonuc: " + toplam);

    }
}