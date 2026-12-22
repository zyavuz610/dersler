/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodu derlenmeye çalışıldığında derleme hatası vermektedir.
 * Hatanın nedenini ve iki farklı çözüm yolunu açıklayınız.
 */
import java.io.File;
import java.io.FileWriter;

class CheckedExceptionHata {

    public static void main(String[] args) {
        File dosya = new File("kayit.txt");
        dosya.createNewFile();

        FileWriter fw = new FileWriter(dosya);
        fw.write("Merhaba Dosya");
        fw.close();
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Hata:
 * "unreported exception IOException; must be caught or declared to be thrown"
 * (Bildirilmemiş IOException istisnası; yakalanmalı veya fırlatılacağı bildirilmelidir.)
 *
 * Neden:
 * File.createNewFile(), new FileWriter(...), write(...) ve close() metotları
 * denetimli bir istisna (Checked Exception) olan IOException fırlatır.
 * Java derleyicisi, denetimli istisnaların mutlaka ele alınmasını zorunlu tutar.
 *
 * Düzeltme Yolları:
 * 1. try-catch bloğu kullanmak (önerilen):
 *    import java.io.IOException;
 *    try (FileWriter fw = new FileWriter(dosya)) {
 *        dosya.createNewFile();
 *        fw.write("Merhaba Dosya");
 *    } catch (IOException e) {
 *        System.out.println("Dosya hatası: " + e.getMessage());
 *    }
 *
 * 2. Metot imzasına throws eklemek:
 *    public static void main(String[] args) throws IOException
 */
