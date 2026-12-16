/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Java'da bir metottan birden fazla değer döndürmek için int[] dizisi kullanılmıştır.
 * Verilen değişiklik yapıldığında programın ekran çıktısı ne olur?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * analizPaketi metodundaki 'return new int[] { enKucuk, enBuyuk, toplam };' satırı
 * 'return new int[] { toplam, enBuyuk, enKucuk };' şeklinde değiştirilirse
 * main metodunun ekran çıktısı ne olur?
 */
class DiziCokluDonusDegisiklik {

    public static int[] analizPaketi(int a, int b, int c) {
        int enKucuk = Math.min(a, Math.min(b, c));
        int enBuyuk = Math.max(a, Math.max(b, c));
        int toplam = a + b + c;
        return new int[] { enKucuk, enBuyuk, toplam };
    }

    public static void main(String[] args) {
        int[] sonuc = analizPaketi(12, 5, 18);
        System.out.println("Min   : " + sonuc[0]);
        System.out.println("Max   : " + sonuc[1]);
        System.out.println("Toplam: " + sonuc[2]);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Kodun Çıktısı:
 *   Min   : 5
 *   Max   : 18
 *   Toplam: 35
 *
 * Değişiklik Sonrası Ekran Çıktısı:
 *   Min   : 35
 *   Max   : 18
 *   Toplam: 5
 *
 * Açıklama:
 * Dizi döndüren metotlarda çağıran taraf indeks sırasına (0: min, 1: max, 2: toplam)
 * güvenerek değerleri okur. Metot içindeki dizi elemanlarının sırası değiştirilip
 * main güncellenmediğinde:
 * - sonuc[0] artık toplamı (35) tutar ama ekrana "Min" etiketiyle basılır.
 * - sonuc[1] enBuyuk (18) olarak kalır.
 * - sonuc[2] enKucuk (5) olur ama "Toplam" etiketiyle basılır.
 * (Bu soru, dizi ile çoklu değer döndürmede indeks sözleşmesinin önemini vurgular.)
 */
