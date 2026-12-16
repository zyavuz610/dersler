/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda iki farklı ters çevirme yaklaşımı (yerinde değiştiren ve
 * yeni dizi döndüren) bulunmaktadır. Verilen değişiklik yapılırsa ekran çıktısı ne olur?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * main metodundaki 'int[] b = tersCevirYeniDizi(a);' satırı yerine
 * 'tersCevirYerinde(a);' yazılıp ardından 'b' yerine 'a' dizisi yazdırılırsa ve
 * 'a[0] = 99;' satırı eklenirse iki yaklaşım arasındaki fark çıktıya nasıl yansır?
 */
class YerindeVsYeniDiziDegisiklik {

    public static void tersCevirYerinde(int[] dizi) {
        int sol = 0, sag = dizi.length - 1;
        while (sol < sag) {
            int gecici = dizi[sol];
            dizi[sol] = dizi[sag];
            dizi[sag] = gecici;
            sol++;
            sag--;
        }
    }

    public static int[] tersCevirYeniDizi(int[] dizi) {
        int[] sonuc = new int[dizi.length];
        for (int i = 0; i < dizi.length; i++) {
            sonuc[i] = dizi[dizi.length - 1 - i];
        }
        return sonuc;
    }

    public static void yazdir(String ad, int[] d) {
        System.out.print(ad + ": ");
        for (int x : d) System.out.print(x + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] b = tersCevirYeniDizi(a);
        b[0] = 99;
        yazdir("a", a);
        yazdir("b", b);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Kodun Çıktısı (Saf / Yeni Dizi Yaklaşımı):
 *   a: 1 2 3 4
 *   b: 99 3 2 1
 *   (tersCevirYeniDizi yeni bir dizi ürettiği için a bozulmaz; b[0] = 99 sadece b'yi etkiler.)
 *
 * Değişiklik Sonrası Ekran Çıktısı (Yerinde / In-Place Yaklaşımı):
 *   a: 99 3 2 1
 *   (tersCevirYerinde(a) orijinal diziyi doğrudan {4, 3, 2, 1} haline getirir.
 *    Ardından a[0] = 99 yapıldığında orijinal dizi {99, 3, 2, 1} olur.)
 *
 * Açıklama:
 * - tersCevirYeniDizi ekstra bellek (Heap) kullanır ama orijinal veriyi korur.
 * - tersCevirYerinde ek bellek açmaz, ancak orijinal diziyi kalıcı olarak değiştirir.
 */
