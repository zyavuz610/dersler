/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda String'in değişmezlik (immutability) özelliği
 * incelenmektedir. Belirtilen değişiklik yapılırsa ekran çıktısı nasıl değişir?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * 'ad.trim().toUpperCase();' satırı
 * 'ad = ad.trim().toUpperCase();' şeklinde değiştirilirse
 * eski ve yeni ekran çıktısı ne olur?
 */
class ImmutabilityDegisiklik {
    public static void main(String[] args) {
        String ad = "  ali  ";
        ad.trim().toUpperCase(); // DEĞİŞECEK SATIR

        System.out.println("[" + ad + "]");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Orijinal) Çıktı:
 * [  ali  ]
 *
 * Değişiklik Sonrası Çıktı:
 * [ALI]
 *
 * Açıklama:
 * - String nesneleri değişmezdir (immutable). 'ad.trim().toUpperCase()'
 *   çağrısı bellekte yeni bir "ALI" nesnesi üretir ancak bu yeni nesne
 *   'ad' değişkenine geri atanmadığı için kaybolur; orijinal 'ad' ("  ali  ")
 *   değişmeden kalır.
 * - 'ad = ad.trim().toUpperCase();' yazıldığında 'ad' artık yeni üretilen
 *   "ALI" nesnesini gösterir ve ekrana [ALI] basılır.
 */
