/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı)
 * SORU: Aşağıdaki düzensiz (jagged) 2D dizi kodunda programın çökmesine neden olan 2 çalışma zamanı hatasını bulunuz
 *       ve her birinin hangi istisnayı (Exception) fırlatacağını belirtiniz.
 */

class Soru3_JaggedArrayNullHata {
    public static void main(String[] args) {
        int[][] tablo = new int[3][];
        tablo[0] = new int[2];
        tablo[1] = new int[4];

        for (int i = 0; i <= tablo.length; i++) {
            for (int j = 0; j < tablo[i].length; j++) {
                tablo[i][j] = i + j;
            }
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Kodda 2 çalışma zamanı (Runtime) hatası vardır:
 *
 * 1) `NullPointerException` — `tablo[2]` ilklendirilmemiş:
 *    `new int[3][]` yalnızca 3 satırlık ana diziyi oluşturur; alt diziler başlangıçta `null`'dır.
 *    `tablo[0]` ve `tablo[1]` oluşturulmuş ama `tablo[2]` oluşturulmamıştır.
 *    Döngü `i = 2` olduğunda `tablo[2].length` ifadesi `NullPointerException` fırlatır.
 *    Düzeltme: Döngüden önce `tablo[2] = new int[3];` (veya uygun bir boyut) tanımlanmalıdır.
 *
 * 2) `ArrayIndexOutOfBoundsException` — `i <= tablo.length`:
 *    `tablo[2]` eklense bile `i = 3` olduğunda `tablo[3]` geçersiz satır indeksidir ve sınır aşımı hatası verir.
 *    Düzeltme: Dış döngü koşulu `i < tablo.length` olmalıdır.
 */
