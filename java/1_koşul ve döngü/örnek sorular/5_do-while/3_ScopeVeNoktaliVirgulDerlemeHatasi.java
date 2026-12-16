/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 * SORU: Aşağıdaki Java kodunda derleme hatasına yol açan 2 farklı sorun vardır.
 *       Bu hataları tespit ediniz ve kodun doğru halini yazınız.
 */

class ScopeVeNoktaliVirgulDerlemeHatasi {
    public static void main(String[] args) {
        int toplam = 0;

        do {
            int sayi = 5;
            toplam += sayi;
        } while (sayi < 10)

        System.out.println("Toplam: " + toplam);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Derleme Hataları:
 * 1. Değişken Kapsamı (Variable Scope) Hatası (`while (sayi < 10)`):
 *    - `int sayi = 5;` değişkeni `do { ... }` bloğunun içinde tanımlandığı için
 *      kapanış süslü parantezinde (`}`) kapsamı sona erer.
 *    - `while (sayi < 10)` ifadesi bloğun dışında kaldığından `cannot find symbol:
 *      variable sayi` derleme hatası verir.
 *    - Çözüm: `int sayi;` değişkeni `do` bloğundan ÖNCE tanımlanmalıdır.
 *
 * 2. Eksik Noktalı Virgül (`;`) Hatası (`while (sayi < 10)`):
 *    - `do-while` döngüsünün sonundaki `while (koşul);` ifadesinde noktalı virgül
 *      koymak ZORUNLUDUR; unutulursa `';' expected` derleme hatası oluşur.
 *
 * Not: Bu iki derleme hatası düzeltildiğinde (`int sayi;` dışarı alınıp `;` eklendiğinde),
 *      `sayi` her turda 5 olarak kalacağından döngünün sonlanması için `sayi` değerinin
 *      güncellenmesi (örn. `sayi++;`) de gerekir.
 */
