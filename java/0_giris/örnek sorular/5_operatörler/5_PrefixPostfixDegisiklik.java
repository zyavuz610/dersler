/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda belirtilen değişiklik yapılırsa ekran çıktısı nasıl değişir?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * 'int sonuc = x++ + 10;' satırındaki 'x++' ifadesi '++x' olarak değiştirilirse
 * eski ve yeni ekran çıktısı ne olur?
 */
class PrefixPostfixDegisiklik {
    public static void main(String[] args) {
        int x = 7;
        int sonuc = x++ + 10; // DEĞİŞECEK SATIR

        System.out.println("x = " + x + ", sonuc = " + sonuc);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Orijinal) Çıktı ('x++' ile):
 * x = 8, sonuc = 17
 * (Postfix olduğu için önce x'in mevcut değeri 7 ile 10 toplanır -> 17;
 *  ardından x 1 artırılarak 8 olur.)
 *
 * Değişiklik Sonrası Çıktı ('++x' ile):
 * x = 8, sonuc = 18
 * (Prefix olduğu için önce x 1 artırılarak 8 olur;
 *  ardından yeni değer olan 8 ile 10 toplanır -> 18.)
 *
 * Not: Her iki durumda da satır bittiğinde 'x' değeri 8 olur; fark, toplama
 * işleminde hangi değerin kullanıldığıdır.
 */
