/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı nedir? Satır ve sütun düzenini koruyarak yazınız.
 */

class Soru1_MatrisDesenCikti {
    public static void main(String[] args) {
        int[][] m = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == j) {
                    m[i][j] = 1;
                } else if (i > j) {
                    m[i][j] = 2;
                } else {
                    m[i][j] = 0;
                }
            }
        }

        for (int[] satir : m) {
            for (int val : satir) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * 1 0 0 
 * 2 1 0 
 * 2 2 1 
 *
 * Açıklama:
 * - Asıl köşegen (`i == j`): (0,0), (1,1), (2,2) hücreleri 1 olur.
 * - Alt üçgen (`i > j`): (1,0), (2,0), (2,1) hücreleri 2 olur.
 * - Üst üçgen (`i < j`): (0,1), (0,2), (1,2) hücreleri 0 olur.
 */
