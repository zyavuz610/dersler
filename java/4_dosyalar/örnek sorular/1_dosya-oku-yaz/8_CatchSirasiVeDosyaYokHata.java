/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodu derlenmeye çalışıldığında derleme hatası vermektedir.
 * Hatanın nedenini istisna hiyerarşisi açısından açıklayınız ve kodu düzeltiniz.
 */
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

class CatchSirasiVeDosyaYokHata {

    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("olmayan.txt"))) {
            System.out.println(br.readLine());
        } catch (IOException e) {
            System.out.println("Genel G/Ç hatası: " + e.getMessage());
        } catch (FileNotFoundException e) {
            System.out.println("Dosya bulunamadı: " + e.getMessage());
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Hata:
 * "exception FileNotFoundException has already been caught"
 * (FileNotFoundException istisnası zaten daha önce yakalandı.)
 *
 * Neden:
 * FileNotFoundException, IOException sınıfının bir alt sınıfıdır (subclass).
 * Üst sınıf olan IOException ilk catch bloğuna yazıldığında, tüm FileNotFoundException
 * hatalarını da yakalar. Bu nedenle alttaki catch (FileNotFoundException e) bloğuna
 * hiçbir zaman ulaşılamaz (unreachable catch block) ve derleme hatası oluşur.
 *
 * Düzeltme:
 * Daha özel (alt sınıf) olan istisna her zaman daha genel (üst sınıf) istisnadan
 * ÖNCE yazılmalıdır:
 *
 *   } catch (FileNotFoundException e) {
 *       System.out.println("Dosya bulunamadı: " + e.getMessage());
 *   } catch (IOException e) {
 *       System.out.println("Genel G/Ç hatası: " + e.getMessage());
 *   }
 */
