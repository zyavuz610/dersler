/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kodda 2 adet mantık hatası vardır.
 *       Program çalıştırıldığında beklenmeyen ekran çıktısı ne olur?
 *       Hataların nedenini ve doğru yazımını açıklayınız.
 */

class BooleanAtamaVeNoktaliVirgulMantik {
    public static void main(String[] args) {
        boolean aktif = false;
        int yas = 14;

        if (aktif = true) {
            System.out.println("Hesap aktif.");
        }

        if (yas >= 18);
        {
            System.out.println("Ehliyet alabilir.");
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Hatalı Çıktı:
 * Hesap aktif.
 * Ehliyet alabilir.
 *
 * Mantık Hataları:
 * 1. `if (aktif = true)`:
 *    - Eşitlik kontrolü (`==`) yerine atama (`=`) operatörü kullanılmıştır.
 *    - `aktif` değişkeni `boolean` olduğu için derleyici hata vermez; `aktif`'e `true`
 *      atanır ve ifadenin sonucu `true` döndüğü için bloğa yanlışlıkla girilir.
 *    - Doğrusu: `if (aktif)` veya `if (aktif == true)`
 *
 * 2. `if (yas >= 18);`:
 *    - `if` parantezinin sonuna konulan noktalı virgül (`;`), `if` gövdesini boş bir
 *      ifade olarak hemen sonlandırır.
 *    - Altındaki `{ System.out.println("Ehliyet alabilir."); }` bloğu `if`'ten bağımsız
 *      sıradan bir blok haline gelir ve yaş 14 olmasına rağmen HER ZAMAN çalışır.
 *    - Doğrusu: `if` satırının sonundaki `;` kaldırılmalıdır -> `if (yas >= 18) { ... }`
 */
