/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı ne olur?
 *       `break` ifadelerinin konumuna göre `toplam` değerinin değişimini adım adım yazınız.
 */

class FallThroughCikti {
    public static void main(String[] args) {
        int x = 2;
        int toplam = 10;

        switch (x) {
            case 1:
                toplam += 5;
            case 2:
                toplam += 10;
            case 3:
                toplam *= 2;
                break;
            case 4:
                toplam += 100;
                break;
            default:
                toplam -= 1;
        }

        System.out.println("Toplam Değeri: " + toplam);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Toplam Değeri: 40
 *
 * Adım Adım Açıklama (Fall-Through):
 * 1. `x = 2` olduğu için akış doğrudan `case 2:` etiketine atlar (`case 1` çalışmaz).
 * 2. `case 2:` içinde `toplam += 10` çalışır -> `toplam` 10 + 10 = 20 olur.
 * 3. `case 2:` sonunda `break;` olmadığı için fall-through (aşağı düşme) gerçekleşir
 *    ve `case 3:` bloğu da koşula bakılmaksızın çalışır.
 * 4. `case 3:` içinde `toplam *= 2` çalışır -> `toplam` 20 * 2 = 40 olur.
 * 5. `case 3:` sonundaki `break;` ile `switch` bloğundan çıkılır (`case 4` ve `default`
 *    çalışmaz).
 * 6. Ekrana `Toplam Değeri: 40` yazdırılır.
 */
