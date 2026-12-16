/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kod diziyi sıralamadan tek döngüde en büyük ikinci (distinct) elemanı bulmaktadır.
 *       1) Mevcut kodun ekran çıktısı nedir?
 *       2) DEĞİŞİKLİK SENARYOSU:
 *          `else if (s > ikinci && s != enBuyuk)` koşulu `else if (s > ikinci)` şeklinde değiştirilirse
 *          ekran çıktısı ne olur? Neden?
 */

class Soru8_IkinciEnBuyukDegisiklik {
    public static void main(String[] args) {
        int[] sayilar = {10, 20, 20, 5, 15};

        int enBuyuk = Integer.MIN_VALUE;
        int ikinci = Integer.MIN_VALUE;

        for (int s : sayilar) {
            if (s > enBuyuk) {
                ikinci = enBuyuk;
                enBuyuk = s;
            } else if (s > ikinci && s != enBuyuk) {
                ikinci = s;
            }
        }

        System.out.println("En büyük: " + enBuyuk + ", İkinci en büyük: " + ikinci);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * 1) Mevcut kodun çıktısı:
 *    En büyük: 20, İkinci en büyük: 15
 *    Açıklama: İkinci `20` geldiğinde `s != enBuyuk` şartı yanlış olduğu için `ikinci` 20 yapılmaz; sonra `15` geldiğinde
 *    `15 > 10` ve `15 != 20` doğru olduğundan `ikinci = 15` olur.
 *
 * 2) `s != enBuyuk` kaldırılırsa çıktı:
 *    En büyük: 20, İkinci en büyük: 20
 *    Açıklama: İkinci `20` geldiğinde `20 > 20` yanlış olsa da `else if (20 > 10)` doğru olur ve `ikinci` değeri 20'ye güncellenir.
 */
