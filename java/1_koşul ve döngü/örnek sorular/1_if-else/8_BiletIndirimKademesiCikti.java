/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı ne olur?
 *       Operatör önceliğine (`&&` ve `||`) dikkat ederek adım adım açıklayınız.
 */

class BiletIndirimKademesiCikti {
    public static void main(String[] args) {
        int yas = 20;
        boolean ogrenciMi = false;
        boolean haftasonu = true;
        double fiyat = 200.0;

        if (yas < 18 || yas > 65 && !haftasonu) {
            fiyat *= 0.5;
            System.out.println("Tarife: Özel İndirim");
        } else if (ogrenciMi || yas <= 24 && haftasonu) {
            fiyat -= 40.0;
            System.out.println("Tarife: Genç Haftasonu");
        } else {
            System.out.println("Tarife: Standart");
        }

        System.out.println("Ödenecek Tutar: " + fiyat + " TL");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Tarife: Genç Haftasonu
 * Ödenecek Tutar: 160.0 TL
 *
 * Adım Adım Açıklama:
 * - Java'da `&&` (VE) operatörü `||` (VEYA) operatöründen daha yüksek önceliğe sahiptir.
 * 1. İlk koşul: `yas < 18 || (yas > 65 && !haftasonu)`
 *    - `yas > 65 && !haftasonu` -> `false && false` -> `false`
 *    - `yas < 18 || false` -> `false || false` -> `false` (ilk bloğa girilmez).
 *
 * 2. İkinci koşul: `ogrenciMi || (yas <= 24 && haftasonu)`
 *    - `yas <= 24 && haftasonu` -> `true && true` -> `true`
 *    - `false || true` -> `true` (ikinci bloğa girilir).
 *
 * 3. `fiyat` 200.0'dan 40.0 eksilerek 160.0 olur ve ilgili satırlar ekrana basılır.
 */
