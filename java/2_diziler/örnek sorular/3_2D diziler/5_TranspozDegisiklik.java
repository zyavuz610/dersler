/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kod 2x3 boyutundaki matrisin transpozunu (3x2) alıp ekrana yazdırmaktadır.
 *       1) Mevcut kodun ekran çıktısı nedir?
 *       2) DEĞİŞİKLİK SENARYOSU:
 *          `int[][] transpoz = new int[sutun][satir];` satırı `int[][] transpoz = new int[satir][sutun];` olarak
 *          değiştirilirse program çalıştırıldığında ne olur?
 */

import java.util.Arrays;

class Soru5_TranspozDegisiklik {
    public static void main(String[] args) {
        int[][] kaynak = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int satir = kaynak.length;
        int sutun = kaynak[0].length;
        int[][] transpoz = new int[sutun][satir];

        for (int i = 0; i < satir; i++) {
            for (int j = 0; j < sutun; j++) {
                transpoz[j][i] = kaynak[i][j];
            }
        }

        System.out.println(Arrays.deepToString(transpoz));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * 1) Mevcut kodun çıktısı:
 *    [[1, 4], [2, 5], [3, 6]]
 *
 * 2) Değişiklik sonrası sonuç:
 *    Program derlenir ancak çalışma zamanında `ArrayIndexOutOfBoundsException` hatasıyla çöker!
 *    Açıklama: `transpoz` 2x3 boyutunda açılmıştır (geçerli satır indeksleri 0 ve 1).
 *    Ancak iç döngüde `j = 2` olduğunda `transpoz[2][0] = kaynak[0][2]` erişimi 2. satıra ulaşmaya çalışır
 *    ve sınır dışına taşar.
 */
