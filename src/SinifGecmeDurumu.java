import java.util.Scanner;

public class SinifGecmeDurumu {
    public static void main(String[] args) {
        int matematik,fizik,turkce,kimya,muzik;

        Scanner input = new Scanner(System.in);

        System.out.print("matematik notunuzu giriniz: ");
        matematik = input.nextInt();

        System.out.print("türkce notunuzu giriniz: ");
        turkce = input.nextInt();

        System.out.print("fizik notunuzu giriniz: ");
        fizik = input.nextInt();

        System.out.print("kimya notunuzu giriniz: ");
        kimya = input.nextInt();

        System.out.print("müzik notunuzu giriniz: ");
        muzik = input.nextInt();

        double ortalama =  (matematik + fizik + kimya + turkce + muzik) /5;

        if(ortalama >=55)
        {
            System.out.println("Tebrikler Geçtiniz !");
            System.out.print("ortalamaniz: "+ ortalama);
        }
        else {
            System.out.println("Kaldınız!!");
            System.out.print("ortalamaniz: "+ ortalama);
        }

    }
}
