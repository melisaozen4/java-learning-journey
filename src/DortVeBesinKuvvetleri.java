import java.util.Scanner;

public class DortVeBesinKuvvetleri {
    public static void main(String[] args) {

        int sayi, i;

        Scanner input = new Scanner(System.in);

        System.out.print("sayi giriniz: ");
        sayi = input.nextInt();

        System.out.print("4'ün kuvvetleri: ");

        for(i=1 ; i<=sayi ; i*=4){
            System.out.print(i + " ");
        }

        System.out.println(" ");

        System.out.print("5'in kuvvetleri: ");

        for (i=1 ; i<=sayi ; i*=5){
            System.out.print(i + " ");

        }
    }
}
