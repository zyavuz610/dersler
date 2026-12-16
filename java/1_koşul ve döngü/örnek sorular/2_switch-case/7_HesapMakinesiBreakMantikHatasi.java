/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki basit hesap makinesi kodunda `islem = '+'` için `10 + 5 = 15.0`
 *       sonucunun üretilmesi beklenmektedir. Ancak program hatalı sonuç vermektedir.
 *       Bu koddaki mantık hatası nedir ve mevcut çıktısı ne olur?
 */

class HesapMakinesiBreakMantikHatasi {
    public static void main(String[] args) {
        double sayi1 = 10;
        double sayi2 = 5;
        char islem = '+';
        double sonuc = 0;

        switch (islem) {
            case '+':
                sonuc = sayi1 + sayi2;
            case '-':
                sonuc = sayi1 - sayi2;
                break;
            case '*':
                sonuc = sayi1 * sayi2;
                break;
            case '/':
                sonuc = sayi1 / sayi2;
                break;
            default:
                System.out.println("Geçersiz işlem");
        }

        System.out.println("Sonuç: " + sonuc);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Hatalı Çıktı:
 * Sonuç: 5.0
 *
 * Mantık Hatası:
 * - `case '+':` bloğunun sonunda `break;` ifadesi unutulmuştur.
 * - Önce `sonuc = 10 + 5` (15.0) hesaplanır; ancak `break;` olmadığı için akış
 *   `case '-':` bloğuna düşer (fall-through) ve `sonuc = 10 - 5` (5.0) ile önceki
 *   değerin üzerine yazar. Ardından `case '-'` içindeki `break;` ile çıkılır.
 *
 * Düzeltme:
 * `case '+':` bloğunun sonuna `break;` eklenmelidir.
 */
