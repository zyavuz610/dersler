/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki program 3x3 boyutunda bir matrisin köşegen elemanlarını toplamaktadır.
 * Verilen değişiklik yapılırsa metot hangi elemanları toplar ve ekran çıktısı ne olur?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * kosegenToplami metodundaki 'toplam += matris[i][i];' satırı
 * 'toplam += matris[i][matris.length - 1 - i];' şeklinde değiştirilirse
 * ekran çıktısı ne olur?
 */
class MatrisKosegenDegisiklik {

    public static int kosegenToplami(int[][] matris) {
        int toplam = 0;
        for (int i = 0; i < matris.length; i++) {
            toplam += matris[i][i];
        }
        return toplam;
    }

    public static void main(String[] args) {
        int[][] tablo = {
            {2, 4, 6},
            {1, 5, 9},
            {8, 3, 7}
        };

        System.out.println("Köşegen Toplamı: " + kosegenToplami(tablo));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Kodun Çıktısı (Ana Köşegen):
 *   Köşegen Toplamı: 14
 *   (i=0: tablo[0][0]=2, i=1: tablo[1][1]=5, i=2: tablo[2][2]=7 -> 2 + 5 + 7 = 14)
 *
 * Değişiklik Sonrası Ekran Çıktısı (Yedek / Ters Köşegen):
 *   Köşegen Toplamı: 19
 *
 * Açıklama:
 * 'matris[i][matris.length - 1 - i]' ifadesi sağ üstten sol alta inen yedek köşegeni
 * (anti-diagonal) seçer (matris.length = 3):
 * - i = 0 -> tablo[0][2] = 6
 * - i = 1 -> tablo[1][1] = 5
 * - i = 2 -> tablo[2][0] = 8
 * Toplam = 6 + 5 + 8 = 19.
 */
