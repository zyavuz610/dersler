import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class ScannerDemo{
    public static void main(String[] args){
        File dosya = new File("23ara.txt");
        String satir;
        try{
            Scanner okuyucu = new Scanner(dosya);
            if(dosya.exists()){
                System.out.println("Dosya açıldı... " + dosya.getName());
                System.out.println("Boyut: " + dosya.length());
            }
            while(okuyucu.hasNextLine()){
                satir = okuyucu.nextLine();
                System.out.println(satir);
            }
        }
        catch(IOException e){
            System.out.println("Dosya işlemlerinde hata " + e.getMessage());
        }
    }
}