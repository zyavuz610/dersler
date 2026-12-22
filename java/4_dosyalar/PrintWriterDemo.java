import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PrintWriterDemo {
    public static void main(String[] args) {
        String girilen;
        Scanner input = new Scanner(System.in);
        try{
            FileWriter fr = new FileWriter("ogrenciler.txt",true);
            PrintWriter pw = new PrintWriter(fr);
            // PrintWriter pw = new PrintWriter(new FileWriter("hizli_kayit.txt", true))
            while(true){
                System.out.print("İsim (çıkmak için q): ");
                girilen = input.next();
                if (girilen.equals("q") || girilen.equals("Q")){
                    break;
                }
                double hesap = 120.255;
                pw.printf("Ad: %-15s -> %10.2f TL \n",girilen,hesap);
                //pw.printf("Ad: " + girilen + " " + girilen + "\n");
            }
            pw.println("Dosyaya kayıt işlemi tmm");
            pw.close();
            fr.close();
        }
        catch(IOException e){
            System.out.println("Dosya işlemlerinde hata " + e.getMessage());
        }
        
    }
}
