/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program "gunluk.txt" dosyasına iki satır yazıp ardından dosya
 * boyutunu ekrana basmayı amaçlamaktadır. Ancak program çalıştırıldığında
 * dosya boyutu 0 Bayt olarak görünmektedir.
 * Bu mantık hatasının nedenini ve nasıl düzeltileceğini açıklayınız.
 */
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

class CloseUnutmaMantikHatasi {

    public static void main(String[] args) {
        File dosya = new File("gunluk.txt");

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(dosya));
            bw.write("Sistem başlatıldı.");
            bw.newLine();
            bw.write("Kullanıcı giriş yaptı.");
            bw.newLine();
            // HATA: bw.close() veya bw.flush() çağrılmadı!

            System.out.println("Dosya boyutu: " + dosya.length() + " Bayt");
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
        } finally {
            dosya.delete();
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Hata:
 * BufferedWriter kapatılmadığı (close) ve tampon boşaltılmadığı (flush) için
 * yazılan veriler RAM'deki tampon bellekte (buffer) bekler, diske aktarılmaz.
 * Bu nedenle dosya.length() 0 Bayt döner ve program bittiğinde veriler kaybolur.
 *
 * Neden:
 * BufferedWriter, performans için verileri doğrudan diske yazmak yerine önce
 * bellekteki bir tamponda biriktirir. Tampon dolduğunda, flush() çağrıldığında
 * veya close() ile akış kapatıldığında veriler diske yazılır.
 *
 * Düzeltme:
 * try-with-resources kullanarak akışın otomatik kapanması sağlanmalıdır:
 *
 *   try (BufferedWriter bw = new BufferedWriter(new FileWriter(dosya))) {
 *       bw.write("Sistem başlatıldı.");
 *       bw.newLine();
 *       bw.write("Kullanıcı giriş yaptı.");
 *       bw.newLine();
 *   }
 *   System.out.println("Dosya boyutu: " + dosya.length() + " Bayt");
 */
