import java.io.*;
public class BufferedReaderDemo{
    public static void main(String[] args){
        String satir;
        try{
            FileReader fr = new FileReader("23ara.txt");
            BufferedReader br = new BufferedReader(fr); 
            while( (satir = br.readLine()) != null)
                System.out.println(satir);
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}