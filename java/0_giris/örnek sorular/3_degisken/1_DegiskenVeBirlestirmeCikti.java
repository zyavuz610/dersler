/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı çalıştırıldığında ekran çıktısı ne olur?
 * '+' operatörünün soldan sağa değerlendirilmesine dikkat ediniz.
 */
class DegiskenVeBirlestirmeCikti {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        char harf = 'B';
        boolean aktif = true;

        System.out.println("Toplam: " + a + b);
        System.out.println("Toplam: " + (a + b));
        System.out.println(a + b + " sonucudur");
        System.out.println("Harf: " + harf + ", Aktif: " + aktif);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Toplam: 1020
 * Toplam: 30
 * 30 sonucudur
 * Harf: B, Aktif: true
 *
 * Açıklama:
 * 1. "Toplam: " + a + b -> Soldan sağa işlenir. İlk operand String olduğu için
 *    "Toplam: " + 10 = "Toplam: 10" (String) olur; ardından + 20 ile metin
 *    birleştirme yapılır ve "Toplam: 1020" çıkar.
 * 2. "Toplam: " + (a + b) -> Parantez önceliği nedeniyle önce 10 + 20 = 30
 *    hesaplanır, sonra String ile birleştirilir -> "Toplam: 30".
 * 3. a + b + " sonucudur" -> Soldan sağa önce iki int toplanır (10 + 20 = 30),
 *    sonra String ile birleştirilir -> "30 sonucudur".
 * 4. char ve boolean değişkenleri String ile '+' kullanılarak otomatik metne
 *    dönüştürülüp birleştirilir.
 */
