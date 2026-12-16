/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodunda bulunan 2 farklı derleme hatasını tespit ediniz
 * ve kodun doğru halini yazınız.
 */
class IcIceMetotVeUnreachableHata {

    public static void main(String[] args) {
        int sonuc = carp(4, 5);
        System.out.println("Çarpım: " + sonuc);

        public static int carp(int a, int b) {
            return a * b;
            System.out.println("Çarpma tamamlandı.");
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * 1. Hata (Metot İçinde Metot Tanımlama):
 *    carp(int a, int b) metodu, main metodunun süslü parantezleri { } içine yazılmıştır.
 *    Java'da bir metodun gövdesi içinde başka bir metot tanımlanamaz; tüm metotlar
 *    doğrudan sınıf (class) gövdesi içinde yer almalıdır.
 *
 * 2. Hata (Unreachable Statement / Erişilemeyen Kod):
 *    return a * b; satırı metodu anında sonlandırır. Hemen altındaki
 *    System.out.println("Çarpma tamamlandı."); satırına hiçbir zaman ulaşılamayacağı
 *    için derleyici "unreachable statement" hatası verir.
 *
 * Düzeltilmiş Kod:
 *   public static int carp(int a, int b) {
 *       System.out.println("Çarpma tamamlandı.");
 *       return a * b;
 *   }
 *
 *   public static void main(String[] args) {
 *       int sonuc = carp(4, 5);
 *       System.out.println("Çarpım: " + sonuc);
 *   }
 */
