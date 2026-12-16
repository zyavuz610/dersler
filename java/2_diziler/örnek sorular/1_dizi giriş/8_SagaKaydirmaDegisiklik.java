/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kod bir dizinin elemanlarını 1 pozisyon sağa döndürmektedir ([10, 20, 30, 40, 50] -> [50, 10, 20, 30, 40]).
 *       DEĞİŞİKLİK SENARYOSU:
 *       Döngü sondan başa (`i = dizi.length - 1; i > 0; i--`) yerine baştan sona aşağıdaki gibi yazılırsa
 *       ekran çıktısı ne olur?
 *          for (int i = 1; i < dizi.length; i++) {
 *              dizi[i] = dizi[i - 1];
 *          }
 */

import java.util.Arrays;

class Soru8_SagaKaydirmaDegisiklik {
    public static void main(String[] args) {
        int[] dizi = {10, 20, 30, 40, 50};
        int son = dizi[dizi.length - 1];

        for (int i = dizi.length - 1; i > 0; i--) {
            dizi[i] = dizi[i - 1];
        }
        dizi[0] = son;

        System.out.println(Arrays.toString(dizi));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut kodun çıktısı: [50, 10, 20, 30, 40]
 *
 * Değişiklik sonrası çıktı: [50, 10, 10, 10, 10]
 *
 * Açıklama:
 * - Baştan sona gidildiğinde `dizi[1] = dizi[0]` işlemi 20 değerini ezerek 10 yapar.
 * - Sonraki adımda `dizi[2] = dizi[1]` artık 20'yi değil, yeni yazılan 10'u kopyalar.
 * - Bu zincirleme ezilme sonunda dizi `[10, 10, 10, 10, 10]` olur, son satırda `dizi[0] = son` (50) atanınca
 *   ekrana `[50, 10, 10, 10, 10]` yazdırılır.
 */
