/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı ne olur? Nedenini açıklayınız.
 */

class DanglingElseCikti {
    public static void main(String[] args) {
        int x = 5;
        int y = 20;

        if (x > 10)
            if (y > 15)
                System.out.println("İkisi de büyük");
        else
            System.out.println("Koşul sağlanmadı");

        System.out.println("Program bitti.");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Program bitti.
 *
 * Açıklama ("Dangling Else" / Askıda Kalan Else Problemi):
 * - Java'da süslü parantez `{}` kullanılmadığında, `else` ifadesi girintilemeye
 *   (boşluklara) göre değil, kendisinden önceki EN YAKIN eşleşmemiş `if` ile eşleşir.
 * - Bu kodda `else`, dıştaki `if (x > 10)` ile değil, içteki `if (y > 15)` ile eşleşir.
 * - `x = 5` olduğundan `x > 10` koşulu `false` döner; dıştaki `if` bloğuna hiç girilmez
 *   ve içteki `if-else` yapısı tamamen atlanır.
 * - Bu nedenle yalnızca en sondaki `Program bitti.` satırı ekrana yazdırılır.
 */
