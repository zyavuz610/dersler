/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodunda derleme hatasına (veya çalıştırma sorununa) yol açan
 * 3 temel hata bulunmaktadır. Bu hataları satırlarıyla birlikte tespit edip
 * doğru hallerini yazınız.
 */
class MainImzaVeNoktaliVirgulHata {
    public static void Main(String[] args) {          // HATA 1
        system.out.println("Merhaba Java")            // HATA 2 ve HATA 3
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Tespit Edilen Hatalar:
 * 1. HATA 1 (Büyük/Küçük Harf - main metodu):
 *    Java büyük/küçük harfe duyarlıdır (case-sensitive). Programın başlangıç
 *    metodu büyük harfle 'Main' değil, küçük harfle 'main' olmalıdır.
 *    (Derlense bile JVM programı başlatırken "main method not found" hatası verir.)
 *    Doğrusu: public static void main(String[] args)
 *
 * 2. HATA 2 (Büyük/Küçük Harf - System sınıfı):
 *    'system.out.println' ifadesinde 'System' sınıfının ilk harfi büyük olmalıdır.
 *    Derleme Hatası: package system does not exist
 *    Doğrusu: System.out.println(...)
 *
 * 3. HATA 3 (Eksik Noktalı Virgül):
 *    Java'da her ifade satırının sonunda ';' bulunmalıdır.
 *    Derleme Hatası: ';' expected
 *    Doğrusu: System.out.println("Merhaba Java");
 */
