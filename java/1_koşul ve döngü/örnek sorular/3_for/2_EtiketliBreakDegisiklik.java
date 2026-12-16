/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki etiketli (labeled) döngünün mevcut ekran çıktısı nedir?
 * DEĞİŞİKLİK SENARYOSU:
 *   `break disDongu;` satırı etiket olmadan yalnızca `break;` şeklinde değiştirilirse
 *   ekran çıktısı nasıl değişir?
 */

class EtiketliBreakDegisiklik {
    public static void main(String[] args) {
        disDongu:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Durdu!");
                    break disDongu;
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
        System.out.println("Bitti.");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı (`break disDongu;` ile):
 * i=1, j=1
 * i=1, j=2
 * i=1, j=3
 * i=2, j=1
 * Durdu!
 * Bitti.
 * (Etiketli break en dıştaki döngüyü de tamamen kırar; i=3 hiç çalışmaz.)
 *
 * Değişiklik Sonucu (sadece `break;` yazıldığında):
 * - `break;` yalnızca içteki `j` döngüsünü sonlandırır.
 * - `i = 2` için `j = 2` ve `j = 3` atlanır, ancak dış döngü `i = 3` ile devam eder.
 * Yeni Ekran Çıktısı:
 * i=1, j=1
 * i=1, j=2
 * i=1, j=3
 * i=2, j=1
 * Durdu!
 * i=3, j=1
 * i=3, j=2
 * i=3, j=3
 * Bitti.
 */
