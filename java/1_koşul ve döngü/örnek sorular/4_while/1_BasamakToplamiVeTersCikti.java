/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı ne olur?
 *       Döngünün her turunda `sayi`, `toplam` ve `ters` değerlerini adım adım takip ediniz.
 */

class BasamakToplamiVeTersCikti {
    public static void main(String[] args) {
        int sayi = 1453;
        int toplam = 0;
        int ters = 0;

        while (sayi > 0) {
            int basamak = sayi % 10;
            toplam += basamak;
            ters = ters * 10 + basamak;
            sayi /= 10;
        }

        System.out.println("Rakamlar Toplamı: " + toplam);
        System.out.println("Ters Sayı: " + ters);
        System.out.println("Döngü Sonrası sayi: " + sayi);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Rakamlar Toplamı: 13
 * Ters Sayı: 3541
 * Döngü Sonrası sayi: 0
 *
 * Adım Adım Tablo:
 * - Tur 1: `sayi = 1453` -> `basamak = 3`, `toplam = 3`,  `ters = 3`,    `sayi = 145`
 * - Tur 2: `sayi = 145`  -> `basamak = 5`, `toplam = 8`,  `ters = 35`,   `sayi = 14`
 * - Tur 3: `sayi = 14`   -> `basamak = 4`, `toplam = 12`, `ters = 354`,  `sayi = 1`
 * - Tur 4: `sayi = 1`    -> `basamak = 1`, `toplam = 13`, `ters = 3541`, `sayi = 0`
 * - Tur 5: `sayi > 0` (`0 > 0`) `false` olur ve döngü sonlanır.
 */
