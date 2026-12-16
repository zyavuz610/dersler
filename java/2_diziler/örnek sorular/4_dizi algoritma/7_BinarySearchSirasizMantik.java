/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki programda `12` sayısı dizinin içinde mevcut olmasına rağmen ekrana "Bulunamadı (-1)" yazmaktadır.
 *       Bunun nedeni nedir ve nasıl düzeltilir?
 */

class Soru7_BinarySearchSirasizMantik {
    public static int binarySearch(int[] dizi, int hedef) {
        int sol = 0;
        int sag = dizi.length - 1;

        while (sol <= sag) {
            int orta = sol + (sag - sol) / 2;
            if (dizi[orta] == hedef) {
                return orta;
            } else if (dizi[orta] < hedef) {
                sol = orta + 1;
            } else {
                sag = orta - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] veriler = {40, 12, 30, 5, 25};
        int indeks = binarySearch(veriler, 12);

        if (indeks != -1) {
            System.out.println("Bulundu, indeks: " + indeks);
        } else {
            System.out.println("Bulunamadı (" + indeks + ")");
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı: Bulunamadı (-1)
 *
 * Mantık Hatası:
 * - İkili Arama (Binary Search) algoritmasının temel ön koşulu dizinin KÜÇÜKTEN BÜYÜĞE SIRALI olmasıdır.
 * - `veriler = {40, 12, 30, 5, 25}` dizisi sırasızdır:
 *   1. adımda `orta = 2` -> `veriler[2] = 30 > 12` olduğundan sol yarıya (`sol=0, sag=1`) geçer.
 *   2. adımda `orta = 0` -> `veriler[0] = 40 > 12` olduğundan `sag = -1` olur ve 1. indeksteki 12'yi atlayarak -1 döner!
 *
 * Düzeltme:
 * - Arama öncesinde `Arrays.sort(veriler);` ile dizi sıralanmalı VEYA sırasız dizide Doğrusal Arama (Linear Search) kullanılmalıdır.
 */
