/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı ne olur?
 *       `do-while` döngüsünün çalışma sırasına göre adım adım açıklayınız.
 */

class KosulBastanYanlisCikti {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        do {
            a += b;
            b *= 2;
            System.out.println("a=" + a + ", b=" + b);
        } while (a < 10);

        System.out.println("Döngü Sonrası: a=" + a + ", b=" + b);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * a=15, b=10
 * Döngü Sonrası: a=15, b=10
 *
 * Adım Adım Açıklama:
 * 1. `do-while` son koşullu (exit-controlled) bir döngüdür; koşul baştan `false`
 *    olsa bile gövde en az 1 kez kesinlikle çalışır.
 * 2. 1. Tur:
 *    - `a += b` -> `a = 10 + 5 = 15`
 *    - `b *= 2` -> `b = 5 * 2 = 10`
 *    - Ekrana `a=15, b=10` yazdırılır.
 * 3. Tur sonunda `while (a < 10)` test edilir: `15 < 10` -> `false` olduğundan döngü biter.
 * 4. Döngü sonrası satır çalışır ve `Döngü Sonrası: a=15, b=10` yazdırılır.
 */
