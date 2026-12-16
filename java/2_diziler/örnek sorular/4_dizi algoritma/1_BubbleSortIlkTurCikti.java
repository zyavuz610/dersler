/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki kod `{5, 1, 4, 2, 8}` dizisine Bubble Sort (Kabarcık Sıralaması) algoritmasının yalnızca
 *       1. dış döngü turunu (`i = 0`) uygulamaktadır. Programın ekran çıktısı nedir?
 */

import java.util.Arrays;

class Soru1_BubbleSortIlkTurCikti {
    public static void main(String[] args) {
        int[] dizi = {5, 1, 4, 2, 8};
        int n = dizi.length;

        for (int j = 0; j < n - 1; j++) {
            if (dizi[j] > dizi[j + 1]) {
                int temp = dizi[j];
                dizi[j] = dizi[j + 1];
                dizi[j + 1] = temp;
            }
        }

        System.out.println(Arrays.toString(dizi));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * [1, 4, 2, 5, 8]
 *
 * Açıklama (1. Tur Adımları):
 * Başlangıç: [5, 1, 4, 2, 8]
 * - j = 0: 5 > 1 -> Takas! -> [1, 5, 4, 2, 8]
 * - j = 1: 5 > 4 -> Takas! -> [1, 4, 5, 2, 8]
 * - j = 2: 5 > 2 -> Takas! -> [1, 4, 2, 5, 8]
 * - j = 3: 5 > 8 -> Yanlış, takas yok -> [1, 4, 2, 5, 8]
 * 1. tur sonunda en büyük eleman (8) dizinin en sağına yerleşmiş olur.
 */
