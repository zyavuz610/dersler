/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 * SORU: Aşağıdaki Java kodunda derleme hatasına yol açan 2 farklı sorun vardır.
 *       Bu hataları tespit ediniz ve nasıl düzeltileceğini yazınız.
 */

class WhileKosulVeBaslatmaDerlemeHatasi {
    public static void main(String[] args) {
        int sayac = 1;
        int toplam;

        while (1) {
            toplam += sayac;
            sayac++;
            if (sayac > 3) {
                break;
            }
        }

        System.out.println("Toplam: " + toplam);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Derleme Hataları:
 * 1. `while (1)` — Boolean Olmayan Koşul Hatası:
 *    - C/C++ dillerinin aksine Java'da `1` veya `0` tamsayıları koşul ifadesi olarak
 *      KULLANILAMAZ. Koşul kesinlikle `boolean` tipinde olmalıdır (`incompatible types:
 *      int cannot be converted to boolean`).
 *    - Düzeltme: `while (true)` yazılmalıdır.
 *
 * 2. Başlatılmamış Yerel Değişken Hatası (`int toplam;`):
 *    - `toplam` yerel (local) bir değişkendir ve başlangıç değeri atanmadan `toplam += sayac`
 *      ifadesinde okunmaya çalışılmaktadır (`variable toplam might not have been initialized`).
 *    - Düzeltme: `int toplam = 0;` şeklinde ilk değer verilmelidir.
 */
