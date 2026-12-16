/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı çalıştırıldığında ekran çıktısı ne olur?
 * Prefix (++a) ve Postfix (a++) operatörlerinin sırasını adım adım izleyiniz.
 */
class PrefixPostfixCikti {
    public static void main(String[] args) {
        int a = 4;
        int b = ++a * 2 + a++;
        System.out.println("a: " + a + ", b: " + b);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * a: 6, b: 15
 *
 * Adım Adım Açıklama (Soldan Sağa Değerlendirme):
 * 1. Başlangıçta a = 4.
 * 2. ++a (Prefix): a önce 1 artırılır -> a = 5, bu ifadenin değeri 5 olur.
 * 3. 5 * 2 = 10 hesaplanır.
 * 4. a++ (Postfix): a'nın mevcut değeri (5) toplama işleminde kullanılır;
 *    ardından a 1 artırılır -> a = 6 olur.
 * 5. b = 10 + 5 = 15 olarak atanır.
 * 6. Son durumda a = 6, b = 15 yazdırılır.
 */
