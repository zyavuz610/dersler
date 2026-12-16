/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki rekürsif metot hem ileri sarma (winding / dalış) hem de geri sarma
 * (unwinding / çıkış) aşamalarında ekrana değer yazdırmaktadır.
 * Program çalıştırıldığında ekran çıktısı ne olur? Adım adım takip ediniz.
 */
class DalisVeCikisCikti {

    public static int gizem(int n) {
        if (n <= 1) {
            return 1;
        }
        System.out.print(n + " ");
        int sonuc = n + gizem(n - 1);
        System.out.print(n + " ");
        return sonuc;
    }

    public static void main(String[] args) {
        int r = gizem(4);
        System.out.println("\nDönen Sonuç: " + r);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * 4 3 2 2 3 4 
 * Dönen Sonuç: 10
 *
 * Açıklama:
 * 1. İleri Sarma (Dalış - Çağrı Yığını büyürken):
 *    - gizem(4) -> "4 " yazar, 4 + gizem(3) bekler.
 *    - gizem(3) -> "3 " yazar, 3 + gizem(2) bekler.
 *    - gizem(2) -> "2 " yazar, 2 + gizem(1) bekler.
 *    - gizem(1) -> Taban durumu (n <= 1), ekrana bir şey yazmadan 1 döndürür.
 * 2. Geri Sarma (Çıkış - Çağrı Yığını çözülürken):
 *    - gizem(2) -> sonuc = 2 + 1 = 3, "2 " yazar, 3 döndürür.
 *    - gizem(3) -> sonuc = 3 + 3 = 6, "3 " yazar, 6 döndürür.
 *    - gizem(4) -> sonuc = 4 + 6 = 10, "4 " yazar, 10 döndürür.
 * 3. main -> alt satıra geçip "Dönen Sonuç: 10" yazar.
 */
