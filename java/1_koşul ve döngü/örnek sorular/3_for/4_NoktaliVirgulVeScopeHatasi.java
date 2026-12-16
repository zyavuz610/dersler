/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 * SORU: Aşağıdaki Java kodunda derleme hatasına (ve ek olarak istenmeyen mantığa)
 *       yol açan sorunları tespit ediniz ve kodun doğru halini yazınız.
 */

class NoktaliVirgulVeScopeHatasi {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++);
        {
            System.out.println("Sayı: " + i);
        }

        System.out.println("Döngü bitti, son i: " + i);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Hatalar:
 * 1. `for` Başlığının Sonundaki Noktalı Virgül (`;`):
 *    - `for (int i = 1; i <= 5; i++);` satırındaki `;` döngünün gövdesini boş olarak
 *      hemen sonlandırır.
 *    - Altındaki `{ System.out.println("Sayı: " + i); }` bloğu döngüye ait DEĞİLDİR.
 *
 * 2. Değişken Kapsamı (Variable Scope) Derleme Hatası:
 *    - `int i` değişkeni `for` parantezi içinde tanımlandığı için yalnızca döngü
 *      gövdesinde yaşar.
 *    - Noktalı virgül yüzünden döngü hemen bittiği için hem alttaki `{ ... }` bloğunda
 *      hem de en sondaki `println` satırında `cannot find symbol: variable i` derleme
 *      hatası oluşur.
 *
 * Düzeltme:
 * - `for` sonundaki `;` kaldırılmalıdır.
 * - Döngü sonrasında `i`'nin son değerine erişilmek isteniyorsa `int i;` döngüden
 *   önce tanımlanmalıdır:
 *     int i;
 *     for (i = 1; i <= 5; i++) {
 *         System.out.println("Sayı: " + i);
 *     }
 *     System.out.println("Döngü bitti, son i: " + i); // Çıktı: 6
 */
