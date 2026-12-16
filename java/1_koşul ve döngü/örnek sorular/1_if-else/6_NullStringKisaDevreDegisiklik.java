/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kodun mevcut çıktısı nedir?
 * DEĞİŞİKLİK SENARYOSU:
 *   a) Koşuldaki `&&` operatörü yerine tek `&` yazılırsa ne olur?
 *   b) Koşul `if (kullaniciAdi.length() > 3 && kullaniciAdi != null)` şeklinde yer
 *      değiştirilirse ne olur?
 */

class NullStringKisaDevreDegisiklik {
    public static void main(String[] args) {
        String kullaniciAdi = null;

        if (kullaniciAdi != null && kullaniciAdi.length() > 3) {
            System.out.println("Geçerli kullanıcı adı: " + kullaniciAdi);
        } else {
            System.out.println("Kullanıcı adı boş veya geçersiz!");
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı:
 * Kullanıcı adı boş veya geçersiz!
 * (Çünkü `kullaniciAdi != null` ifadesi `false` döner ve `&&` kısa devre yaptığı için
 *  sağdaki `kullaniciAdi.length()` metodu hiç çağrılmaz.)
 *
 * Değişiklik Sonuçları:
 * a) `&&` yerine `&` yazılırsa:
 *    - Tek `&` operatörü kısa devre (short-circuit) YAPMAZ; sol taraf `false` olsa bile
 *      sağ tarafı da değerlendirir.
 *    - `null` referansı üzerinde `.length()` çağrıldığı için program çalışma zamanında
 *      `NullPointerException` fırlatarak çöker.
 *
 * b) Koşulların sırası değiştirilirse (`kullaniciAdi.length() > 3 && kullaniciAdi != null`):
 *    - İlk olarak `kullaniciAdi.length()` çalıştırılır.
 *    - `kullaniciAdi` değeri `null` olduğundan yine çalışma zamanında
 *      `NullPointerException` hatası oluşur. `null` kontrolü her zaman solda olmalıdır.
 */
