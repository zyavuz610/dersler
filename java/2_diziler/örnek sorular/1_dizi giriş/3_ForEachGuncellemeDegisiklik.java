/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kodda for-each döngüsü ile dizinin tüm elemanları 2 katına çıkarılmaya çalışılmaktadır.
 *       1) Mevcut kodun ekran çıktısı nedir?
 *       2) DEĞİŞİKLİK SENARYOSU: for-each döngüsü yerine aşağıdaki klasik for döngüsü yazılırsa ekran çıktısı ne olur?
 *          for (int i = 0; i < puanlar.length; i++) {
 *              puanlar[i] = puanlar[i] * 2;
 *          }
 */

import java.util.Arrays;

class Soru3_ForEachGuncellemeDegisiklik {
    public static void main(String[] args) {
        int[] puanlar = {10, 20, 30};

        for (int p : puanlar) {
            p = p * 2;
        }

        System.out.println(Arrays.toString(puanlar));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * 1) Mevcut kodun çıktısı:
 *    [10, 20, 30]
 *    Açıklama: `for-each` döngüsündeki `p` değişkeni her adımda dizideki elemanın bir kopyasını tutar.
 *    `p = p * 2;` yalnızca bu yerel kopyayı değiştirir; dizinin orijinal elemanları değişmez.
 *
 * 2) Değişiklik sonrası çıktı:
 *    [20, 40, 60]
 *    Açıklama: Klasik `for` döngüsünde `puanlar[i]` üzerinden doğrudan dizinin ilgili indeksine yazma yapıldığı için
 *    elemanlar kalıcı olarak 2 katına çıkar.
 */
