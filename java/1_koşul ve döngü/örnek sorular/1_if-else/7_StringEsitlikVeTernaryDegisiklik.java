/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki programın mevcut ekran çıktısı nedir?
 * DEĞİŞİKLİK SENARYOSU:
 *   `if (girilenSifre == gercekSifre)` satırı `if (girilenSifre.equals(gercekSifre))`
 *   olarak değiştirilirse ekran çıktısı nasıl değişir?
 */

class StringEsitlikVeTernaryDegisiklik {
    public static void main(String[] args) {
        String girilenSifre = new String("Ktu2026!");
        String gercekSifre = "Ktu2026!";

        boolean girisBasarili;
        if (girilenSifre == gercekSifre) {
            girisBasarili = true;
        } else {
            girisBasarili = false;
        }

        String durum = girisBasarili ? "Giriş Onaylandı" : "Şifre Hatalı";
        System.out.println("Durum: " + durum);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı:
 * Durum: Şifre Hatalı
 *
 * Açıklama:
 * - `new String("Ktu2026!")` bellekte (Heap) yeni bir nesne oluştururken, `"Ktu2026!"`
 *   String Havuzunda (String Pool) farklı bir adreste tutulur.
 * - `==` operatörü nesnelerin metin içeriğini değil, bellek adreslerini (referanslarını)
 *   karşılaştırır. Adresler farklı olduğu için sonuç `false` çıkar.
 *
 * Değişiklik Sonucu (`.equals()` kullanıldığında):
 * Ekran Çıktısı:
 * Durum: Giriş Onaylandı
 * - `.equals()` metodu iki `String`'in karakter içeriğini karşılaştırır; içerikler
 *   birebir aynı olduğundan `true` döner ve ternary operatörü `"Giriş Onaylandı"` üretir.
 */
