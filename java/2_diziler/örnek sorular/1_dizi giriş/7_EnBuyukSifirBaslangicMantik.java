/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kod verilen tamsayı dizisindeki en büyük sayıyı bulmayı amaçlamaktadır.
 *       Kod hata vermeden çalışıyor ancak ekrana yanlış sonuç basıyor. Mantık hatası nedir ve nasıl düzeltilir?
 */

class Soru7_EnBuyukSifirBaslangicMantik {
    public static void main(String[] args) {
        int[] sicakliklar = {-12, -5, -20, -3, -15};
        int enBuyuk = 0;

        for (int i = 0; i < sicakliklar.length; i++) {
            if (sicakliklar[i] > enBuyuk) {
                enBuyuk = sicakliklar[i];
            }
        }

        System.out.println("En yüksek sıcaklık: " + enBuyuk);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı: En yüksek sıcaklık: 0 (YANLIŞ — dizide 0 elemanı bile yoktur, doğru cevap -3'tür!)
 *
 * Mantık Hatası:
 * - `enBuyuk` değişkenine başlangıç değeri olarak `0` atanmıştır.
 * - Dizideki tüm elemanlar negatif olduğu için hiçbir eleman 0'dan büyük değildir ve `enBuyuk` hiç güncellenmez.
 *
 * Düzeltme:
 * - Başlangıç değeri dizinin ilk elemanı olmalıdır: `int enBuyuk = sicakliklar[0];`
 * - Döngü `int i = 1` ile başlatılabilir. Bu durumda doğru sonuç `-3` olarak bulunur.
 */
