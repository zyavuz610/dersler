/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki iç içe `for` döngüsünde `continue` ve `break` ifadelerinin
 *       etkisini adım adım takip ederek ekran çıktısını bulunuz.
 */

class IcIceForContinueBreakCikti {
    public static void main(String[] args) {
        int sayac = 0;

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (j == 3) {
                    continue;
                }
                if (i == 4) {
                    break;
                }
                sayac++;
            }
        }

        System.out.println("Sonuç Sayaç: " + sayac);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Sonuç Sayaç: 16
 *
 * Adım Adım Açıklama:
 * - Dış döngü `i = 1, 2, 3, 4, 5` için 5 kez döner.
 * - `i = 1, 2, 3` ve `i = 5` olduğunda:
 *   - İç döngü `j = 1, 2, 3, 4, 5` değerlerini alır.
 *   - `j == 3` olduğunda `continue` çalışır ve o turda `sayac++` atlanır.
 *   - Kalan 4 turda (`j = 1, 2, 4, 5`) `sayac` 1 artar -> Her bir `i` için +4.
 * - `i = 4` olduğunda:
 *   - `j = 1` iken `if (i == 4)` doğru olur ve `break` çalışır.
 *   - Etiketsiz `break` SADECE içteki (`j`) döngüyü kırar; dış döngü `i = 5` ile devam eder!
 *   - Dolayısıyla `i = 4` turunda `sayac` hiç artmaz (+0).
 * - Toplam: 4 (i=1) + 4 (i=2) + 4 (i=3) + 0 (i=4) + 4 (i=5) = 16.
 */
