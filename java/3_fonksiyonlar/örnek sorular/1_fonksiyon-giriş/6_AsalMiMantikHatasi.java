/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program bir sayının asal olup olmadığını kontrol etmek için yazılmıştır.
 * Kod derlenip çalışmakta fakat yanlış sonuçlar üretmektedir.
 * Bu koddaki mantık hatalarını bulunuz, mevcut çıktıyı yazınız ve kodu düzeltiniz.
 */
class AsalMiMantikHatasi {

    public static boolean asalMi(int sayi) {
        for (int i = 2; i < sayi; i++) {
            if (sayi % i == 0) {
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("1 asal mı?  : " + asalMi(1));
        System.out.println("9 asal mı?  : " + asalMi(9));
        System.out.println("15 asal mı? : " + asalMi(15));
        System.out.println("7 asal mı?  : " + asalMi(7));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Hatalı) Ekran Çıktısı:
 *   1 asal mı?  : true
 *   9 asal mı?  : true
 *   15 asal mı? : true
 *   7 asal mı?  : true
 *
 * Mantık Hataları:
 * 1. Döngü içindeki 'else { return true; }' ifadesi:
 *    i = 2 iken sayı 2'ye bölünmüyorsa (tüm tek sayılar için) döngü daha ilk turda
 *    'return true' ile sonlanır. Böylece 9 (3'e bölünür) ve 15 (3 ve 5'e bölünür)
 *    gibi tek bileşik sayılar hatalı şekilde asal kabul edilir.
 * 2. sayi <= 1 kontrolünün olmaması:
 *    1 ve negatif sayılar asal değildir. Ancak sayi = 1 iken döngüye hiç girilmez
 *    ve metot doğrudan 'return true' döndürür.
 *
 * Düzeltilmiş Metot:
 *   public static boolean asalMi(int sayi) {
 *       if (sayi <= 1) return false;
 *       for (int i = 2; i < sayi; i++) {
 *           if (sayi % i == 0) {
 *               return false;
 *           }
 *       }
 *       return true;
 *   }
 */
