import java.util.Scanner;

public class While {
  public static void main(String[] vergs){
    int girilen;
    Scanner klavye = new Scanner(System.in);
    int sayac = 0;
    while(sayac < 5){ // 5 kere çalışacak 
      System.out.print("3 basamaklı sayı gir :");
      girilen = klavye.nextInt();
      System.out.println("Girilen sayı: " + girilen);
      sayac ++;
    }
  }
}