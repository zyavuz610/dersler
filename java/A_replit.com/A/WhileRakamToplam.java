import java.util.Scanner;

public class WhileRakamToplam {
  public static void main(String[] vergs){
    String USER = "zafer";
    String PASSWD =  "1113171923";
    String PNAME = "JavAsya";
    System.out.println("==================================");
    System.out.println("  " + PNAME + " Programına Hoşgeldiniz");
    System.out.println("==================================");

    Scanner klavye = new Scanner(System.in);
    
    String user;
    String passwd;
    do {
      System.out.print("Kullanıcı:> ");
      user = klavye.next();
    }while(!user.equals(USER));
    do{
      System.out.print("Parola:> ");
      passwd = klavye.next();
    }while(!passwd.equals(PASSWD));
    
    int girilen;
    
    System.out.println("Giriş Başarılı Hoşgeldiniz");
    System.out.println("---------------------------------");
    System.out.print("Bir sayı gir :");
    girilen = klavye.nextInt();
    System.out.println("Girilen sayı: " + girilen);
    System.out.println("---------------------------------");

    int orjinalSayi = girilen;
    int sayac = 0;
    int toplam = 0;
    
    while(girilen > 0){ 
      int sonRakam = girilen % 10;
      girilen = girilen / 10;
      toplam += sonRakam;
      System.out.print("Girilen:" + girilen);
      System.out.println("\t\tSon Rakam:" + sonRakam);
      sayac ++;
      if (sayac == 10){
        break;
      }
    }
    System.out.println("Toplam: " + toplam);
  }
}