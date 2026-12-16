/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı Hatası)
 *
 * SORU:
 * Aşağıdaki rekürsif program derlenmekte fakat çalıştırıldığında çökerek hata
 * vermektedir.
 * 1) Hangi çağrı hataya yol açar?
 * 2) Oluşan hatanın adı ve nedeni nedir?
 * 3) Taban durumu nasıl düzeltilmelidir?
 */
class StackOverflowHata {

    public static int ciftToplam(int n) {
        if (n == 0) {
            return 0;
        }
        return n + ciftToplam(n - 2);
    }

    public static void main(String[] args) {
        System.out.println("6 için: " + ciftToplam(6));
        System.out.println("5 için: " + ciftToplam(5));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * 1. Hataya Yol Açan Çağrı:
 *    ciftToplam(6) sorunsuz çalışır (6 -> 4 -> 2 -> 0) ve 12 yazdırır.
 *    Ancak ciftToplam(5) çağrısı hataya yol açar.
 *
 * 2. Hatanın Adı ve Nedeni:
 *    java.lang.StackOverflowError
 *    n = 5 için çağrılar: 5 -> 3 -> 1 -> -1 -> -3 -> -5 -> ... şeklinde ilerler.
 *    n hiçbir zaman tam olarak 0'a eşit olmadığı için 'if (n == 0)' taban durumunu
 *    atlar ve sonsuz özyinelemeye girer. Call Stack belleği dolunca program çöker.
 *
 * 3. Düzeltme:
 *    Taban durumu negatif değerleri de kapsayacak şekilde 'if (n <= 0) return 0;'
 *    yapılmalıdır. (Sadece çift sayılar toplanacaksa n tek iken n-1'den de başlatılabilir.)
 */
