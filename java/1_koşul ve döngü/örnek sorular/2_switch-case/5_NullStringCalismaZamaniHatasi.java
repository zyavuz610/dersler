/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı Hatası)
 * SORU: Aşağıdaki Java kodu derlenir mi? Çalıştırıldığında ne olur?
 *       Hatayı ve güvenli çözüm yolunu yazınız.
 */

class NullStringCalismaZamaniHatasi {
    public static void main(String[] args) {
        String secim = null;

        switch (secim) {
            case "A":
                System.out.println("A seçildi");
                break;
            case "B":
                System.out.println("B seçildi");
                break;
            default:
                System.out.println("Diğer seçim");
                break;
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Derleme Durumu:
 * - Kod sorunsuz DERLENİR (sözdizimi hatası yoktur; `String` `switch` içinde desteklenir).
 *
 * Çalışma Zamanı Hatası:
 * - Program çalıştırıldığında `switch (secim)` satırında `NullPointerException`
 *   fırlatarak çöker (`default` bloğuna bile girmez!).
 * - Nedeni: JVM arka planda `secim.hashCode()` ve `.equals()` çağrıları yapar; `null`
 *   üzerinde bu metotlar çağrılamaz.
 *
 * Güvenli Çözüm:
 * `switch` öncesinde `null` kontrolü yapılmalıdır:
 *   if (secim != null) {
 *       switch (secim) { ... }
 *   } else {
 *       System.out.println("Girdi null olamaz!");
 *   }
 */
