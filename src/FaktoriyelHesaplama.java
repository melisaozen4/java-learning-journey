import java.util.Scanner;

public class FaktoriyelHesaplama {
    public static void main(String[] args) {

        int sayi,sayac=1,i;

        Scanner input = new Scanner(System.in);

        System.out.print("faktoriyeli alinacak sayiyi giriniz: ");
        sayi = input.nextInt();
        if (sayi<0){
            System.out.print("negatif sayi girdiniz!!");
        }else{
            for(i=1;i<=sayi;i++){
                sayac = sayac*i;
            }
            System.out.print("faktoriyel sonucu: "+sayac);
        }
    }
}
