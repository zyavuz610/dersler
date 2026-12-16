/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kod diziyi yerinde (in-place) tersine çevirmeyi amaçlamaktadır ([1, 2, 3, 4, 5, 6] -> [6, 5, 4, 3, 2, 1]).
 *       Ancak program çalıştırıldığında dizi hiç değişmemiş gibi `[1, 2, 3, 4, 5, 6]` çıktısını veriyor.
 *       Koddaki mantık hatası nedir ve nasıl düzeltilir?
 */

import java.util.Arrays;

class Soru4_TersCevirmeDonguMantik {
    public static void main(String[] args) {
        int[] dizi = {1, 2, 3, 4, 5, 6};
        int n = dizi.length;

        for (int i = 0; i < n; i++) {
            int temp = dizi[i];
            dizi[i] = dizi[n - 1 - i];
            dizi[n - 1 - i] = temp;
        }

        System.out.println(Arrays.toString(dizi));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı: [1, 2, 3, 4, 5, 6]
 *
 * Mantık Hatası:
 * - Döngü dizinin yarısına (`n / 2`) kadar değil tamamına (`n`) kadar dönmektedir.
 * - İlk yarıda (i = 0, 1, 2) elemanlar ters çevrilir: [6, 5, 4, 3, 2, 1].
 * - İkinci yarıda (i = 3, 4, 5) aynı çiftler tekrar takas edildiği için dizi eski haline geri döner!
 *
 * Düzeltme:
 * - Döngü koşulu `i < n / 2` yapılmalıdır (veya `sol < sag` koşuluyla two-pointer yöntemi kullanılmalıdır).
 * - Düzeltme sonrası çıktı: [6, 5, 4, 3, 2, 1]
 */
