/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki program, öğrencinin puanına göre harf notunu yazdırmak istemektedir.
 *       Kod derlenip çalıştığında hata vermemektedir ancak yanlış sonuç üretmektedir.
 *       Bu koddaki mantık hatası nedir ve nasıl düzeltilmelidir?
 */

class NotSiralamaMantikHatasi {
    public static void main(String[] args) {
        int puan = 95;

        if (puan >= 50) {
            System.out.println("Harf Notu: CC (Geçti)");
        } else if (puan >= 70) {
            System.out.println("Harf Notu: BB (İyi)");
        } else if (puan >= 90) {
            System.out.println("Harf Notu: AA (Mükemmel)");
        } else {
            System.out.println("Harf Notu: FF (Kaldı)");
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Hatalı Çıktı:
 * Harf Notu: CC (Geçti)
 *
 * Mantık Hatası:
 * - Basamaklı `if - else if` yapılarında koşullar yukarıdan aşağıya doğru kontrol
 *   edilir ve `true` üreten İLK bloğa girilip diğer tüm dallar atlanır.
 * - `puan >= 50` en geniş koşul olduğu için en başa yazıldığında, 70 ve 90 üzeri
 *   tüm puanlar da 50'den büyük olduğundan ilk bloğa girer.
 * - `puan >= 70` ve `puan >= 90` dallarına hiçbir zaman ulaşılamaz (ulaşılamayan/ölü mantık).
 *
 * Düzeltme:
 * Koşullar en dar/yüksek sınırdan en geniş/düşük sınıra doğru sıralanmalıdır:
 *   if (puan >= 90) { ... }
 *   else if (puan >= 70) { ... }
 *   else if (puan >= 50) { ... }
 *   else { ... }
 */
