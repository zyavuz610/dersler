/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki programda iki ayrı döngü yer almaktadır:
 *       1. Döngü: 1'den 6'ya kadar tüm sayıları ekrana yazdırmak istemektedir.
 *       2. Döngü: 5'ten 1'e kadar geriye saymak istemektedir.
 *       Her iki döngüdeki mantık hatasını ve çalışma davranışını açıklayınız.
 */

class SonsuzDonguVeGovdeSayacMantik {
    public static void main(String[] args) {
        // 1. Döngü: 1'den 6'ya kadar tüm sayıları yazdırmalıydı
        for (int i = 1; i <= 6; i++) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        // 2. Döngü: 5'ten 1'e geriye saymalıydı
        for (int k = 5; k >= 1; k++) {
            System.out.println(k);
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * 1. Döngüdeki Mantık Hatası (Gövde İçinde Sayaç Değiştirme):
 *    - `i` hem `for` başlığında (`i++`) hem de gövde içinde (`i++`) artırıldığı için
 *      sayaç 2'şer 2'şer artar.
 *    - 1 2 3 4 5 6 yerine yalnızca `1 3 5 ` yazdırılır.
 *    - Düzeltme: Gövde içindeki fazladan `i++;` satırı silinmelidir.
 *
 * 2. Döngüdeki Mantık Hatası (Sonsuz Döngü):
 *    - Geriye saymak için `k--` yazılması gerekirken `k++` yazılmıştır.
 *    - `k` değeri 5, 6, 7, ... şeklinde sürekli büyür ve `k >= 1` koşulu (int taşmasına
 *      kadar milyarlarca tur boyunca) `true` kalarak istenmeyen sonsuz döngü oluşturur.
 *    - Düzeltme: Güncelleme kısmı `k--` yapılmalıdır.
 */
