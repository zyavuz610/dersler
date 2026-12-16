/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki tersCevir metodu verilen diziyi yerinde tersine çevirmek amacıyla
 * yazılmıştır. Kod derlenip hatasız çalışmakta fakat dizi hiç ters dönmemektedir.
 * Bu koddaki mantık hatasını açıklayınız ve kodu düzeltiniz.
 */
class TersCevirMantikHatasi {

    public static void tersCevir(int[] dizi) {
        for (int i = 0; i < dizi.length; i++) {
            int gecici = dizi[i];
            dizi[i] = dizi[dizi.length - 1 - i];
            dizi[dizi.length - 1 - i] = gecici;
        }
    }

    public static void main(String[] args) {
        int[] sayilar = {10, 20, 30, 40, 50};
        tersCevir(sayilar);
        for (int s : sayilar) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Hatalı) Ekran Çıktısı:
 *   10 20 30 40 50
 *
 * Mantık Hatası:
 * Döngü 'i < dizi.length' şeklinde dizinin sonuna kadar gitmektedir.
 * - İlk yarıda (i = 0, 1) baştaki ve sondaki elemanlar yer değiştirir: {50, 40, 30, 20, 10}.
 * - i = 2 iken ortadaki 30 kendisiyle yer değiştirir.
 * - İkinci yarıda (i = 3, 4) daha önce yer değiştirilmiş elemanlar TEKRAR eski
 *   yerlerine takas edilir ve dizi başlangıçtaki haline geri döner!
 *
 * Düzeltme:
 * Döngü yalnızca dizinin yarısına kadar çalışmalıdır:
 *   for (int i = 0; i < dizi.length / 2; i++)
 *
 * Düzeltme Sonrası Çıktı:
 *   50 40 30 20 10
 */
