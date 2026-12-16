/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program, a (10) ve b (20) değişkenlerinin değerlerini birbiriyle
 * takas etmek (swap: işlem sonunda a=20, b=10 olsun) amacıyla yazılmıştır.
 * Ancak program beklenen sonucu vermemektedir.
 * Koddaki mantık hatası nedir ve nasıl düzeltilmelidir?
 */
class DegiskenTakasMantikHatasi {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        a = b;
        b = a;

        System.out.println("a = " + a + ", b = " + b);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Çıktı (Hatalı):
 * a = 20, b = 20
 *
 * Mantık Hatası:
 * - 'a = b;' satırı çalıştırıldığında a'nın eski değeri olan 10 tamamen kaybolur
 *   ve a'nın yeni değeri 20 olur.
 * - Ardından 'b = a;' çalıştırıldığında a zaten 20 olduğu için b'ye de 20 atanır.
 *
 * Düzeltme (Geçici 'temp' değişkeni kullanarak):
 *   int temp = a; // a'nın eski değerini (10) yedekle
 *   a = b;        // a = 20
 *   b = temp;     // b = 10
 *
 * Düzeltme Sonrası Doğru Çıktı:
 * a = 20, b = 10
 */
