/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kod bir diziyi sondan başa doğru yazdırmaktadır.
 *       DEĞİŞİKLİK SENARYOSU:
 *       a) Döngü koşulu `i >= 0` yerine `i > 0` yapılırsa ekran çıktısı ne olur?
 *       b) Başlangıç değeri `i = notlar.length - 1` yerine `i = notlar.length` yapılırsa ne olur?
 */

class Soru4_TersGezinmeDegisiklik {
    public static void main(String[] args) {
        int[] notlar = {80, 95, 70, 85};

        for (int i = notlar.length - 1; i >= 0; i--) {
            System.out.print(notlar[i] + " ");
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut kodun çıktısı: 85 70 95 80
 *
 * a) `i > 0` yapılırsa çıktı:
 *    85 70 95
 *    Açıklama: `i = 0` olduğunda döngü sonlanır; bu yüzden dizinin ilk elemanı olan `notlar[0]` (80) yazdırılmaz.
 *
 * b) `i = notlar.length` yapılırsa:
 *    Program çalışma zamanında `ArrayIndexOutOfBoundsException` hatası vererek çöker.
 *    Açıklama: 4 elemanlı dizinin geçerli indeksleri 0, 1, 2, 3'tür. İlk adımda `notlar[4]` erişimi sınır dışıdır.
 */
