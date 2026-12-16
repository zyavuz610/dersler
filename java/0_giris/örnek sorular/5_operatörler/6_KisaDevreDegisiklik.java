/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda mantıksal operatör değiştirildiğinde program nasıl çalışır
 * ve ekran çıktısı nasıl değişir?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * 'boolean test = (a > 10) && (++b > 5);' satırındaki '&&' operatörü
 * tek '&' (kısa devre yapmayan mantıksal VE) olarak değiştirilirse
 * eski ve yeni ekran çıktısı ne olur?
 */
class KisaDevreDegisiklik {
    public static void main(String[] args) {
        int a = 5;
        int b = 5;

        boolean test = (a > 10) && (++b > 5); // DEĞİŞECEK SATIR
        System.out.println("test = " + test + ", b = " + b);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Orijinal) Çıktı ('&&' ile):
 * test = false, b = 5
 * (Sol taraf (5 > 10) false olduğu için kısa devre olur, '++b' çalıştırılmaz.)
 *
 * Değişiklik Sonrası Çıktı ('&' ile):
 * test = false, b = 6
 * (Tek '&' operatörü kısa devre YAPMAZ; sol taraf false olsa bile sağ taraftaki
 *  '(++b > 5)' ifadesini mutlaka değerlendirir. Bu yüzden b 1 artarak 6 olur.
 *  Sonuç yine false & true = false olarak kalır.)
 */
