/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı CSV formatında öğrenci notlarını dosyaya yazmakta,
 * ardından dosyayı satır satır okuyup split(",") ile parçalayarak ortalama
 * hesaplamaktadır. Program çalıştırıldığında ekran çıktısı ne olur?
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

class CsvSplitVeOrtalamaCikti {

    public static void main(String[] args) {
        File dosya = new File("notlar.csv");

        try (PrintWriter pw = new PrintWriter(new FileWriter(dosya))) {
            pw.println("Ali,60,80");
            pw.println("Ayşe,40,45");
            pw.println("Mehmet,50,70");
        } catch (IOException e) {
            System.out.println("Yazma hatası: " + e.getMessage());
        }

        int gecenSayisi = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(dosya))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                String[] parcalar = satir.split(",");
                String ad = parcalar[0];
                int vize = Integer.parseInt(parcalar[1]);
                int fin = Integer.parseInt(parcalar[2]);
                double ort = vize * 0.4 + fin * 0.6;

                if (ort >= 50.0) {
                    gecenSayisi++;
                    System.out.printf("%s: %.1f (GEÇTİ)%n", ad, ort);
                } else {
                    System.out.printf("%s: %.1f (KALDI)%n", ad, ort);
                }
            }
            System.out.println("Geçen sayısı: " + gecenSayisi);
        } catch (IOException e) {
            System.out.println("Okuma hatası: " + e.getMessage());
        } finally {
            dosya.delete();
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Ali: 72,0 (GEÇTİ)       (Yerel ayara göre 72.0 veya 72,0)
 * Ayşe: 43,0 (KALDI)
 * Mehmet: 62,0 (GEÇTİ)
 * Geçen sayısı: 2
 *
 * Açıklama:
 * 1. "Ali,60,80"    -> ort = 60*0.4 + 80*0.6 = 24 + 48 = 72.0 >= 50 -> GEÇTİ (gecenSayisi = 1)
 * 2. "Ayşe,40,45"   -> ort = 40*0.4 + 45*0.6 = 16 + 27 = 43.0 <  50 -> KALDI
 * 3. "Mehmet,50,70" -> ort = 50*0.4 + 70*0.6 = 20 + 42 = 62.0 >= 50 -> GEÇTİ (gecenSayisi = 2)
 * 4. Döngü sonunda toplam geçen sayısı 2 olarak yazdırılır.
 */
