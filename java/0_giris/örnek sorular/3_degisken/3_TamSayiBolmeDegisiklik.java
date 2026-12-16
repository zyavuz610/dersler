/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda belirtilen satır değiştirilirse ekran çıktısı nasıl değişir?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * 'double sonuc = pay / payda;' satırını
 * 'double sonuc = (double) pay / payda;' şeklinde değiştirirsek
 * eski ve yeni ekran çıktısı ne olur?
 */
class TamSayiBolmeDegisiklik {
    public static void main(String[] args) {
        int pay = 7;
        int payda = 2;

        double sonuc = pay / payda; // DEĞİŞECEK SATIR
        System.out.println("Sonuç: " + sonuc);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Orijinal) Çıktı:
 * Sonuç: 3.0
 *
 * Değişiklik Sonrası Çıktı:
 * Sonuç: 3.5
 *
 * Açıklama:
 * - Orijinal kodda hem 'pay' (7) hem de 'payda' (2) int türündedir.
 *   Java iki tamsayıyı bölerken tamsayı bölmesi yapar: 7 / 2 = 3 (0.5 kısmı atılır).
 *   Sonuç double değişkene atandığında 3.0 olarak saklanır.
 * - '(double) pay / payda' yazıldığında 'pay' önce 7.0 (double) türüne dönüştürülür.
 *   Ondalıklı bölme yapıldığı için 7.0 / 2 = 3.5 sonucu elde edilir.
 */
