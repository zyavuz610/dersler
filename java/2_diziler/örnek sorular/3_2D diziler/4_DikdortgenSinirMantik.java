/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kod 2 satır ve 4 sütundan oluşan tablodaki TÜM elemanların toplamını (36) hesaplamak istemektedir.
 *       Kod hata vermeden çalışıyor ancak ekrana 14 yazıyor. Koddaki mantık hatası nedir ve nasıl düzeltilir?
 */

class Soru4_DikdortgenSinirMantik {
    public static void main(String[] args) {
        int[][] tablo = {
            {1, 2, 3, 4},
            {5, 6, 7, 8}
        };

        int toplam = 0;
        for (int i = 0; i < tablo.length; i++) {
            for (int j = 0; j < tablo.length; j++) {
                toplam += tablo[i][j];
            }
        }

        System.out.println("Toplam: " + toplam);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı: Toplam: 14 (1 + 2 + 5 + 6 = 14)
 *
 * Mantık Hatası:
 * - İç döngüde sütun sınırı olarak `tablo[i].length` (4) yerine `tablo.length` (satır sayısı = 2) yazılmıştır.
 * - Bu yüzden her satırın sadece ilk 2 sütunu (j = 0, 1) toplanmış, 2. ve 3. sütunlar (3, 4, 7, 8) hiç gezilmemiştir.
 *
 * Düzeltme:
 * - İç döngü koşulu `for (int j = 0; j < tablo[i].length; j++)` yapılmalıdır.
 * - Düzeltme sonrası doğru çıktı: Toplam: 36
 */
