/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı çalıştırıldığında ekran çıktısı ne olur?
 * Scanner sınıfının hasNextInt() ve nextInt() metotlarının çalışma mantığını açıklayınız.
 */
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class ScannerHasNextVeTipCikti {

    public static void main(String[] args) {
        File dosya = new File("sayilar.txt");

        try (FileWriter fw = new FileWriter(dosya)) {
            fw.write("10 25 15\n30 20\n");
        } catch (IOException e) {
            System.out.println("Yazma hatası: " + e.getMessage());
        }

        int toplam = 0;
        int adet = 0;

        try (Scanner sc = new Scanner(dosya)) {
            while (sc.hasNextInt()) {
                int sayi = sc.nextInt();
                toplam += sayi;
                adet++;
            }
            System.out.println("Adet   : " + adet);
            System.out.println("Toplam : " + toplam);
            System.out.println("Ort.   : " + (toplam / adet));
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
 * Adet   : 5
 * Toplam : 100
 * Ort.   : 20
 *
 * Açıklama:
 * 1. Dosyaya iki satır halinde 5 tam sayı yazılır: 10, 25, 15, 30, 20.
 * 2. Scanner, varsayılan olarak boşluk (space) ve yeni satır (\n) karakterlerini
 *    ayırıcı (delimiter) kabul eder. Bu nedenle satır ayrımından bağımsız olarak
 *    sıradaki her tam sayıyı tek tek okur.
 * 3. hasNextInt() okunacak başka tam sayı kalmayana kadar true döner.
 * 4. Toplam = 10 + 25 + 15 + 30 + 20 = 100, Adet = 5, Ortalama = 100 / 5 = 20 olur.
 */
