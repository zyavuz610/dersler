/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program bir sayının faktöriyelini ve üssünü rekürsif olarak hesaplamak
 * için yazılmıştır. Kod derlenip çalışmakta ancak tüm çağrılarda 0 sonucunu
 * üretmektedir. Bu koddaki mantık hatasını bulunuz ve düzeltiniz.
 */
class TabanDurumuMantikHatasi {

    public static long faktoriyel(int n) {
        if (n <= 1) {
            return 0;
        }
        return n * faktoriyel(n - 1);
    }

    public static int usAl(int taban, int us) {
        if (us == 0) {
            return 0;
        }
        return taban * usAl(taban, us - 1);
    }

    public static void main(String[] args) {
        System.out.println("5!   = " + faktoriyel(5));
        System.out.println("2^4  = " + usAl(2, 4));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Hatalı) Ekran Çıktısı:
 *   5!   = 0
 *   2^4  = 0
 *
 * Mantık Hatası:
 * Hem faktoriyel hem de usAl metotları çarpma işlemi üzerine kuruludur.
 * Çarpma işleminin etkisiz elemanı 1, yutan elemanı 0'dır.
 * Taban durumunda (n <= 1 veya us == 0) hatalı şekilde 'return 0;' yazıldığı için
 * geri sarma (unwinding) aşamasında yapılan tüm çarpmalar 0 ile çarpılır ve sonuç
 * her zaman 0 çıkar (5 * 4 * 3 * 2 * 0 = 0; 2 * 2 * 2 * 2 * 0 = 0).
 *
 * Düzeltme:
 * Her iki metodun taban durumunda da 'return 1;' yazılmalıdır.
 * Düzeltme sonrası çıktı:
 *   5!   = 120
 *   2^4  = 16
 */
