/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program, kullanıcının girdiği şifrenin "java123" olup olmadığını
 * kontrol etmek için yazılmıştır. Her iki metin de "java123" olduğu halde
 * program ekrana "Erişim Reddedildi" yazmaktadır.
 * Koddaki mantık hatası nedir ve nasıl düzeltilmelidir?
 */
class EqualsYerineEsitEsitMantikHatasi {
    public static void main(String[] args) {
        String kayitliSifre = "java123";
        String girilenSifre = new String("java123");

        String sonuc = (kayitliSifre == girilenSifre) ? "Giriş Başarılı" : "Erişim Reddedildi";
        System.out.println(sonuc);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Çıktı (Hatalı):
 * Erişim Reddedildi
 *
 * Mantık Hatası:
 * - İki String'in içeriğini karşılaştırmak için '==' operatörü kullanılmıştır.
 * - '==' operatörü nesnelerin metin içeriğini değil, bellekteki referans
 *   adreslerini karşılaştırır.
 * - 'kayitliSifre' String Pool'da, 'girilenSifre' ise 'new' ile Heap'te farklı
 *   bir adreste tutulduğu için 'kayitliSifre == girilenSifre' ifadesi false döner.
 *
 * Düzeltme ('.equals()' metodu kullanarak):
 *   String sonuc = kayitliSifre.equals(girilenSifre) ? "Giriş Başarılı" : "Erişim Reddedildi";
 *
 * Düzeltme Sonrası Doğru Çıktı:
 * Giriş Başarılı
 */
