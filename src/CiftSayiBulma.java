import java.util.Scanner;

public class CiftSayiBulma {
    public static void main(String[] args) {
        int sayi,i;

        Scanner input = new Scanner(System.in);

        System.out.print("lutfen bir sayi giriniz: ");
        sayi = input.nextInt();

        System.out.print("sonuc: ");

        for(i=0 ; i<=sayi ; i++){
            if (i % 2 == 0)
            {
                System.out.print( i + " ");
            }
        }
    }
}
