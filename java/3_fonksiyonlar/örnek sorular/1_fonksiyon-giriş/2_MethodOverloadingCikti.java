/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Java'da varsayılan (default) parametre davranışı Metot Aşırı Yükleme (Method Overloading)
 * ile sağlanmıştır. Aşağıdaki programın ekran çıktısı nedir?
 */
class MethodOverloadingCikti {

    public static double kdvliFiyat(double hamFiyat, double kdvOrani) {
        return hamFiyat + (hamFiyat * (kdvOrani / 100.0));
    }

    public static double kdvliFiyat(double hamFiyat) {
        return kdvliFiyat(hamFiyat, 20.0);
    }

    public static void selamla(String isim, String unvan) {
        System.out.println("Merhaba, " + unvan + " " + isim);
    }

    public static void selamla(String isim) {
        selamla(isim, "Sayın");
    }

    public static void selamla() {
        selamla("Misafir", "Sayın");
    }

    public static void main(String[] args) {
        selamla("Ayşe", "Dr.");
        selamla("Kerem");
        selamla();

        System.out.println("Fiyat 1: " + kdvliFiyat(500.0));
        System.out.println("Fiyat 2: " + kdvliFiyat(200.0, 10.0));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Merhaba, Dr. Ayşe
 * Merhaba, Sayın Kerem
 * Merhaba, Sayın Misafir
 * Fiyat 1: 600.0
 * Fiyat 2: 220.0
 *
 * Açıklama:
 * 1. selamla("Ayşe", "Dr.") doğrudan 2 parametreli metodu çağırır.
 * 2. selamla("Kerem") tek parametreli metodu çağırır; bu metot varsayılan unvan
 *    olarak "Sayın" ekleyip 2 parametreli metoda yönlendirir.
 * 3. selamla() parametresiz metodu çağırır; "Misafir" ve "Sayın" ile 2 parametreli
 *    metoda yönlendirir.
 * 4. kdvliFiyat(500.0) tek parametreli metodu çağırır, varsayılan %20 KDV ile
 *    500 + 100 = 600.0 döndürür.
 * 5. kdvliFiyat(200.0, 10.0) doğrudan %10 KDV uygular: 200 + 20 = 220.0.
 */
