/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki programın mevcut ekran çıktısı nedir?
 * DEĞİŞİKLİK SENARYOSU:
 *   a) `int x = 10;` değeri `int x = 2;` yapılırsa ekran çıktısı ne olur?
 *   b) `x = 10` sabit tutularak `do-while` döngüsü klasik `while (x < 5) { ... }`
 *      döngüsüne dönüştürülürse ekran çıktısı nasıl değişir?
 */

class WhileDonusumDegisiklik {
    public static void main(String[] args) {
        int x = 10;
        int tur = 0;

        do {
            tur++;
            x += 2;
            System.out.println("Tur " + tur + ": x=" + x);
        } while (x < 5);

        System.out.println("Toplam tur: " + tur);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı (`x = 10` ve `do-while` ile):
 * Tur 1: x=12
 * Toplam tur: 1
 *
 * Değişiklik Sonuçları:
 * a) `int x = 2;` yapılırsa:
 *    - Tur 1: `tur = 1`, `x = 4` -> `Tur 1: x=4` -> `4 < 5` (`true`)
 *    - Tur 2: `tur = 2`, `x = 6` -> `Tur 2: x=6` -> `6 < 5` (`false`)
 *    - Çıktı:
 *      Tur 1: x=4
 *      Tur 2: x=6
 *      Toplam tur: 2
 *
 * b) `x = 10` ile `while (x < 5)` döngüsüne çevrilirse:
 *    - `while` ön koşullu olduğu için `10 < 5` (`false`) kontrolünde döngüye HİÇ girilmez.
 *    - Çıktı:
 *      Toplam tur: 0
 */
