/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki ikili arama (Binary Search) programının ekran çıktısı nedir?
 *       Her adımda `sol`, `sag` ve `orta` indekslerini takip ederek yazınız.
 */

class Soru2_BinarySearchAdimCikti {
    public static void main(String[] args) {
        int[] dizi = {5, 12, 18, 25, 31, 44, 50};
        int hedef = 44;

        int sol = 0;
        int sag = dizi.length - 1;
        int sonuc = -1;

        while (sol <= sag) {
            int orta = sol + (sag - sol) / 2;
            System.out.println("orta=" + orta + ", değer=" + dizi[orta]);

            if (dizi[orta] == hedef) {
                sonuc = orta;
                break;
            } else if (dizi[orta] < hedef) {
                sol = orta + 1;
            } else {
                sag = orta - 1;
            }
        }

        System.out.println("Bulunan İndeks: " + sonuc);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * orta=3, değer=25
 * orta=5, değer=44
 * Bulunan İndeks: 5
 *
 * Açıklama:
 * - Başlangıç: sol = 0, sag = 6
 * - 1. Adım: orta = 0 + (6 - 0) / 2 = 3 -> dizi[3] = 25 < 44 olduğundan sol = 3 + 1 = 4 olur.
 * - 2. Adım: orta = 4 + (6 - 4) / 2 = 5 -> dizi[5] = 44 == 44 -> Bulundu, döngü kırılır.
 * - Sonuç: 5. indekste yalnızca 2 karşılaştırmada bulunur.
 */
