import java.util.Scanner;

public class TekSayilariToplama {
    public static void main(String[] args) {

        int sayi,toplam=0;

        Scanner input = new Scanner(System.in);

        do {
            System.out.print("lutfen bir sayi giriniz: ");
            sayi = input.nextInt();
            if (sayi % 2 != 0){
                toplam = toplam+sayi;
            }
        }while (sayi>0);

        System.out.println("toplam sonuc: "+toplam);


        }
    }
