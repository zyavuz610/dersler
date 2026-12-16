/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Öklid algoritmasıyla EBOB ve basamak toplamı hesaplayan aşağıdaki rekürsif
 * programın ekran çıktısı nedir? Her rekürsif çağrı adımını gösteriniz.
 */
class EbobVeBasamakCikti {

    public static int ebob(int a, int b) {
        System.out.println("ebob(" + a + ", " + b + ")");
        if (b == 0) {
            return a;
        }
        return ebob(b, a % b);
    }

    public static int basamakTopla(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + basamakTopla(n / 10);
    }

    public static void main(String[] args) {
        int e = ebob(48, 18);
        System.out.println("EBOB: " + e);
        System.out.println("Basamak Toplamı: " + basamakTopla(1453));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * ebob(48, 18)
 * ebob(18, 12)
 * ebob(12, 6)
 * ebob(6, 0)
 * EBOB: 6
 * Basamak Toplamı: 13
 *
 * Açıklama:
 * 1. Öklid EBOB izlemesi:
 *    - ebob(48, 18) -> 48 % 18 = 12 -> ebob(18, 12)
 *    - ebob(18, 12) -> 18 % 12 = 6  -> ebob(12, 6)
 *    - ebob(12, 6)  -> 12 % 6  = 0  -> ebob(6, 0)
 *    - ebob(6, 0)   -> b == 0 (taban durumu) -> 6 döndürür.
 * 2. basamakTopla(1453) izlemesi:
 *    3 + basamakTopla(145)
 *    = 3 + 5 + basamakTopla(14)
 *    = 3 + 5 + 4 + basamakTopla(1)
 *    = 3 + 5 + 4 + 1 + basamakTopla(0)
 *    = 3 + 5 + 4 + 1 + 0 = 13.
 */
