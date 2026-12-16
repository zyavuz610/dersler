/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı ne olur?
 *       Adım adım takip ederek `a` ve `b` değişkenlerinin son değerlerini gösteriniz.
 */

class IfElseKisaDevreVePostfix {
    public static void main(String[] args) {
        int a = 15;
        int b = 20;

        if (a > 10 && b++ > 20) {
            System.out.println("Durum 1: a=" + a + ", b=" + b);
        } else if (a < 20 && ++b > 25) {
            System.out.println("Durum 2: a=" + a + ", b=" + b);
        } else {
            System.out.println("Durum 3: a=" + a + ", b=" + b);
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Durum 2: a=15, b=21
 *
 * Adım Adım Açıklama:
 * 1. İlk koşul: `a > 10 && b++ > 20`
 *    - `a > 10` -> `15 > 10` -> `true` olduğundan sağ taraf da değerlendirilir.
 *    - `b++ > 20` -> Postfix artırma olduğu için önce `b`'nin mevcut değeri (20)
 *      karşılaştırılır: `20 > 20` -> `false`. Ardından `b` 1 artarak 21 olur.
 *    - `true && false` -> `false` olduğu için ilk `if` bloğuna girilmez.
 *
 * 2. İkinci koşul: `a < 20 || ++b > 25`
 *    - `a < 20` -> `15 < 20` -> `true`.
 *    - `||` operatörü kısa devre (short-circuit) yaptığı için sol taraf `true`
 *      olduğunda sağ taraftaki `++b > 25` ifadesi HİÇ ÇALIŞTIRILMAZ!
 *    - Dolayısıyla `b` tekrar artmaz, 21 olarak kalır.
 *
 * 3. `else if` bloğu çalışır ve ekrana `Durum 2: a=15, b=21` yazdırılır.
 */
