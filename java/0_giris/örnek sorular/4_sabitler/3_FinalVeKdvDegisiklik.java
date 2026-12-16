/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda belirtilen değişiklik yapılırsa program derlenir mi,
 * nasıl çalışır ve ekran çıktısı ne olur?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * Aşağıdaki 'final double KDV_ORANI = 0.20;' satırının altına
 * 'KDV_ORANI = 0.10;' satırı eklenirse ne olur?
 * Peki 'final' anahtar kelimesi kaldırılarak 'KDV_ORANI = 0.10;' yazılırsa
 * yeni ekran çıktısı ne olur?
 */
class FinalVeKdvDegisiklik {
    public static void main(String[] args) {
        final double KDV_ORANI = 0.20;
        double fiyat = 200.0;

        // KDV_ORANI = 0.10;  <-- DEĞİŞİKLİK NOKTASI

        double toplam = fiyat + (fiyat * KDV_ORANI);
        System.out.println("KDV Dahil Toplam: " + toplam + " TL");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Orijinal) Çıktı:
 * KDV Dahil Toplam: 240.0 TL
 * (200.0 + 200.0 * 0.20 = 240.0)
 *
 * 1. Senaryo ('final' dururken 'KDV_ORANI = 0.10;' eklenirse):
 *    Program DERLENMEZ! 'final' ile tanımlanan sabit bir değişkene ilk değer
 *    atandıktan sonra tekrar değer atanamaz.
 *    Derleme Hatası: cannot assign a value to final variable KDV_ORANI
 *
 * 2. Senaryo ('final' kaldırılıp 'KDV_ORANI = 0.10;' yazılırsa):
 *    Program derlenir ve çalışır. Yeni KDV oranı %10 olur:
 *    200.0 + (200.0 * 0.10) = 220.0
 *    Yeni Ekran Çıktısı:
 *    KDV Dahil Toplam: 220.0 TL
 */
