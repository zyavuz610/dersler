/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 * SORU: Aşağıdaki Java kodunda derleyicinin hata vermesine yol açan 3 farklı sorun vardır.
 *       Her bir derleme hatasını ve nedenini açıklayınız.
 */

class DesteklenmeyenTipVeSabitHatasi {
    public static void main(String[] args) {
        double oran = 2.5;
        switch (oran) {
            case 1.0:
                System.out.println("Düşük");
                break;
            case 2.5:
                System.out.println("Normal");
                break;
        }

        int hedef = 10;
        int x = 5;
        switch (hedef) {
            case x:
                System.out.println("Beş");
                break;
            case 10:
                System.out.println("On");
                break;
            case 10:
                System.out.println("Tekrar On");
                break;
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Derleme Hataları:
 * 1. Desteklenmeyen Veri Tipi (`switch (oran)`):
 *    - Java'da `switch` ifadesi `double`, `float`, `long` ve `boolean` tiplerini
 *      DESTEKLEMEZ. (Sadece `byte`, `short`, `char`, `int`, bunların Wrapper sınıfları,
 *      `String` ve `enum` desteklenir.)
 *
 * 2. Derleme Zamanı Sabiti Olmayan `case` (`case x:`):
 *    - `case` etiketleri derleme anında bilinen sabitler (compile-time constant) olmalıdır.
 *    - `x` normal bir değişken olduğu için `constant expression required` hatası verir.
 *      (Çözüm için `final int X = 5;` tanımlanmalıdır.)
 *
 * 3. Yinelenen `case` Etiketi (`case 10:` iki kez yazılmış):
 *    - Aynı `switch` içinde aynı sabit değer iki kez kullanılamaz (`duplicate case label`).
 */
