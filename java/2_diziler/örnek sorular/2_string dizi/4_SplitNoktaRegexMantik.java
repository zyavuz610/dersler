/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kod bir dosya adını noktaya göre parçalayıp parça sayısını ve dosya uzantısını ("pdf") bulmayı amaçlamaktadır.
 *       Kod neden beklenen sonucu vermiyor? Hatanın sebebi nedir ve nasıl düzeltilir?
 */

class Soru4_SplitNoktaRegexMantik {
    public static void main(String[] args) {
        String dosya = "proje.rapor.pdf";
        String[] parcalar = dosya.split(".");

        System.out.println("Parça sayısı: " + parcalar.length);
        if (parcalar.length > 0) {
            System.out.println("Uzantı: " + parcalar[parcalar.length - 1]);
        } else {
            System.out.println("Uzantı bulunamadı!");
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı:
 * Parça sayısı: 0
 * Uzantı bulunamadı!
 *
 * Mantık Hatası:
 * - Java'da `String.split()` metodu parametre olarak düz karakter değil Düzenli İfade (Regex) alır.
 * - Regex'te nokta (`.`) "herhangi bir karakter" anlamına gelir. Bu nedenle metindeki her karakter ayırıcı sayılır ve
 *   sondaki boş parçalar atıldığı için 0 elemanlı boş bir dizi döner.
 *
 * Düzeltme:
 * - Nokta karakterini kaçış karakteriyle belirtmek gerekir:
 *   `String[] parcalar = dosya.split("\\.");`
 * - Düzeltme sonrası çıktı: Parça sayısı: 3, Uzantı: pdf
 */
