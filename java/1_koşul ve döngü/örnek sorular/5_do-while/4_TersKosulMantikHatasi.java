/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kodda, deneme dizisinden sırayla PIN değerleri okunarak doğru PIN
 *       (1234) girilene kadar tekrar sorulması amaçlanmaktadır.
 *       Ancak kod derlenip çalıştığında yanlış davranmaktadır.
 *       Mevcut çıktısı ne olur ve mantık hatası nasıl düzeltilmelidir?
 */

class TersKosulMantikHatasi {
    public static void main(String[] args) {
        int[] girisler = {1111, 2222, 1234};
        int indeks = 0;
        int girilenPin;

        do {
            girilenPin = girisler[indeks];
            System.out.println("Girilen PIN: " + girilenPin);
            indeks++;
        } while (girilenPin == 1234);

        System.out.println("Giriş işlemi bitti. Son denenen PIN: " + girilenPin);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Hatalı Çıktı:
 * Girilen PIN: 1111
 * Giriş işlemi bitti. Son denenen PIN: 1111
 *
 * Mantık Hatası (Koşulun Ters Kurulması):
 * - `while (...)` parantezinin içine döngünün ÇIKMA şartı değil, DEVAM ETME şartı
 *   yazılmalıdır.
 * - `while (girilenPin == 1234);` yazıldığında "PIN 1234'e eşit olduğu sürece tekrar
 *   sor, yanlışsa hemen çık" anlamı doğar! İlk denemede `1111 == 1234` `false` olduğu
 *   için döngü hemen sonlanır.
 *
 * Düzeltme:
 * Koşul `while (girilenPin != 1234);` (doğru PIN girilmediği sürece devam et) olmalıdır.
 * Ayrıca dizi sınırını aşmamak için `while (girilenPin != 1234 && indeks < girisler.length);`
 * şeklinde yazılması daha güvenlidir.
 */
