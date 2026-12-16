/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kodun mevcut ekran çıktısı nedir?
 * DEĞİŞİKLİK SENARYOSU:
 *   a) `default:` bloğunun içindeki `break;` satırı silinirse ekran çıktısı ne olur?
 *   b) `break;` silinmeden `int kod = 1;` yapılırsa ekran çıktısı ne olur?
 */

class DefaultKonumDegisiklik {
    public static void main(String[] args) {
        int kod = 99;

        switch (kod) {
            default:
                System.out.println("Bilinmeyen Kod");
                break;
            case 1:
                System.out.println("Başarılı");
                break;
            case 2:
                System.out.println("Hatalı");
                break;
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı:
 * Bilinmeyen Kod
 * (Java'da `default` bloğu en başta da yer alabilir; hiçbir `case` eşleşmediğinde çalışır.)
 *
 * Değişiklik Sonuçları:
 * a) `default:` içindeki `break;` silinirse:
 *    - `kod = 99` hiçbir `case` ile eşleşmediğinden `default:` çalışır ve `"Bilinmeyen Kod"`
 *      yazdırılır.
 *    - `break;` olmadığı için fall-through gerçekleşir ve altındaki `case 1:` bloğu da
 *      çalışarak `"Başarılı"` yazdırılır; `case 1`'deki `break` ile çıkılır.
 *    - Çıktı:
 *      Bilinmeyen Kod
 *      Başarılı
 *
 * b) `int kod = 1;` yapılırsa (`break;` dururken):
 *    - `default:` yalnızca hiçbir `case` eşleşmediğinde çalışır. `case 1` eşleştiği için
 *      en baştaki `default` atlanır, doğrudan `case 1:` çalışır.
 *    - Çıktı:
 *      Başarılı
 */
