/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki programda bit düzeyinde (bitwise) ve kaydırma operatörleri
 * kullanılmıştır. Program çalıştırıldığında ekran çıktısı ne olur?
 */
class BitwiseVeKaydirmaCikti {
    public static void main(String[] args) {
        int m = 5; // İkilik: 0101
        int n = 3; // İkilik: 0011

        System.out.println("m & n  = " + (m & n));
        System.out.println("m | n  = " + (m | n));
        System.out.println("m ^ n  = " + (m ^ n));
        System.out.println("m << 2 = " + (m << 2));
        System.out.println("m >> 1 = " + (m >> 1));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * m & n  = 1
 * m | n  = 7
 * m ^ n  = 6
 * m << 2 = 20
 * m >> 1 = 2
 *
 * Açıklama (m = 0101, n = 0011):
 * - m & n (AND): 0101 & 0011 = 0001 -> 1 (her iki bit de 1 ise 1)
 * - m | n (OR) : 0101 | 0011 = 0111 -> 7 (en az biri 1 ise 1)
 * - m ^ n (XOR): 0101 ^ 0011 = 0110 -> 6 (bitler farklıysa 1)
 * - m << 2     : Sola 2 bit kaydırma = 5 * 2^2 = 5 * 4 = 20
 * - m >> 1     : Sağa 1 bit kaydırma = 5 / 2^1 = 2 (tamsayı bölmesi)
 */
