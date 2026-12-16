/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki kare matris programının ekran çıktısı nedir? Hesaplama adımlarını gösteriniz.
 */

class Soru2_KosegenToplamlariCikti {
    public static void main(String[] args) {
        int[][] kare = {
            {2, 4, 6},
            {1, 5, 9},
            {3, 7, 8}
        };

        int n = kare.length;
        int asil = 0;
        int ters = 0;

        for (int i = 0; i < n; i++) {
            asil += kare[i][i];
            ters += kare[i][n - 1 - i];
        }

        System.out.println("Asıl Köşegen: " + asil);
        System.out.println("Ters Köşegen: " + ters);
        System.out.println("Fark: " + (asil - ters));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Asıl Köşegen: 15
 * Ters Köşegen: 14
 * Fark: 1
 *
 * Açıklama:
 * - n = 3
 * - i = 0: asil += kare[0][0] (2), ters += kare[0][2] (6)
 * - i = 1: asil += kare[1][1] (5), ters += kare[1][1] (5)
 * - i = 2: asil += kare[2][2] (8), ters += kare[2][0] (3)
 * - Toplamlar: asil = 2 + 5 + 8 = 15, ters = 6 + 5 + 3 = 14, fark = 1.
 */
