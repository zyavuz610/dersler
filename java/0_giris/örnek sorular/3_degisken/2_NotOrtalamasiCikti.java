/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki not ortalaması hesaplama programı çalıştırıldığında
 * ekran çıktısı ne olur?
 */
class NotOrtalamasiCikti {
    public static void main(String[] args) {
        String ad = "Zeynep";
        double vize = 70.0;
        double proje = 80.0;
        double finalNotu = 50.0;

        double ortalama = (vize * 0.30) + (proje * 0.20) + (finalNotu * 0.50);
        boolean gectiMi = ortalama >= 60.0;

        System.out.println("Öğrenci : " + ad);
        System.out.println("Ortalama: " + ortalama);
        System.out.println("Geçti mi: " + gectiMi);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Öğrenci : Zeynep
 * Ortalama: 62.0
 * Geçti mi: true
 *
 * Açıklama:
 * - vize * 0.30 = 70.0 * 0.30 = 21.0
 * - proje * 0.20 = 80.0 * 0.20 = 16.0
 * - finalNotu * 0.50 = 50.0 * 0.50 = 25.0
 * - ortalama = 21.0 + 16.0 + 25.0 = 62.0 (double türünde olduğu için 62.0 yazar)
 * - gectiMi = (62.0 >= 60.0) -> true
 */
