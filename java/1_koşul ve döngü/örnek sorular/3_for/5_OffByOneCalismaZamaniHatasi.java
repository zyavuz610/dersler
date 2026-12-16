/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı Hatası)
 * SORU: Aşağıdaki Java kodu derlenir mi? Çalıştırıldığında hangi hatayı verir
 *       ve bu hata ("Off-by-One") nasıl düzeltilir?
 */

class OffByOneCalismaZamaniHatasi {
    public static void main(String[] args) {
        int[] notlar = {70, 85, 90, 60};
        int toplam = 0;

        for (int i = 0; i <= notlar.length; i++) {
            toplam += notlar[i];
        }

        System.out.println("Toplam: " + toplam);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Derleme Durumu:
 * - Kod sorunsuz DERLENİR (sözdizimi geçerlidir).
 *
 * Çalışma Zamanı Hatası:
 * - `notlar` dizisinin uzunluğu 4'tür (`notlar.length == 4`) ve geçerli indeksleri
 *   `0, 1, 2, 3`'tür.
 * - Döngü koşulu `i <= notlar.length` yazıldığı için `i = 4` olduğunda `notlar[4]`
 *   elemanına erişilmeye çalışılır.
 * - Bu durum çalışma zamanında `ArrayIndexOutOfBoundsException` hatasına yol açar
 *   (Off-by-One / Bir Fazla hatası).
 *
 * Düzeltme:
 * Koşul `i < notlar.length` yapılmalı (veya indeks gerekmiyorsa `for (int not : notlar)`
 * `for-each` döngüsü kullanılmalıdır).
 */
