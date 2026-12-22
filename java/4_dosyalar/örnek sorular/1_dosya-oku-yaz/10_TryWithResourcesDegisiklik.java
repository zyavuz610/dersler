/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda dosya okuma ve yazma işlemleri manuel close() çağrılarıyla
 * yapılmaktadır. Okuma veya yazma sırasında bir istisna oluşursa kaynaklar
 * kapanmadan bellek/dosya sızıntısı (resource leak) meydana gelebilir.
 * Bu kodu Java'nın modern try-with-resources yapısına nasıl dönüştürürsünüz?
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class TryWithResourcesDegisiklik {

    public static void main(String[] args) {
        File kaynak = new File("kaynak.txt");
        File hedef = new File("hedef.txt");

        try {
            FileWriter init = new FileWriter(kaynak);
            init.write("Satır 1\nSatır 2\n");
            init.close();

            BufferedReader br = new BufferedReader(new FileReader(kaynak));
            BufferedWriter bw = new BufferedWriter(new FileWriter(hedef));

            String satir;
            while ((satir = br.readLine()) != null) {
                bw.write(satir.toUpperCase());
                bw.newLine();
            }

            br.close();
            bw.close();

            System.out.println("Kopyalama tamamlandı.");
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
        } finally {
            kaynak.delete();
            hedef.delete();
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * try-with-resources ile Dönüştürülmüş Hali:
 *
 *   try (FileWriter init = new FileWriter(kaynak)) {
 *       init.write("Satır 1\nSatır 2\n");
 *   } catch (IOException e) {
 *       System.out.println("Hata: " + e.getMessage());
 *   }
 *
 *   try (BufferedReader br = new BufferedReader(new FileReader(kaynak));
 *        BufferedWriter bw = new BufferedWriter(new FileWriter(hedef))) {
 *
 *       String satir;
 *       while ((satir = br.readLine()) != null) {
 *           bw.write(satir.toUpperCase());
 *           bw.newLine();
 *       }
 *       System.out.println("Kopyalama tamamlandı.");
 *   } catch (IOException e) {
 *       System.out.println("Hata: " + e.getMessage());
 *   }
 *
 * Açıklama:
 * try(...) parantezi içinde tanımlanan ve AutoCloseable arayüzünü uygulayan
 * tüm kaynaklar, blok normal bitse de istisna fırlatsa da Java tarafından
 * otomatik olarak ters sırada kapatılır. Manuel close() yazmaya gerek kalmaz.
 */
