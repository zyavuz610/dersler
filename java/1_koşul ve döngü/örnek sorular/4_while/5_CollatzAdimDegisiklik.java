/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Collatz (3n + 1) dizisini hesaplayan aşağıdaki programın mevcut ekran çıktısı nedir?
 * DEĞİŞİKLİK SENARYOSU:
 *   a) `int n = 6;` yerine `int n = 5;` yazılırsa ekran çıktısı ne olur?
 *   b) `while (n != 1)` koşulu `while (n > 0)` şeklinde değiştirilirse program nasıl davranır?
 */

class CollatzAdimDegisiklik {
    public static void main(String[] args) {
        int n = 6;
        int adim = 0;

        while (n != 1) {
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
            adim++;
        }

        System.out.println("Toplam adım: " + adim);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı (`n = 6` için):
 * Toplam adım: 8
 * (Dizi: 6 -> 3 -> 10 -> 5 -> 16 -> 8 -> 4 -> 2 -> 1 ; toplam 8 adım.)
 *
 * Değişiklik Sonuçları:
 * a) `n = 5` yazılırsa:
 *    - Dizi: 5 -> 16 -> 8 -> 4 -> 2 -> 1
 *    - Ekran Çıktısı: `Toplam adım: 5`
 *
 * b) `while (n != 1)` yerine `while (n > 0)` yazılırsa:
 *    - `n` 1'e ulaştığında `1 > 0` hâlâ `true` olduğu için döngü durmaz!
 *    - 1 -> 4 -> 2 -> 1 -> 4 -> 2 -> 1 ... döngüsüne girer ve SONSUZ DÖNGÜ oluşur.
 */
