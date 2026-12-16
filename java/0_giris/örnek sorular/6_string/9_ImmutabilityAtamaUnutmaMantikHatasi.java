/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program, başında ve sonunda boşluk bulunan ve büyük harflerle
 * yazılmış bir üniversite e-posta adresini temizleyip ".edu.tr" ile bitip
 * bitmediğini kontrol etmek için yazılmıştır.
 * Ancak geçerli bir adres olmasına rağmen ekrana "Geçerli mi: false" yazmaktadır.
 * Koddaki mantık hatası nedir ve nasıl düzeltilmelidir?
 */
class ImmutabilityAtamaUnutmaMantikHatasi {
    public static void main(String[] args) {
        String email = "  OGRENCI@UNIVERSITE.EDU.TR  ";

        email.trim();
        email.toLowerCase();

        boolean gecerliMi = email.contains("@") && email.endsWith(".edu.tr");
        System.out.println("Geçerli mi: " + gecerliMi);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Çıktı (Hatalı):
 * Geçerli mi: false
 *
 * Mantık Hatası:
 * - String sınıfı değişmez (immutable) olduğu için 'email.trim();' ve
 *   'email.toLowerCase();' çağrıları orijinal 'email' değişkenini değiştirmez.
 * - 'email' değişkeni hala "  OGRENCI@UNIVERSITE.EDU.TR  " olarak kaldığı için
 *   hem sondaki boşluklar hem de büyük harfler ("EDU.TR") yüzünden
 *   'email.endsWith(".edu.tr")' kontrolü false döner.
 *
 * Düzeltme (Dönen yeni String'i tekrar 'email' değişkenine atamak):
 *   email = email.trim().toLowerCase();
 *
 * Düzeltme Sonrası Doğru Çıktı:
 * Geçerli mi: true
 */
