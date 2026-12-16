/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki programın mevcut ekran çıktısı nedir?
 * DEĞİŞİKLİK SENARYOSU:
 *   İç döngüdeki `for (int j = 1; j <= i; j++)` satırı
 *   `for (int j = 1; j <= n - i + 1; j++)` olarak değiştirilirse ekran çıktısı nasıl olur?
 */

class UcgenDeseniDegisiklik {
    public static void main(String[] args) {
        int n = 4;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı:
 * 1
 * 1 2
 * 1 2 3
 * 1 2 3 4
 *
 * Değişiklik Sonucu (`j <= n - i + 1` yapıldığında):
 * - `i = 1` iken `n - i + 1 = 4` -> `1 2 3 4`
 * - `i = 2` iken `n - i + 1 = 3` -> `1 2 3`
 * - `i = 3` iken `n - i + 1 = 2` -> `1 2`
 * - `i = 4` iken `n - i + 1 = 1` -> `1`
 *
 * Yeni Ekran Çıktısı (Ters Sayı Üçgeni):
 * 1 2 3 4
 * 1 2 3
 * 1 2
 * 1
 */
