import java.util.Scanner;

public class BurcHesaplama {
    public static void main(String[] args) {

        int month,day;

        Scanner input = new Scanner(System.in);

        System.out.print("dogdugunuz ayi giriniz: ");
        month = input.nextInt();

        System.out.print("dogdugunuz günü giriniz: ");
        day = input.nextInt();

        switch (month) {
            case 1:
                if (day>=1 && day<=31){
                    if (day < 22 ) {
                        System.out.print("burcunuz oğlak");
                    } else {
                        System.out.print("burcunuz kova");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 2:
                if (day>=1 && day<=28){
                    if (day < 20) {
                        System.out.print("burcunuz kova");
                    } else {
                        System.out.print("burcunuz balık");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 3:
                if (day>=1 && day<=31){
                    if (day < 21) {
                        System.out.print("burcunuz balık");
                    } else {
                        System.out.print("burcunuz koç");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 4:
                if (day>=1 && day<=30){
                    if (day < 21) {
                        System.out.print("burcunuz koç");
                    } else {
                        System.out.print("burcunuz boğa");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 5:
                if (day>=1 && day<=31){
                    if (day < 22) {
                        System.out.print("burcunuz boğa");
                    } else {
                        System.out.print("burcunuz ikizler");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 6:
                if (day>=1 && day<=30){
                    if (day < 23) {
                        System.out.print("burcunuz ikizler");
                    } else {
                        System.out.print("burcunuz yengeç");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 7:
                if (day>=1 && day<=31){
                    if (day < 23) {
                        System.out.print("burcunuz yengeç");
                    } else {
                        System.out.print("burcunuz aslan");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 8:
                if (day>=1 && day<=31){
                    if (day < 23) {
                        System.out.print("burcunuz aslan");
                    } else {
                        System.out.print("burcunuz başak");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 9:
                if (day>=1 && day<=30){
                    if (day < 23) {
                        System.out.print("burcunuz başak");
                    } else {
                        System.out.print("burcunuz terazi");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 10:
                if (day>=1 && day<=31){
                    if (day < 23) {
                        System.out.print("burcunuz terazi");
                    } else {
                        System.out.print("burcunuz akrep");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 11:
                if (day>=1 && day<=30){
                    if (day < 22) {
                        System.out.print("burcunuz akrep");
                    } else {
                        System.out.print("burcunuz yay");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            case 12:
                if (day>=1 && day<=31){
                    if (day < 22) {
                        System.out.print("burcunuz yay");
                    } else {
                        System.out.print("burcunuz oğlak");
                    }}
                else {
                    System.out.print("yanlış gün girdiniz");
                }
                break;
            default: {
                System.out.print("yanlış giriş yapınız");
            }
        }
    }
}
