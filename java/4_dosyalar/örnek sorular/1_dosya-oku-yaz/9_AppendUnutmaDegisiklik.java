/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda logEkle() metodu her çağrıldığında yeni log satırını
 * önceki kayıtların altına eklemek yerine dosyanın eski içeriğini silmektedir.
 * 1) Mevcut kodun ürettiği ekran çıktısı nedir?
 * 2) Tüm log kayıtlarının korunması için hangi satırda nasıl bir değişiklik yapılmalıdır?
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

class AppendUnutmaDegisiklik {

    private static final String LOG_DOSYASI = "uygulama.log";

    public static void logEkle(String mesaj) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(LOG_DOSYASI))) {
            pw.println(mesaj);
        } catch (IOException e) {
            System.out.println("Yazma hatası: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        logEkle("10:00 - Uygulama açıldı");
        logEkle("10:05 - Kullanıcı giriş yaptı");
        logEkle("10:12 - Rapor oluşturuldu");

        try (BufferedReader br = new BufferedReader(new FileReader(LOG_DOSYASI))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                System.out.println(satir);
            }
        } catch (IOException e) {
            System.out.println("Okuma hatası: " + e.getMessage());
        } finally {
            new File(LOG_DOSYASI).delete();
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * 1) Mevcut Kodun Ekran Çıktısı:
 * 10:12 - Rapor oluşturuldu
 * (Çünkü FileWriter varsayılan olarak append = false modunda açılır;
 * her çağrı önceki satırları siler, yalnızca en son yazılan kalır.)
 *
 * 2) Yapılması Gereken Değişiklik:
 * logEkle() metodundaki FileWriter kurucusuna ikinci parametre olarak 'true'
 * (append modu) eklenmelidir:
 *
 *   try (PrintWriter pw = new PrintWriter(new FileWriter(LOG_DOSYASI, true))) {
 *
 * Değişiklik Sonrası Ekran Çıktısı:
 * 10:00 - Uygulama açıldı
 * 10:05 - Kullanıcı giriş yaptı
 * 10:12 - Rapor oluşturuldu
 */
