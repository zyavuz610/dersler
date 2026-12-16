/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 * SORU: Aşağıdaki kodda 2 farklı derleme hatası bulunmaktadır.
 *       Bu hataları tespit ediniz ve nasıl düzeltileceğini açıklayınız.
 */

class KapsamVeSyntaxKaristirmaHatasi {
    public static void main(String[] args) {
        int secenek = 1;

        switch (secenek) {
            case 1:
                int sonuc = 100;
                System.out.println(sonuc);
                break;
            case 2:
                int sonuc = 200;
                System.out.println(sonuc);
                break;
        }

        switch (secenek) {
            case 1 -> System.out.println("Birinci");
            case 2:
                System.out.println("İkinci");
                break;
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Derleme Hataları:
 * 1. Değişken Kapsamı (Variable Scope) Çakışması (`int sonuc = 200;`):
 *    - Klasik `switch` bloğunun içi tek bir ortak kapsamdır (scope).
 *    - `case 1` içinde tanımlanan `sonuc` değişkeni `case 2` içinde de geçerlidir;
 *      tekrar `int sonuc` tanımlamak `variable sonuc is already defined` hatası verir.
 *    - Çözüm: Her `case` kendi süslü parantez bloğu `{ ... }` içine alınabilir veya
 *      değişken `switch` dışında bir kez tanımlanabilir.
 *
 * 2. Geleneksel ve Modern Syntax'ı Karıştırma (2. `switch` bloğu):
 *    - Aynı `switch` içinde hem modern ok (`->`) hem geleneksel iki nokta (`:`)
 *      sözdizimi birlikte kullanılamaz (`different case kinds used in the switch`).
 *    - Çözüm: Tüm `case` etiketleri ya `->` ya da `:` ile yazılmalıdır.
 */
