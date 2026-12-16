/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı Hatası)
 *
 * SORU:
 * Aşağıdaki faktöriyel hesaplayan rekürsif metotta 'n - 1' yerine 'n--' kullanılmıştır.
 * Program çalıştırıldığında ne olur? Hatanın adını ve teknik nedenini açıklayınız.
 */
class ParametreKucultmemeHata {

    public static long faktoriyel(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * faktoriyel(n--);
    }

    public static void main(String[] args) {
        System.out.println("5! = " + faktoriyel(5));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Oluşan Hata:
 * java.lang.StackOverflowError (Çalışma Zamanı Hatası)
 *
 * Neden:
 * 'n--' (sonradan azaltma / post-decrement) operatörü, değişkenin ÖNCE eski değerini
 * metoda argüman olarak gönderir, azaltma işlemini sonra yapar.
 * Dolayısıyla faktoriyel(5) kendi içinde tekrar faktoriyel(5) çağırır; o da yine
 * faktoriyel(5) çağırır. Parametre hiç küçülmediği için taban durumuna (n <= 1)
 * asla ulaşılamaz ve Call Stack taşar.
 *
 * Düzeltme:
 * 'return n * faktoriyel(n - 1);' kullanılmalıdır.
 * (Not: '--n' kullanmak da mevcut çarpımdaki n'i veya okunabilirliği bozabileceğinden
 * rekürsif çağrılarda her zaman 'n - 1' tercih edilir.)
 */
