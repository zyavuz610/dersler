/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki program kullanıcıya en fazla 3 PIN deneme hakkı tanımakta ve
 *       doğru PIN (6161) girildiğinde döngüyü hemen sonlandırmayı amaçlamaktadır.
 *       Ancak 2. denemede doğru PIN girilmesine rağmen program 3. denemeyi de yapmaktadır.
 *       Bu koddaki mantık hatası nedir?
 */

class PinHakSayaciMantikHatasi {
    public static void main(String[] args) {
        int dogruPin = 6161;
        int[] denemeler = {1234, 6161, 9999};
        int kalanHak = 3;
        int indeks = 0;
        int girilen;

        do {
            girilen = denemeler[indeks];
            indeks++;
            kalanHak--;
            System.out.println("Denenen: " + girilen + " | Kalan hak: " + kalanHak);
        } while (girilen != dogruPin || kalanHak > 0);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Hatalı Çıktı:
 * Denenen: 1234 | Kalan hak: 2
 * Denenen: 6161 | Kalan hak: 1
 * Denenen: 9999 | Kalan hak: 0
 *
 * Mantık Hatası (`||` yerine `&&` kullanılmalıydı):
 * - 2. turda `girilen = 6161` olduğundan `girilen != dogruPin` ifadesi `false` olur,
 *   FAKAT `kalanHak = 1` olduğundan `kalanHak > 0` ifadesi `true` döner.
 * - Koşulda `||` (VEYA) kullanıldığı için `false || true` -> `true` olur ve doğru PIN
 *   girildiği halde döngü 3. tura devam eder!
 * - (Hatta son denemede yanlış girilseydi `girilen != dogruPin` `true` olacağı için
 *   `kalanHak == 0` olsa bile döngü bitmeyecek ve `ArrayIndexOutOfBoundsException` verecekti.)
 *
 * Düzeltme:
 * Hem PIN yanlışsa HEM DE hâlâ hak varsa devam etmelidir:
 *   while (girilen != dogruPin && kalanHak > 0);
 */
