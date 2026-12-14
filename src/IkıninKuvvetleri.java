import java.util.Scanner;

public class IkıninKuvvetleri {
    public static void main(String[] args) {

        int sayi,i;

        Scanner input = new Scanner(System.in);

        System.out.print("sayi giriniz: ");
        sayi = input.nextInt();

        for (i=1 ; i<=sayi ; i*=2){
            System.out.print(i + " ");

        }


    }
}
