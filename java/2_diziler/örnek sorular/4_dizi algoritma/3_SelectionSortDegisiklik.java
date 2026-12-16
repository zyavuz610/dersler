/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kod Selection Sort (Seçmeli Sıralama) algoritmasıyla diziyi sıralamaktadır.
 *       1) Mevcut kodun ekran çıktısı nedir?
 *       2) DEĞİŞİKLİK SENARYOSU:
 *          `if (dizi[j] < dizi[secilenIndeks])` satırındaki `<` işareti `>` yapılırsa ekran çıktısı ne olur?
 */

import java.util.Arrays;

class Soru3_SelectionSortDegisiklik {
    public static void main(String[] args) {
        int[] dizi = {29, 10, 14, 37, 13};
        int n = dizi.length;

        for (int i = 0; i < n - 1; i++) {
            int secilenIndeks = i;
            for (int j = i + 1; j < n; j++) {
                if (dizi[j] < dizi[secilenIndeks]) {
                    secilenIndeks = j;
                }
            }
            int temp = dizi[secilenIndeks];
            dizi[secilenIndeks] = dizi[i];
            dizi[i] = temp;
        }

        System.out.println(Arrays.toString(dizi));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * 1) Mevcut kodun çıktısı (küçükten büyüğe):
 *    [10, 13, 14, 29, 37]
 *
 * 2) `<` yerine `>` yapılırsa çıktı (büyükten küçüğe):
 *    [37, 29, 14, 13, 10]
 *    Açıklama: Her turda sıralanmamış bölümdeki en küçük eleman yerine EN BÜYÜK eleman seçilip `i.` indekse
 *    yerleştirilir; böylece dizi azalan (büyükten küçüğe) sırada sıralanır.
 */
