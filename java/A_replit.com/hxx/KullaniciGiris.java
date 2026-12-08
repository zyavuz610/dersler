import java.util.Scanner;

public class KullaniciGiris {
    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);
        String girilen;
        while(true){
            System.out.print("Giriş:> ");
            girilen = input.next();
            if (girilen.equals("q")){
                break;
            }
        }
        System.out.println("Güle Güle!...");
    }
}