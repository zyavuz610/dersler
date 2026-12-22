/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı çalıştırıldığında ekran çıktısı ne olur?
 * BufferedReader.readLine() metodunun dosya sonundaki davranışını dikkate alarak açıklayınız.
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

class BufferedReaderNullKontrolCikti {

    public static void main(String[] args) {
        String dosyaAdi = "dersler.txt";

        try (PrintWriter pw = new PrintWriter(new FileWriter(dosyaAdi))) {
            pw.println("Java");
            pw.println("Algoritmalar");
            pw.println("Veri Yapıları");
        } catch (IOException e) {
            System.out.println("Yazma hatası: " + e.getMessage());
        }

        try (BufferedReader br = new BufferedReader(new FileReader(dosyaAdi))) {
            String satir;
            int sayac = 0;

            while ((satir = br.readLine()) != null) {
                sayac++;
                if (satir.length() > 4) {
                    System.out.println(sayac + ". " + satir);
                }
            }
            System.out.println("Toplam satır: " + sayac);
        } catch (IOException e) {
            System.out.println("Okuma hatası: " + e.getMessage());
        } finally {
            new File(dosyaAdi).delete();
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * 2. Algoritmalar
 * 3. Veri Yapıları
 * Toplam satır: 3
 *
 * Açıklama:
 * 1. PrintWriter ile dosyaya 3 satır yazılır: "Java", "Algoritmalar", "Veri Yapıları".
 * 2. BufferedReader.readLine() her çağrıda bir satır okur; dosya sonuna (EOF)
 *    gelindiğinde null döndürür ve while döngüsü sonlanır.
 * 3. 1. satır "Java" (uzunluk 4): sayac = 1 olur, 4 > 4 false olduğu için yazdırılmaz.
 * 4. 2. satır "Algoritmalar" (uzunluk 12): sayac = 2, ekrana "2. Algoritmalar" yazılır.
 * 5. 3. satır "Veri Yapıları" (uzunluk 13): sayac = 3, ekrana "3. Veri Yapıları" yazılır.
 * 6. 4. okumada readLine() null döner, döngü biter ve "Toplam satır: 3" yazdırılır.
 */
