/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodunda derleme hatasına yol açan 2 farklı sorunu tespit ediniz
 * ve her ikisinin doğru yazımını gösteriniz.
 */
class VarargsVeCagriHata {

    public static int topla(int... sayilar, String etiket) {
        int toplam = 0;
        for (int s : sayilar) {
            toplam += s;
        }
        System.out.println(etiket + ": " + toplam);
        return toplam;
    }

    public static void yazdir(int[] dizi) {
        for (int eleman : dizi) {
            System.out.print(eleman + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] liste = {10, 20, 30};
        yazdir(liste[]);
        topla(1, 2, 3, "Sonuç");
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * 1. Hata (Varargs Parametre Sırası):
 *    'topla(int... sayilar, String etiket)' tanımı geçersizdir.
 *    Java'da değişken sayıda argüman (varargs) parametresi, parametre listesinin
 *    EN SONUNDA yer almak zorundadır.
 *    Düzeltme: 'public static int topla(String etiket, int... sayilar)'
 *    ve çağrı: 'topla("Sonuç", 1, 2, 3);'
 *
 * 2. Hata (Metot Çağrısında Köşeli Parantez Kullanımı):
 *    'yazdir(liste[]);' hatalı bir sözdizimidir. Bir dizi metoda argüman olarak
 *    gönderilirken yalnızca dizinin adı yazılır, köşeli parantez konulmaz.
 *    Düzeltme: 'yazdir(liste);'
 */
