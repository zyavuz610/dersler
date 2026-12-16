/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki arama metodunda 'return' yerine 'break' kullanılması durumunda
 * kod nasıl çalışır ve ekran çıktısı ne olur?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * elemanAra metodundaki 'return i;' satırı yerine:
 *     System.out.println("Bulundu: " + i);
 *     break;
 * yazılırsa programın ekran çıktısı ne olur?
 */
class GuardClauseDegisiklik {

    public static int elemanAra(int[] dizi, int aranan) {
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i] == aranan) {
                return i;
            }
        }
        System.out.println("Döngü bitti.");
        return -1;
    }

    public static void main(String[] args) {
        int[] sayilar = {12, 45, 78, 23, 56};
        int indeks = elemanAra(sayilar, 23);
        System.out.println("Dönen indeks: " + indeks);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Kodun Çıktısı:
 *   Dönen indeks: 3
 *   (return i; hem döngüyü hem de metodu anında sonlandırdığı için
 *    "Döngü bitti." satırı hiç çalışmaz.)
 *
 * Değişiklik Sonrası Ekran Çıktısı:
 *   Bulundu: 3
 *   Döngü bitti.
 *   Dönen indeks: -1
 *
 * Açıklama:
 * 'break' komutu yalnızca içinde bulunduğu for döngüsünü kırar; metodu sonlandırmaz!
 * Bu nedenle 23 sayısı 3. indekste bulunduğunda "Bulundu: 3" yazdırılır, döngüden
 * çıkılır, ancak metodun kalan kısmı çalışmaya devam eder: "Döngü bitti." yazdırılır
 * ve metot geriye -1 döndürür.
 */
