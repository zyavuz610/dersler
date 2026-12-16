/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program yıllık gelire göre vergi oranını belirlemek için yazılmıştır:
 *   - 110.000 TL altı: %15 (0.15)
 *   - 110.000 - 230.000 TL arası: %20 (0.20)
 *   - 230.000 - 870.000 TL arası: %27 (0.27)
 *   - 870.000 TL ve üzeri: %35 (0.35)
 * Kod hatasız derlenmektedir ancak yüksek gelirlerde yanlış oran döndürmektedir.
 * Mantık hatasını bulunuz, mevcut çıktıyı yazınız ve kodu düzeltiniz.
 */
class VergiDilimiMantikHatasi {

    public static double vergiOraniBelirle(double gelir) {
        if (gelir < 110000) {
            return 0.15;
        } else if (gelir >= 110000) {
            return 0.20;
        } else if (gelir >= 230000) {
            return 0.27;
        } else {
            return 0.35;
        }
    }

    public static void main(String[] args) {
        System.out.println("90.000 TL oran  : " + vergiOraniBelirle(90000));
        System.out.println("300.000 TL oran : " + vergiOraniBelirle(300000));
        System.out.println("950.000 TL oran : " + vergiOraniBelirle(950000));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Hatalı) Ekran Çıktısı:
 *   90.000 TL oran  : 0.15
 *   300.000 TL oran : 0.2
 *   950.000 TL oran : 0.2
 *
 * Mantık Hatası:
 * else-if merdiveninde 'gelir >= 110000' koşulu, daha büyük eşiklerden (230000 ve
 * 870000) önce yazılmıştır. 300.000 ve 950.000 değerleri de 110.000'den büyük olduğu
 * için ilk 'else if (gelir >= 110000)' bloğuna girer ve hemen 'return 0.20' ile
 * metottan çıkar. Alttaki %27 ve %35 dallarına hiçbir zaman ulaşılamaz.
 *
 * Düzeltme (Üst sınırlara göre artan sırada veya alt sınırlara göre azalan sırada yazılmalı):
 *   if (gelir < 110000) return 0.15;
 *   else if (gelir < 230000) return 0.20;
 *   else if (gelir < 870000) return 0.27;
 *   else return 0.35;
 */
