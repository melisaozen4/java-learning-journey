import java.util.Scanner;

class KullaniciGirisi {
    public static void main(String[] args) {

        String userName,password;
        Scanner input = new Scanner(System.in);

        System.out.print("kullanici adiniz: ");
        userName = input.nextLine();

        System.out.print("sifreniz: ");
        password = input.nextLine();

        if(userName.equals("patika") && password.equals("java123")){
            System.out.print("Giriş Yaptınız !");
        }
        else{
            System.out.print("Bilgileriniz Yanlış !!");
        }

    }
}
