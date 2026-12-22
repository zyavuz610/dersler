import java.io.FileWriter;  // dosya işlemleri için
import java.io.IOException; //  hata yakalama için
import java.util.Scanner;   // klavyeden veri girişi için

public class DosyaYaz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // FileWriter kullanımı
        while(true){
            System.out.print("İsim (çıkmak için q): ");
            String girilen = input.next();
            if (girilen.equals("q") || girilen.equals("Q")){
                break;
            }
            try{
                FileWriter dosya = new FileWriter("ogrenciler.txt",true);
                dosya.write(girilen + "\n");
                dosya.close();
            }catch(IOException ioe){
                System.out.println("Dosya işlemlerinde hata " + ioe.getMessage() );
            }  
        }

    }    
}
