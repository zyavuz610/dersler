/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı)
 * SORU: Aşağıdaki `maxBul` metodu boş bir dizi veya `null` referans ile çağrıldığında ne olur?
 *       Oluşacak çalışma zamanı hatalarını (Exception adlarıyla) belirtip metodu güvenli hale nasıl getireceğinizi yazınız.
 */

class Soru6_BosDiziVeNullHata {
    public static int maxBul(int[] dizi) {
        int enBuyuk = dizi[0];
        for (int i = 1; i < dizi.length; i++) {
            if (dizi[i] > enBuyuk) {
                enBuyuk = dizi[i];
            }
        }
        return enBuyuk;
    }

    public static void main(String[] args) {
        int[] bosDizi = {};
        System.out.println(maxBul(bosDizi));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * 1) `bosDizi` (`length == 0`) gönderildiğinde:
 *    `int enBuyuk = dizi[0];` satırında `ArrayIndexOutOfBoundsException` hatası fırlatılır, çünkü 0. indeks yoktur.
 *
 * 2) `null` gönderildiğinde (`maxBul(null)`):
 *    `dizi[0]` erişiminde `NullPointerException` hatası fırlatılır.
 *
 * Düzeltme (Güvenlik Kontrolü):
 * Metodun en başına aşağıdaki kontrol eklenmelidir:
 *   if (dizi == null || dizi.length == 0) {
 *       throw new IllegalArgumentException("Dizi null veya boş olamaz!");
 *   }
 */
