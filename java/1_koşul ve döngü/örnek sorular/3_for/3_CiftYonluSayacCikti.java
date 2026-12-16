/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Çoklu değişken tanımlama ve güncelleme içeren aşağıdaki `for` döngüsünün
 *       ekran çıktısı ne olur?
 */

class CiftYonluSayacCikti {
    public static void main(String[] args) {
        int toplam = 0;

        for (int i = 1, j = 10; i < j; i += 2, j -= 3) {
            System.out.println("i=" + i + ", j=" + j);
            toplam += (i + j);
        }

        System.out.println("Toplam: " + toplam);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * i=1, j=10
 * i=3, j=7
 * Toplam: 21
 *
 * Adım Adım Açıklama:
 * 1. Başlangıç: `i = 1, j = 10`. Koşul `1 < 10` (`true`):
 *    - Ekrana `i=1, j=10` basılır.
 *    - `toplam = 0 + (1 + 10) = 11`.
 *    - Güncelleme: `i = 1 + 2 = 3`, `j = 10 - 3 = 7`.
 * 2. Koşul `3 < 7` (`true`):
 *    - Ekrana `i=3, j=7` basılır.
 *    - `toplam = 11 + (3 + 7) = 21`.
 *    - Güncelleme: `i = 3 + 2 = 5`, `j = 7 - 3 = 4`.
 * 3. Koşul `5 < 4` (`false`) -> Döngü biter.
 * 4. Ekrana `Toplam: 21` basılır.
 */
