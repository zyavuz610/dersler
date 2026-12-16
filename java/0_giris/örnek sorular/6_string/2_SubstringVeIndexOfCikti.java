/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı çalıştırıldığında ekran çıktısı ne olur?
 * İndislerin 0'dan başladığına ve substring(bas, bit) metodunda bitiş
 * indisinin dahil olmadığına dikkat ediniz.
 */
class SubstringVeIndexOfCikti {
    public static void main(String[] args) {
        String kelime = "Kahramanmaraş";

        System.out.println(kelime.length());
        System.out.println(kelime.charAt(0) + "-" + kelime.charAt(kelime.length() - 1));
        System.out.println(kelime.substring(0, 8));
        System.out.println(kelime.substring(8));
        System.out.println(kelime.indexOf("a"));
        System.out.println(kelime.lastIndexOf("a"));
        System.out.println(kelime.indexOf("z"));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * 13
 * K-ş
 * Kahraman
 * maraş
 * 1
 * 11
 * -1
 *
 * Açıklama:
 * İndisler: K(0) a(1) h(2) r(3) a(4) m(5) a(6) n(7) m(8) a(9) r(10) a(11) ş(12)
 * - length()           : Toplam 13 karakter.
 * - charAt(0) / (12)   : İlk karakter 'K', son karakter 'ş' -> "K-ş".
 * - substring(0, 8)    : 0'dan 8'e kadar (8 hariç, yani 0..7) -> "Kahraman".
 * - substring(8)       : 8. indisten sona kadar -> "maraş".
 * - indexOf("a")       : 'a' harfinin ilk geçtiği indis -> 1.
 * - lastIndexOf("a")   : 'a' harfinin son geçtiği indis -> 11.
 * - indexOf("z")       : Metinde bulunmadığı için -1 döner.
 */
