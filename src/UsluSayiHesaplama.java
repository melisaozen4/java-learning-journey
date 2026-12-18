import java.util.Scanner;

public class UsluSayiHesaplama {
    public static void main(String[] args) {

        int taban,sonuc=1,us;

        Scanner input = new Scanner(System.in);

        System.out.print("ussu alınacak sayıyı giriniz: ");
        taban = input.nextInt();

        System.out.print("us degerini giriniz: ");
        us = input.nextInt();

        if (us<0){
            System.out.println("negatif us girilemez!!");
        }else {
            for (int i=1 ; i<=us ; i++) {
                sonuc = sonuc * taban;
            }
            System.out.println("sonuc: "+sonuc);
        }
    }
}
