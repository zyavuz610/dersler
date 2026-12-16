/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * İç içe (zincirleme) metot çağrısı ve void metotta erken 'return;' kullanımını
 * içeren aşağıdaki programın ekran çıktısı nedir?
 */
class ZincirlemeCagriCikti {

    public static int topla(int a, int b) {
        return a + b;
    }

    public static void kayitYap(String ad, int yas) {
        if (yas < 18) {
            System.out.println(ad + ": Yaş yetersiz.");
            return;
        }
        System.out.println(ad + ": Kayıt başarılı.");
    }

    public static void main(String[] args) {
        int sonuc = topla(topla(10, 15), topla(5, 20));
        System.out.println("Zincirleme Toplam: " + sonuc);

        kayitYap("Ali", 16);
        kayitYap("Ece", 20);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Zincirleme Toplam: 50
 * Ali: Yaş yetersiz.
 * Ece: Kayıt başarılı.
 *
 * Açıklama:
 * 1. İçteki çağrılar önce hesaplanır: topla(10, 15) = 25, topla(5, 20) = 25.
 *    Ardından dıştaki topla(25, 25) = 50 döndürür.
 * 2. kayitYap("Ali", 16) çağrısında yas < 18 doğru olduğundan "Ali: Yaş yetersiz."
 *    yazılır ve boş 'return;' komutu void metodu anında sonlandırır; alttaki
 *    "Kayıt başarılı" satırı çalışmaz.
 * 3. kayitYap("Ece", 20) çağrısında if bloğuna girilmez ve "Ece: Kayıt başarılı." yazılır.
 */
