/*
 * SORU TÜRÜ: Hata Bulma (Derleme / Çalışma Zamanı)
 * SORU: Aşağıdaki kodda yer alan 3 farklı hatayı (derleme veya çalışma zamanı türüyle birlikte) bulunuz ve düzeltiniz.
 */

class Soru5_SinirAsimiVeLengthHata {
    public static void main(String[] args) {
        int sayi = 5;
        int[] liste = new int[-sayi];

        for (int i = 0; i <= liste.length; i++) {
            liste[i] = i * 10;
        }

        System.out.println("Dizi Boyutu: " + liste.length());
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Kodda 3 farklı hata vardır:
 *
 * 1) Derleme Hatası — `liste.length()`:
 *    Dizilerde `length` bir metot değil, özelliktir (field). Parantez kullanılmaz.
 *    Düzeltme: `liste.length`
 *
 * 2) Çalışma Zamanı Hatası — `new int[-sayi]` (`NegativeArraySizeException`):
 *    Dizi boyutu negatif olamaz (`-5`).
 *    Düzeltme: `new int[sayi]`
 *
 * 3) Çalışma Zamanı Hatası — `i <= liste.length` (`ArrayIndexOutOfBoundsException`):
 *    5 elemanlı dizinin son indeksi 4'tür. `i == 5` olduğunda `liste[5]` sınır dışıdır.
 *    Düzeltme: `i < liste.length`
 */
