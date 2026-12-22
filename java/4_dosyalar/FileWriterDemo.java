import java.io.FileWriter;  // dosya işlemleri için
import java.io.IOException; //  hata yakalama için
import java.util.Scanner;   // klavyeden veri girişi için

public class FileWriterDemo {
    public static void main(String[] a) {
        Scanner input = new Scanner(System.in);
        String girilen;
        /*  eski kod
         while(true){
            System.out.print("İsim (çıkmak için q): ");
            girilen = input.next();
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
        */
        FileWriter dosya;
        try{
            dosya = new FileWriter("ogrenciler.txt",true);
            while(true){
                System.out.print("İsim (çıkmak için q): ");
                girilen = input.next();
                if (girilen.equals("q") || girilen.equals("Q")){
                    break;
                }
                dosya.write(girilen + "\n");
            }
            dosya.close();
        }catch(IOException e){
            System.out.println("Dosya işlemlerinde hata " + e.getMessage());    
        }

    }    
}
