/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda replace() metodunun büyük/küçük harf duyarlılığı
 * test edilmektedir. Belirtilen değişiklik yapılırsa çıktı nasıl değişir?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * 'String sonuc = cumle.replace("elma", "çilek");' satırını
 * 'String sonuc = cumle.toLowerCase().replace("elma", "çilek");' şeklinde
 * değiştirirsek eski ve yeni ekran çıktısı ne olur?
 */
class ReplaceVeBuyukKucukHarfDegisiklik {
    public static void main(String[] args) {
        String cumle = "Elma, armut ve elma.";
        String sonuc = cumle.replace("elma", "çilek"); // DEĞİŞECEK SATIR

        System.out.println(sonuc);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut (Orijinal) Çıktı:
 * Elma, armut ve çilek.
 * (replace metodu büyük/küçük harfe duyarlı olduğu için baştaki "Elma"
 *  değişmez, yalnızca küçük harfli "elma" yerine "çilek" yazılır.)
 *
 * Değişiklik Sonrası Çıktı:
 * çilek, armut ve çilek.
 * (Önce toLowerCase() ile tüm metin "elma, armut ve elma." haline getirilir,
 *  ardından her iki "elma" da "çilek" ile değiştirilir.)
 */
