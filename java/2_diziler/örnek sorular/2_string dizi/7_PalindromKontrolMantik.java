/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kod bir String dizisindeki palindrom (tersten okunuşu kendisine eşit) kelimeleri bulmayı amaçlamaktadır.
 *       Beklenen çıktı "kayak", "radar", "madam" olması gerekirken yalnızca "kayak" yazdırılıyor.
 *       Koddaki mantık hatası nedir ve nasıl düzeltilir?
 */

class Soru7_PalindromKontrolMantik {
    public static void main(String[] args) {
        String[] kelimeler = {"kayak", "java", "radar", "kod", "madam"};
        String ters = "";

        for (String kelime : kelimeler) {
            for (int i = kelime.length() - 1; i >= 0; i--) {
                ters += kelime.charAt(i);
            }
            if (kelime.equals(ters)) {
                System.out.println("Palindrom: " + kelime);
            }
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı:
 * Palindrom: kayak
 *
 * Mantık Hatası:
 * - `String ters = "";` değişkeni dış döngünün dışında tanımlanmış ve her yeni kelimeye geçildiğinde sıfırlanmamıştır.
 * - 1. turda `ters` = "kayak" olur (eşleşir).
 * - 2. turda `ters` = "kayakavaj" olur.
 * - 3. turda `ters` = "kayakavajradar" olur ve "radar" ile eşleşmez!
 *
 * Düzeltme:
 * - `String ters = "";` satırı dış `for` döngüsünün içine alınmalıdır ki her kelime için sıfırdan başlasın.
 */
