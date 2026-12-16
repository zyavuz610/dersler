/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kod 2 boyutlu matrisi `[[1, 2], [3, 4]]` biçiminde tek satırda ekrana yazdırmak istemektedir.
 *       Ancak ekrana `[[I@..., [I@...]` şeklinde anlamsız metinler basılmaktadır.
 *       Bunun nedeni nedir ve tek satırlık değişiklikle nasıl düzeltilir?
 */

import java.util.Arrays;

class Soru7_ArraysToString2DMantik {
    public static void main(String[] args) {
        int[][] matris = {
            {1, 2},
            {3, 4}
        };

        System.out.println(Arrays.toString(matris));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Sorun / Mantık Hatası:
 * - Java'da 2D dizi "dizilerin dizisi" (Array of Arrays) olduğundan, `matris` dizisinin elemanları birer `int[]` nesnesidir.
 * - `Arrays.toString(matris)` yalnızca dış dizinin elemanlarını yazdırır; alt dizilerin içine girmez ve onların
 *   varsayılan `Object.toString()` çıktısını (tip + hash kodu, örn. `[I@6acbcfc0`) ekrana basar.
 *
 * Düzeltme:
 * - Çok boyutlu diziler için `Arrays.deepToString(matris)` kullanılmalıdır:
 *   `System.out.println(Arrays.deepToString(matris));` -> Çıktı: `[[1, 2], [3, 4]]`
 */
