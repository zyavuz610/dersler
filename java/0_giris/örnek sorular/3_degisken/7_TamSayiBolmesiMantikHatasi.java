/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program, vize (75) ve final (80) notlarının aritmetik ortalamasını
 * 77.5 olarak hesaplamak için yazılmıştır. Kod derlenip çalışmakta ancak
 * 77.5 yerine 77.0 yazdırmaktadır.
 * Bu mantık hatasının sebebi nedir ve nasıl düzeltilir?
 */
class TamSayiBolmesiMantikHatasi {
    public static void main(String[] args) {
        int vize = 75;
        int finalNotu = 80;

        double ortalama = (vize + finalNotu) / 2;
        System.out.println("Ortalama: " + ortalama);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Çıktı (Hatalı):
 * Ortalama: 77.0
 *
 * Mantık Hatası:
 * - (vize + finalNotu) ifadesi 155 (int) üretir.
 * - Bölen sayı olan '2' de int türünde olduğu için Java tamsayı bölmesi yapar:
 *   155 / 2 = 77 (ondalık kısım olan 0.5 kaybolur).
 * - 'ortalama' değişkeninin 'double' olması bölme işlemi bittikten sonra
 *   devreye girer; bu yüzden 77 sayısı 77.0 olarak atanır.
 *
 * Düzeltme:
 *   double ortalama = (vize + finalNotu) / 2.0;
 *   // veya: double ortalama = (double) (vize + finalNotu) / 2;
 *
 * Düzeltme Sonrası Doğru Çıktı:
 * Ortalama: 77.5
 */
