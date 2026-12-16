/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 * SORU: Aşağıdaki Java kodu derlenmeye çalışıldığında 2 farklı derleme hatası vermektedir.
 *       Bu hataları satır/ifade belirterek tespit ediniz ve nasıl düzeltileceğini yazınız.
 */

class AralikVeKapsamDerlemeHatasi {
    public static void main(String[] args) {
        int x = 25;

        if (10 <= x <= 50) {
            String mesaj = "Aralık içinde";
        } else {
            String mesaj = "Aralık dışında";
        }

        System.out.println("Sonuç: " + mesaj);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Derleme Hataları:
 * 1. Zincirleme Karşılaştırma Hatası (`10 <= x <= 50`):
 *    - Java'da matematikteki gibi `10 <= x <= 50` yazımı geçersizdir.
 *    - Önce `10 <= x` ifadesi `boolean` (`true`) üretir; ardından `true <= 50`
 *      karşılaştırması yapılmaya çalışılır ve `bad operand types for binary operator '<='`
 *      derleme hatası oluşur.
 *    - Doğrusu: `if (x >= 10 && x <= 50)`
 *
 * 2. Değişken Kapsamı (Variable Scope) Hatası (`mesaj`):
 *    - `mesaj` değişkeni `if` ve `else` bloklarının içinde tanımlandığı için bloklar
 *      kapandığında bellekten silinir.
 *    - `System.out.println("Sonuç: " + mesaj);` satırında `cannot find symbol: variable mesaj`
 *      derleme hatası alınır.
 *    - Doğrusu: `String mesaj;` değişkeni `if` bloğundan önce tanımlanmalı, blokların
 *      içinde sadece değer atanmalıdır (`mesaj = "...";`).
 */
