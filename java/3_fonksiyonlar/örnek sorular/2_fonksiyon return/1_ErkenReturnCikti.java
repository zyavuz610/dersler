/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı çalıştırıldığında ekran çıktısı ne olur?
 * Çoklu return ifadelerinin metodun akışını nasıl sonlandırdığını adım adım izleyiniz.
 */
class ErkenReturnCikti {

    public static int islem(int n) {
        System.out.println("A: n=" + n);
        if (n % 2 == 0) {
            if (n > 5) {
                System.out.println("B: n=" + n);
                return n * 2;
            }
            System.out.println("C: n=" + n);
            return n + 10;
        }
        System.out.println("D: n=" + n);
        return 0;
    }

    public static void main(String[] args) {
        int s1 = islem(8);
        System.out.println("Sonuç 1: " + s1);
        int s2 = islem(4);
        System.out.println("Sonuç 2: " + s2);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * A: n=8
 * B: n=8
 * Sonuç 1: 16
 * A: n=4
 * C: n=4
 * Sonuç 2: 14
 *
 * Açıklama:
 * 1. islem(8) çağrısı:
 *    - "A: n=8" yazdırılır.
 *    - 8 % 2 == 0 doğru, 8 > 5 doğru -> "B: n=8" yazdırılır.
 *    - return 8 * 2 (16) çalıştığı anda metot hemen sonlanır; C ve D satırları çalışmaz.
 *    - main'de "Sonuç 1: 16" yazdırılır.
 * 2. islem(4) çağrısı:
 *    - "A: n=4" yazdırılır.
 *    - 4 % 2 == 0 doğru, 4 > 5 yanlış -> içteki if atlanır, "C: n=4" yazdırılır.
 *    - return 4 + 10 (14) çalışır ve metot sonlanır; D satırı çalışmaz.
 *    - main'de "Sonuç 2: 14" yazdırılır.
 */
