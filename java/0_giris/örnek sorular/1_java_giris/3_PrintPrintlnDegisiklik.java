/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda belirtilen değişiklik yapılırsa program nasıl çalışır
 * ve ekran çıktısı ne olur?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * 1. satırdaki System.out.println("A"); yerine System.out.print("A");
 * ve 2. satırdaki System.out.println("B"); yerine System.out.print("B");
 * yazılırsa yeni ekran çıktısı ne olur?
 */
class PrintPrintlnDegisiklik {
    public static void main(String[] args) {
        System.out.println("A"); // DEĞİŞECEK SATIR 1
        System.out.println("B"); // DEĞİŞECEK SATIR 2
        System.out.print("C");
        System.out.println("D");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Orijinal) Çıktı:
 * A
 * B
 * CD
 *
 * Değişiklik Sonrası Çıktı:
 * ABCD
 *
 * Açıklama:
 * - Orijinal kodda "A" ve "B" println ile yazıldığı için alt alta gelir;
 *   "C" print ile yazıldığı için "D" onun hemen yanına eklenir ("CD").
 * - "A" ve "B" satırları da print yapıldığında hiçbirinde satır sonu
 *   karakteri basılmaz; "A", "B", "C" ve "D" aynı satırda bitişik olarak
 *   "ABCD" şeklinde yazdırılır ve sadece "D" sonrasında alt satıra geçilir.
 */
