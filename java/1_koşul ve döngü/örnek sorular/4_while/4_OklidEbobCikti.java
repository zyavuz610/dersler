/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Öklid algoritmasıyla EBOB hesaplayan aşağıdaki Java programının
 *       ekran çıktısı ne olur? Her turdaki değişken değerlerini yazınız.
 */

class OklidEbobCikti {
    public static void main(String[] args) {
        int sayi1 = 48;
        int sayi2 = 18;
        int adim = 0;

        while (sayi2 != 0) {
            int kalan = sayi1 % sayi2;
            sayi1 = sayi2;
            sayi2 = kalan;
            adim++;
            System.out.println("Adım " + adim + ": sayi1=" + sayi1 + ", sayi2=" + sayi2);
        }

        System.out.println("EBOB: " + sayi1);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Adım 1: sayi1=18, sayi2=12
 * Adım 2: sayi1=12, sayi2=6
 * Adım 3: sayi1=6, sayi2=0
 * EBOB: 6
 *
 * Adım Adım Açıklama:
 * 1. Tur 1: `kalan = 48 % 18 = 12` -> `sayi1 = 18`, `sayi2 = 12`, `adim = 1`
 * 2. Tur 2: `kalan = 18 % 12 = 6`  -> `sayi1 = 12`, `sayi2 = 6`,  `adim = 2`
 * 3. Tur 3: `kalan = 12 % 6 = 0`   -> `sayi1 = 6`,  `sayi2 = 0`,  `adim = 3`
 * 4. Koşul `sayi2 != 0` (`0 != 0`) `false` olur, döngü biter ve `EBOB: 6` yazdırılır.
 */
