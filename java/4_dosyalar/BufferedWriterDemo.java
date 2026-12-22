import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class BufferedWriterDemo {
    public static void main(String[] args) {
        String girilen;
        Scanner input = new Scanner(System.in);
        try{
            FileWriter fr = new FileWriter("ogrenciler.txt",true);
            BufferedWriter bw = new BufferedWriter(fr);
            // BufferedWriter bw = new BufferedWriter(new FileWriter("hizli_kayit.txt", true))
            while(true){
                System.out.print("İsim (çıkmak için q): ");
                girilen = input.next();
                if (girilen.equals("q") || girilen.equals("Q")){
                    break;
                }
                bw.write(girilen);
                bw.newLine();
            }
                bw.close();
            fr.close();
        }
        catch(IOException e){
            System.out.println("Dosya işlemlerinde hata " + e.getMessage());
        }
        
    }
}
