/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kod 3 öğrencinin sınav notlarının satır toplamlarını ekrana yazdırmaktadır.
 *       1) Mevcut kodun ekran çıktısı nedir?
 *       2) DEĞİŞİKLİK SENARYOSU:
 *          `int satirToplami = 0;` satırı dış for döngüsünün hemen ÖNCESİNE (dışına) taşınırsa ekran çıktısı ne olur?
 */

class Soru6_SatirSutunToplamDegisiklik {
    public static void main(String[] args) {
        int[][] notlar = {
            {70, 80},
            {60, 65},
            {85, 90}
        };

        for (int i = 0; i < notlar.length; i++) {
            int satirToplami = 0;
            for (int j = 0; j < notlar[i].length; j++) {
                satirToplami += notlar[i][j];
            }
            System.out.println((i + 1) + ". Öğrenci: " + satirToplami);
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * 1) Mevcut kodun çıktısı:
 *    1. Öğrenci: 150
 *    2. Öğrenci: 125
 *    3. Öğrenci: 175
 *
 * 2) `int satirToplami = 0;` dış döngünün dışına taşınırsa çıktı:
 *    1. Öğrenci: 150
 *    2. Öğrenci: 275
 *    3. Öğrenci: 450
 *    Açıklama: Her öğrenci için toplam sıfırlanmadığından bir önceki öğrencinin puanı bir sonrakinin üzerine eklenerek
 *    kümülatif (birikimli) toplam yazdırılır.
 */
