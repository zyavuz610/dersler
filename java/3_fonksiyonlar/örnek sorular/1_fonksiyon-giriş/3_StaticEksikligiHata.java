/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodu derlenmeye çalışıldığında derleme hatası vermektedir.
 * Hatanın nedenini ve nasıl düzeltileceğini açıklayınız.
 */
class StaticEksikligiHata {

    public int kareAl(int sayi) {
        return sayi * sayi;
    }

    public static void main(String[] args) {
        int sonuc = kareAl(7);
        System.out.println("Sonuç: " + sonuc);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Hata:
 * "non-static method kareAl(int) cannot be referenced from a static context"
 * (static olmayan bir metot, static bir bağlamdan doğrudan çağrılamaz.)
 *
 * Neden:
 * main metodu 'static' olarak tanımlanmıştır. kareAl metodu ise 'static' değildir;
 * yani bir nesne (instance) metodudur. Nesne oluşturmadan main içinden doğrudan
 * çağrılacak yardımcı metotların başında 'static' anahtar kelimesi bulunmalıdır.
 *
 * Düzeltme:
 * Metot imzası aşağıdaki gibi değiştirilmelidir:
 *   public static int kareAl(int sayi)
 *
 * Düzeltme sonrası ekran çıktısı:
 *   Sonuç: 49
 */
