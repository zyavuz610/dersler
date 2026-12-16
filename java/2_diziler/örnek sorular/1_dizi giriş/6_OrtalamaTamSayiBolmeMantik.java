/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kod bir öğrencinin 4 sınav notunun ortalamasını ve 50'den büyük/eşit geçen sayısını hesaplamak istemektedir.
 *       Kod derlenip çalışmasına rağmen beklenen doğru sonucu (63.75) üretmiyor. Koddaki mantık hatası nedir?
 */

class Soru6_OrtalamaTamSayiBolmeMantik {
    public static void main(String[] args) {
        int[] notlar = {50, 60, 70, 75};
        int toplam = 0;
        int gecenSayisi = 0;

        for (int i = 0; i < notlar.length; i++) {
            toplam += notlar[i];
            if (notlar[i] > 50) {
                gecenSayisi++;
            }
        }

        double ortalama = toplam / notlar.length;
        System.out.println("Ortalama: " + ortalama);
        System.out.println("Geçen Sayısı: " + gecenSayisi);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Kodda 2 mantık hatası vardır:
 *
 * 1) Tamsayı Bölmesi (Küsurat Kaybı):
 *    `toplam` (255) ve `notlar.length` (4) her ikisi de `int` olduğu için `toplam / notlar.length` işlemi tamsayı bölmesi
 *    yapar ve 63 sonucunu üretir; `double` değişkene atanınca `63.0` olur (63.75 yerine).
 *    Düzeltme: `double ortalama = (double) toplam / notlar.length;`
 *
 * 2) Geçme Sınırı Koşulu:
 *    Soru "50'den büyük/eşit" notları geçen saymak istiyor ancak `notlar[i] > 50` yazıldığı için 50 alan öğrenci sayılmaz
 *    (3 yerine 4 çıkması gerekir).
 *    Düzeltme: `if (notlar[i] >= 50)`
 */
