/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda belirtilen iki satırın yeri değiştirilirse
 * ekran çıktısı nasıl değişir?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * 'x = y + 5;' (Satır A) ile 'y = x * 2;' (Satır B) satırlarının
 * sırası yer değiştirilirse (önce Satır B, sonra Satır A çalışırsa)
 * eski ve yeni ekran çıktısı ne olur?
 */
class DegiskenDegerGuncellemeDegisiklik {
    public static void main(String[] args) {
        int x = 4;
        int y = 3;

        x = y + 5; // Satır A
        y = x * 2; // Satır B

        System.out.println("x = " + x + ", y = " + y);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Orijinal) Çıktı:
 * x = 8, y = 16
 * (Adımlar: x = 3 + 5 = 8; ardından y = 8 * 2 = 16)
 *
 * Değişiklik Sonrası Çıktı:
 * x = 13, y = 8
 * (Adımlar: önce y = 4 * 2 = 8; ardından x = 8 + 5 = 13)
 *
 * Açıklama:
 * - Java'da komutlar yukarıdan aşağıya sırayla çalışır ve her atama
 *   değişkenin bellekteki değerini anında günceller.
 * - Satır sırası değiştiğinde ikinci satır, birincinin ürettiği yeni değeri
 *   kullandığı için sonuçlar tamamen değişir.
 */
