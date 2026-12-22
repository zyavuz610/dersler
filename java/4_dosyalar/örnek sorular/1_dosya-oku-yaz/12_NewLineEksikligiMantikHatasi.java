/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program, "veri.txt" dosyasındaki 3 satırı "kopya.txt" dosyasına
 * aynen kopyalamayı ve kopya dosyadaki satır sayısını 3 olarak yazdırmayı
 * amaçlamaktadır. Ancak program çalıştırıldığında satır sayısı 1 çıkmaktadır.
 * Bu mantık hatasının nedenini ve nasıl düzeltileceğini açıklayınız.
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class NewLineEksikligiMantikHatasi {

    public static void main(String[] args) {
        File veri = new File("veri.txt");
        File kopya = new File("kopya.txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(veri))) {
            bw.write("Bir");
            bw.newLine();
            bw.write("İki");
            bw.newLine();
            bw.write("Üç");
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
        }

        // Kopyalama işlemi:
        try (BufferedReader br = new BufferedReader(new FileReader(veri));
             BufferedWriter bw = new BufferedWriter(new FileWriter(kopya))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                bw.write(satir); // HATA: bw.newLine() unutuldu!
            }
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
        }

        // Kopya dosyayı okuma:
        try (BufferedReader br = new BufferedReader(new FileReader(kopya))) {
            String satir;
            int satirSayisi = 0;
            while ((satir = br.readLine()) != null) {
                System.out.println("Okunan: " + satir);
                satirSayisi++;
            }
            System.out.println("Kopya satır sayısı: " + satirSayisi);
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
        } finally {
            veri.delete();
            kopya.delete();
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Ekran Çıktısı:
 * Okunan: BirİkiÜç
 * Kopya satır sayısı: 1
 *
 * Neden:
 * BufferedReader.readLine() metodu satır sonundaki yeni satır karakterini (\n veya \r\n)
 * DAHİL ETMEDEN yalnızca satır metnini döndürür.
 * BufferedWriter.write(satir) ise otomatik olarak alt satıra geçmez.
 * Bu yüzden "Bir", "İki" ve "Üç" kelimeleri bitişik olarak tek bir satırda
 * "BirİkiÜç" şeklinde yazılır.
 *
 * Düzeltme:
 * Kopyalama döngüsünde bw.write(satir); satırının hemen altına bw.newLine(); eklenmelidir:
 *
 *   while ((satir = br.readLine()) != null) {
 *       bw.write(satir);
 *       bw.newLine();
 *   }
 */
