import java.util.Scanner;

public class HavaSicakligiEtkinlik {
    public static void main(String[] args) {
        int sicaklik;

        Scanner input = new Scanner(System.in);

        System.out.print("lütfen hava sicakligini giriniz: ");
        sicaklik = input.nextInt();

        if(sicaklik<5)
        {
            System.out.print("kayak yapmanız öneriliyor. ");
        } else if (sicaklik<=15) {
            System.out.print("sinemaya gitmeniz öneriliyor. ");
        } else if (sicaklik<=25) {
            System.out.print("piknik yapmanız öneriliyor. ");
        }else
            System.out.print("yüzmeye gitmeniz öneriliyor.");
    }
}
