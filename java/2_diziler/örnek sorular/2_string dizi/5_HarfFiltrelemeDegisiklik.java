/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kod 'A' harfiyle başlayan şehirleri yazdırmaktadır.
 *       1) Mevcut kodun ekran çıktısı nedir?
 *       2) DEĞİŞİKLİK SENARYOSU:
 *          `if (sehir.startsWith("A"))` satırı `if (sehir.toUpperCase().startsWith("A"))` yapılırsa çıktı nasıl değişir?
 */

class Soru5_HarfFiltrelemeDegisiklik {
    public static void main(String[] args) {
        String[] sehirler = {"Ankara", "antalya", "Trabzon", "Amasya", "Bursa"};

        for (String sehir : sehirler) {
            if (sehir.startsWith("A")) {
                System.out.println(sehir);
            }
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * 1) Mevcut kodun çıktısı:
 *    Ankara
 *    Amasya
 *    Açıklama: `startsWith("A")` büyük/küçük harf duyarlıdır; küçük `'a'` ile başlayan `"antalya"` eşleşmez.
 *
 * 2) Değişiklik sonrası çıktı:
 *    Ankara
 *    antalya
 *    Amasya
 *    Açıklama: `sehir.toUpperCase()` geçici olarak büyük harfli kopya üretir ("ANTALYA"), bu sayede `"A"` ile başlar.
 *    Ancak `String` değişmez (immutable) olduğu için `System.out.println(sehir)` yine orijinal hali olan `"antalya"`yı basar.
 */
