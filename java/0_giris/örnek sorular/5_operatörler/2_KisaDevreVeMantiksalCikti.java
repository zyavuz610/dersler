/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki programda kısa devre (short-circuit) mantıksal operatörler
 * kullanılmıştır. Program çalıştırıldığında ekran çıktısı ne olur?
 */
class KisaDevreVeMantiksalCikti {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;

        boolean r1 = (x > 10) && (++x > 5);
        boolean r2 = (y == 10) || (++y > 10);

        System.out.println("r1: " + r1 + ", x: " + x);
        System.out.println("r2: " + r2 + ", y: " + y);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * r1: false, x: 5
 * r2: true, y: 10
 *
 * Açıklama:
 * 1. r1 satırında (x > 10) -> (5 > 10) false'tur. '&&' (VE) operatöründe sol
 *    taraf false olduğu için kısa devre gerçekleşir; sağdaki (++x > 5) ifadesi
 *    HİÇ ÇALIŞTIRILMAZ. Bu nedenle x 5 olarak kalır ve r1 = false olur.
 * 2. r2 satırında (y == 10) -> true'dur. '||' (VEYA) operatöründe sol taraf
 *    true olduğu için kısa devre gerçekleşir; sağdaki (++y > 10) ifadesi
 *    HİÇ ÇALIŞTIRILMAZ. Bu nedenle y 10 olarak kalır ve r2 = true olur.
 */
