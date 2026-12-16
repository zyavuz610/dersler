/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki programda farklı sayı tabanlarında (ikilik, sekizlik, onaltılık)
 * ve alt tireli olarak tanımlanmış tamsayı literalleri bulunmaktadır.
 * Program çalıştırıldığında ekran çıktısı ne olur?
 */
class SayiTabanlariCikti {
    public static void main(String[] args) {
        int a = 0b1101;      // İkilik (Binary)
        int b = 017;         // Sekizlik (Octal)
        int c = 0x2A;        // Onaltılık (Hexadecimal)
        int d = 1_000_000;   // Alt tireli onluk literal

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * a = 13
 * b = 15
 * c = 42
 * d = 1000000
 *
 * Açıklama:
 * - System.out.println tamsayıları her zaman onluk (decimal) tabanda yazdırır:
 *   1. 0b1101 (ikilik)   = 1*8 + 1*4 + 0*2 + 1*1 = 13
 *   2. 017    (sekizlik) = 1*8 + 7*1 = 15
 *   3. 0x2A   (onaltılık)= 2*16 + 10*1 = 42 (A = 10)
 *   4. 1_000_000         = Alt tireler yalnızca okunabilirlik içindir, derleyici
 *                          tarafından yok sayılır -> 1000000.
 */
