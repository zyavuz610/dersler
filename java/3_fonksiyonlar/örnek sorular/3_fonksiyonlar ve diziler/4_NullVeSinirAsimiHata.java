/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı Hatası)
 *
 * SORU:
 * Aşağıdaki kod derlenmektedir, ancak çalıştırıldığında çalışma zamanı hatası
 * (Runtime Exception) fırlatmaktadır.
 * 1) Mevcut haliyle çalıştırıldığında hangi hata, hangi satırda ve neden oluşur?
 * 2) İlk hata düzeltilse bile ikinci çağrıda hangi çalışma zamanı hatası oluşur?
 */
class NullVeSinirAsimiHata {

    public static int diziToplami(int[] dizi) {
        int toplam = 0;
        for (int i = 0; i <= dizi.length; i++) {
            toplam += dizi[i];
        }
        return toplam;
    }

    public static void main(String[] args) {
        int[] notlar = {10, 20, 30};
        System.out.println("Toplam 1: " + diziToplami(notlar));

        int[] bosDizi = null;
        System.out.println("Toplam 2: " + diziToplami(bosDizi));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * 1. Çalışma Zamanı Hatası: ArrayIndexOutOfBoundsException
 *    diziToplami metodundaki döngü koşulu 'i <= dizi.length' olarak yazılmıştır.
 *    3 elemanlı {10, 20, 30} dizisinin geçerli indeksleri 0, 1 ve 2'dir.
 *    i = 3 olduğunda 'dizi[3]' ifadesine erişilmeye çalışılır ve program
 *    ArrayIndexOutOfBoundsException ile çöker.
 *    Düzeltme: Döngü koşulu 'i < dizi.length' yapılmalıdır.
 *
 * 2. Çalışma Zamanı Hatası: NullPointerException
 *    İlk hata düzeltildikten sonra 'diziToplami(bosDizi)' çağrıldığında
 *    dizi referansı 'null' olduğu için 'dizi.length' ifadesi NullPointerException fırlatır.
 *    Düzeltme: Metodun başına 'if (dizi == null || dizi.length == 0) return 0;'
 *    koruyucu kontrolü eklenmelidir.
 */
