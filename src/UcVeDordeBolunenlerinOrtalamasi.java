import java.util.Scanner;

public class UcVeDordeBolunenlerinOrtalamasi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sayi, i, toplam = 0, adet = 0;

        System.out.print("lutfen bir sayi giriniz: ");
        sayi = input.nextInt();

        for (i = 0; i <= sayi; i++) {
            if (i % 3 == 0 && i % 4 == 0) {
                System.out.print(i + " ");

                toplam += i;
                adet++;
            }
        }

        System.out.println(" ");

        if (adet>0){
            double ortalama = toplam / (adet*1.0);
            System.out.print("ortalama: "+ortalama);
        }else {
            System.out.print("uygun sayı bulunamadı!");
        }
        input.close();

    }
}
