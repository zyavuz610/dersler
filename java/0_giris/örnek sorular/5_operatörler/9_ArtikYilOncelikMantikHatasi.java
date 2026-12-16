/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Artık yıl kuralı: Bir yıl 4'e tam bölünmeli VE 100'e bölünmemeli,
 * VEYA 400'e tam bölünmelidir. (Örneğin 1900 artık yıl DEĞİLDİR.)
 * Aşağıdaki program 1900 yılı için 'false' üretmesi gerekirken 'true'
 * üretmektedir. Koddaki mantık hatası nedir ve nasıl düzeltilmelidir?
 */
class ArtikYilOncelikMantikHatasi {
    public static void main(String[] args) {
        int yil = 1900;

        boolean artikYilMi = (yil % 4 == 0) || (yil % 100 != 0) && (yil % 400 == 0);
        System.out.println(yil + " artık yıl mı? " + artikYilMi);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Çıktı (Hatalı):
 * 1900 artık yıl mı? true
 *
 * Mantık Hatası:
 * - '&&' ve '||' operatörlerinin yeri yanlış yazılmıştır!
 * - '1900 % 4 == 0' ifadesi true olduğu için '||' (VEYA) operatörü kısa devre
 *   yapar ve 100'e / 400'e bölünme şartlarına bakmadan sonucu 'true' döndürür.
 * - Oysa 1900, 100'e tam bölündüğü ve 400'e bölünmediği için artık yıl değildir.
 *
 * Düzeltme (Doğru bağlaçlar ve parantezlerle):
 *   boolean artikYilMi = (yil % 4 == 0 && yil % 100 != 0) || (yil % 400 == 0);
 *
 * Düzeltme Sonrası Doğru Çıktı:
 * 1900 artık yıl mı? false
 * (Not: 2024 için true, 2000 için true, 1900 için false verir.)
 */
