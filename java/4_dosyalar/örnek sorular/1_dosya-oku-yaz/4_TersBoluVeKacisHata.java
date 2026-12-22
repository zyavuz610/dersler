/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodu Windows ortamında bir dosyaya yazmak için hazırlanmıştır
 * ancak derleme hatası vermektedir. Hatanın nedenini ve iki farklı doğru yazım
 * şeklini belirtiniz.
 */
import java.io.FileWriter;
import java.io.IOException;

class TersBoluVeKacisHata {

    public static void main(String[] args) {
        String yol = "C:\kayitlar\ogrenciler\notlar.txt";

        try (FileWriter fw = new FileWriter(yol)) {
            fw.write("Test");
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Hata:
 * "illegal escape character" (Geçersiz kaçış karakteri) -> \k ve \o ifadeleri.
 * Ayrıca \n ifadesi de klasör adı değil, yeni satır (newline) karakteri olarak yorumlanır.
 *
 * Neden:
 * Java'da String sabitleri içinde ters bölü (\) karakteri kaçış (escape) dizisi
 * başlatır (\n, \t, \" vb.). Windows dosya yollarındaki tek ters bölü karakterleri
 * derleyici tarafından kaçış dizisi sanıldığı için hata oluşur.
 *
 * Düzeltme Yolları:
 * 1. Çift ters bölü (\\) kullanmak:
 *    String yol = "C:\\kayitlar\\ogrenciler\\notlar.txt";
 *
 * 2. Evrensel düz bölü (/) kullanmak (Java Windows'ta da destekler):
 *    String yol = "C:/kayitlar/ogrenciler/notlar.txt";
 */
