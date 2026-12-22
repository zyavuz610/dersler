/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı çalıştırıldığında "meyveler.txt" dosyasının
 * son içeriği ve ekran çıktısı ne olur? Adım adım açıklayınız.
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class OverwriteVeAppendCikti {

    public static void main(String[] args) {
        String dosyaAdi = "meyveler.txt";

        try {
            FileWriter fw1 = new FileWriter(dosyaAdi, false);
            fw1.write("Elma\n");
            fw1.write("Armut\n");
            fw1.close();

            FileWriter fw2 = new FileWriter(dosyaAdi, false);
            fw2.write("Muz\n");
            fw2.close();

            FileWriter fw3 = new FileWriter(dosyaAdi, true);
            fw3.write("Çilek\n");
            fw3.close();

            try (BufferedReader br = new BufferedReader(new FileReader(dosyaAdi))) {
                String satir;
                while ((satir = br.readLine()) != null) {
                    System.out.println(satir);
                }
            }
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
        } finally {
            new File(dosyaAdi).delete();
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Muz
 * Çilek
 *
 * Açıklama:
 * 1. fw1 (append = false): Dosyayı üzerine yazma modunda açar ve içine
 *    "Elma" ile "Armut" satırlarını yazar.
 * 2. fw2 (append = false): Dosyayı tekrar üzerine yazma (overwrite) modunda açar.
 *    Bu işlem önceki tüm içeriği ("Elma" ve "Armut") SİLER ve yalnızca "Muz" yazar.
 * 3. fw3 (append = true): Dosyayı sonuna ekleme (append) modunda açar.
 *    Mevcut "Muz" satırına dokunmadan altına "Çilek" satırını ekler.
 * 4. Sonuç olarak dosyada yalnızca "Muz" ve "Çilek" satırları kalır.
 */
