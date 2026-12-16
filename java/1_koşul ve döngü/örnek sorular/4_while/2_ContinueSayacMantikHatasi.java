/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki program 1'den 5'e kadar sayıları (3 hariç) ekrana yazdırmak istemektedir.
 *       Ancak program çalıştırıldığında sonsuz döngüye girmektedir.
 *       Bunun nedeni nedir ve nasıl düzeltilmelidir?
 */

class ContinueSayacMantikHatasi {
    public static void main(String[] args) {
        int i = 1;

        while (i <= 5) {
            if (i == 3) {
                continue;
            }
            System.out.println(i);
            i++;
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Çalışma Davranışı:
 * - Ekrana `1` ve `2` yazdırılır; ardından `i = 3` olduğunda program SONSUZ DÖNGÜYE
 *   girer ve kilitlenir (hiçbir şey yazdırmadan sonsuza kadar döner).
 *
 * Mantık Hatası:
 * - `for` döngüsünden farklı olarak `while` döngüsünde güncelleme (`i++`) gövde içindedir.
 * - `i == 3` olduğunda `continue;` çalışır ve gövdenin kalan satırlarını — `i++` dahil —
 *   atlayarak doğrudan `while (i <= 5)` koşuluna döner.
 * - `i` değeri hep 3 olarak kaldığı için `3 <= 5` koşulu sonsuza kadar `true` döner.
 *
 * Düzeltme:
 * `continue;` öncesinde sayaç mutlaka artırılmalıdır:
 *   if (i == 3) {
 *       i++;
 *       continue;
 *   }
 */
