import java.util.Scanner;

public class SayiSiralama {
    public static void main(String[] args) {

        int a,b,c;

        Scanner input = new Scanner(System.in);

        System.out.print("ilk sayiyi giriniz: ");
        a = input.nextInt();

        System.out.print("ikinci sayiyi giriniz: ");
        b = input.nextInt();

        System.out.print("üçüncü sayiyi giriniz: ");
        c = input.nextInt();

        if(a >= b && a >= c) {
            if (b >= c) {
                System.out.print("siralamaniz: "+ a + ">=" + b + ">=" + c );
            } else {
                System.out.print("siralamaniz: "+ a + ">=" + c + ">=" + b);
            }
        }
        else if (b >= a && b >= c) {
            if (a >= c) {
                System.out.print("siralamaniz: "+ b + ">=" + a + ">=" + c);
            } else {
                System.out.print("siralamaniz: "+ b + ">=" + c + ">=" + a);
            }
        }
        else
           {
               if (a >= b)
               {
                   System.out.print("siralamaniz: "+ c + ">=" + a + ">=" + b);
               }
               else
               {
                   System.out.print("siralamaniz: "+ c + ">=" + b + ">=" + a);
               }
           }
           }
        }
