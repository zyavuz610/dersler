/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodu derlenmeye çalışıldığında neden derleme hatası verir?
 * Hatalı satırı belirleyip düzeltmek için iki farklı çözüm yolu öneriniz.
 */
class StaticMetotErisimHata {
    void selamla() {
        System.out.println("Merhaba Dünya!");
    }

    public static void main(String[] args) {
        selamla(); // HATALI SATIR
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Hata Nedeni:
 * - 'main' metodu 'static' olarak tanımlanmıştır; yani sınıftan bir nesne
 *   üretilmeden doğrudan JVM tarafından çağrılır.
 * - 'selamla()' metodu ise 'static' değildir (bir nesneye aittir).
 * - 'static' bir metot içinden, 'static' olmayan bir metoda doğrudan erişilemez.
 * - Derleme Hatası: non-static method selamla() cannot be referenced from a static context
 *
 * Çözüm Yolları:
 * 1. Yol (Metodu static yapmak):
 *    static void selamla() { ... }
 *
 * 2. Yol (Sınıftan nesne üretip çağırmak):
 *    StaticMetotErisimHata nesne = new StaticMetotErisimHata();
 *    nesne.selamla();
 */
