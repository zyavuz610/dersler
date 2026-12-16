/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı nedir? Adım adım takip ederek yazınız.
 */

class Soru1_VarsayilanDegerCikti {
    public static void main(String[] args) {
        int[] veriler = new int[4];
        boolean[] bayraklar = new boolean[2];

        veriler[1] = 10;
        veriler[3] = 30;

        for (int i = 0; i < veriler.length; i++) {
            veriler[i] += i * 2;
        }

        System.out.println(veriler[0] + " - " + veriler[1] + " - " + veriler[2] + " - " + veriler[3]);
        System.out.println("Bayrak: " + bayraklar[0]);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * 0 - 12 - 4 - 36
 * Bayrak: false
 *
 * Açıklama:
 * - Java'da `new int[4]` ile oluşturulan dizinin tüm elemanları başlangıçta varsayılan olarak 0 değerini alır: [0, 0, 0, 0].
 * - `veriler[1] = 10` ve `veriler[3] = 30` atamalarından sonra dizi [0, 10, 0, 30] olur.
 * - Döngü adımları (`veriler[i] += i * 2`):
 *   i = 0 -> 0 + 0 = 0
 *   i = 1 -> 10 + 2 = 12
 *   i = 2 -> 0 + 4 = 4
 *   i = 3 -> 30 + 6 = 36
 * - `boolean[]` dizisinin varsayılan değeri ise `false` olur.
 */
