/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java sınıfında derleme hatasına yol açan 2 farklı sorunu bulunuz
 * ve her ikisinin nasıl düzeltileceğini açıklayınız.
 */
class EksikReturnVeTipHata {

    public static String isaretBelirle(int sayi) {
        if (sayi > 0) {
            return "Pozitif";
        } else if (sayi < 0) {
            return "Negatif";
        }
    }

    public static int bolme(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        System.out.println(isaretBelirle(0));
        System.out.println(bolme(9.0, 2.0));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * 1. Hata (Missing return statement - Eksik return ifadesi):
 *    isaretBelirle metodunda sayi > 0 ve sayi < 0 durumları için return vardır,
 *    fakat sayi == 0 olduğunda hiçbir return çalışmamaktadır. Java derleyicisi
 *    değer döndüren bir metotta tüm olası dalların return ile bitmesini zorunlu kılar.
 *    Düzeltme: Sonuna 'else { return "Sıfır"; }' veya doğrudan 'return "Sıfır";' eklenir.
 *
 * 2. Hata (Incompatible types - Tip Uyuşmazlığı):
 *    bolme metodunun dönüş tipi 'int' olarak belirtilmiştir, ancak 'a / b' ifadesi
 *    'double' türünde bir sonuç üretir. double değer otomatik olarak int'e daraltılamaz.
 *    Düzeltme: 'return (int)(a / b);' şeklinde açık tür dönüşümü (casting) yapılmalı
 *    veya metodun dönüş tipi 'double' yapılmalıdır.
 */
