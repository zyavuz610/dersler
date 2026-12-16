/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı nedir? Nedenini açıklayınız.
 */

class Soru2_StringEsitlikVeAramaCikti {
    public static void main(String[] args) {
        String[] kullanicilar = {"admin", "moderator", "ogrenci"};
        String aranan1 = new String("admin");
        String aranan2 = "ADMIN";

        System.out.println("1: " + (kullanicilar[0] == aranan1));
        System.out.println("2: " + kullanicilar[0].equals(aranan1));
        System.out.println("3: " + kullanicilar[0].equals(aranan2));
        System.out.println("4: " + kullanicilar[0].equalsIgnoreCase(aranan2));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * 1: false
 * 2: true
 * 3: false
 * 4: true
 *
 * Açıklama:
 * - `==` operatörü String içeriklerini değil bellek adreslerini (referansları) karşılaştırır.
 *   `kullanicilar[0]` String havuzunda, `new String("admin")` ise Heap'te farklı bir nesne olduğundan `false` döner.
 * - `.equals()` karakter karakter içerik karşılaştırır -> `"admin"` ile `"admin"` eşit (`true`), `"ADMIN"` eşit değil (`false`).
 * - `.equalsIgnoreCase()` büyük/küçük harf duyarsız karşılaştırma yaptığı için `true` döner.
 */
