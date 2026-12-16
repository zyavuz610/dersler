/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki rekürsif metot verilen bir String'i tersine çevirmektedir.
 * Verilen değişiklik yapılırsa program nasıl çalışır ve ekran çıktısı ne olur?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * tersCevir metodundaki
 *   return metin.charAt(metin.length() - 1) + tersCevir(metin.substring(0, metin.length() - 1));
 * satırı, toplama sırası ters çevrilerek
 *   return tersCevir(metin.substring(0, metin.length() - 1)) + metin.charAt(metin.length() - 1);
 * şeklinde değiştirilirse ekran çıktısı ne olur?
 */
class StringTersCevirDegisiklik {

    public static String tersCevir(String metin) {
        if (metin == null || metin.length() <= 1) {
            return metin;
        }
        return metin.charAt(metin.length() - 1)
                + tersCevir(metin.substring(0, metin.length() - 1));
    }

    public static void main(String[] args) {
        System.out.println("Sonuç: " + tersCevir("JAVA"));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Kodun Çıktısı:
 *   Sonuç: AVAJ
 *   ('A' + tersCevir("JAV") -> 'A' + 'V' + 'A' + "J" = "AVAJ")
 *
 * Değişiklik Sonrası Ekran Çıktısı:
 *   Sonuç: JAVA
 *
 * Açıklama:
 * String birleştirme (+) işleminde sıra önemlidir (değişme özelliği yoktur).
 * Son karakter, rekürsif çağrının SAĞINA eklendiğinde:
 * - tersCevir("JAVA") = tersCevir("JAV") + 'A'
 * - tersCevir("JAV")  = tersCevir("JA")  + 'V'
 * - tersCevir("JA")   = tersCevir("J")   + 'A'
 * - tersCevir("J")    = "J"
 * Geri sarma sırasında birleştirme: "J" + 'A' + 'V' + 'A' = "JAVA" olur; yani
 * metin hiç ters çevrilmeden olduğu gibi geri döner.
 */
