/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki programın mevcut ekran çıktısı nedir?
 * DEĞİŞİKLİK SENARYOSU:
 *   Döngü gövdesindeki `sayac++;` satırı `System.out.print(sayac + " ");` satırının
 *   ÜSTÜNE taşınırsa ekran çıktısı nasıl değişir?
 */

class GuncellemeSirasiDegisiklik {
    public static void main(String[] args) {
        int sayac = 1;

        while (sayac <= 4) {
            System.out.print(sayac + " ");
            sayac++;
        }

        System.out.println("\nSon değer: " + sayac);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı:
 * 1 2 3 4
 * Son değer: 5
 *
 * Değişiklik Sonucu (`sayac++;` yazdırmadan önceye alınırsa):
 * - Tur 1: `sayac` 1->2 olur, `2 ` basılır.
 * - Tur 2: `sayac` 2->3 olur, `3 ` basılır.
 * - Tur 3: `sayac` 3->4 olur, `4 ` basılır.
 * - Tur 4: `sayac <= 4` (`4 <= 4`) hâlâ `true` olduğundan girer, `sayac` 4->5 olur, `5 ` basılır.
 * - Tur 5: `5 <= 4` `false` olur ve döngü biter.
 *
 * Yeni Ekran Çıktısı:
 * 2 3 4 5
 * Son değer: 5
 * (Güncelleme yerinin değişmesi hem yazdırılan sayıları 1 kaydırır hem de `5`'in basılmasına yol açar.)
 */
