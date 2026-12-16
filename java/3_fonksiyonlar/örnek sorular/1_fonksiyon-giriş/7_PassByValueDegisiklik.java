/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki programda puanArtir metodu void olarak tanımlanmıştır.
 * Verilen değişiklik yapıldığında program nasıl çalışır ve ekran çıktısı ne olur?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * puanArtir metodunun dönüş tipi 'int' yapılıp sonuna 'return puan;' eklenirse ve
 * main metodundaki 'puanArtir(oyuncuPuani);' satırı
 * 'oyuncuPuani = puanArtir(oyuncuPuani);' şeklinde değiştirilirse çıktı ne olur?
 */
class PassByValueDegisiklik {

    public static void puanArtir(int puan) {
        puan = puan + 25;
        System.out.println("Metot içi puan: " + puan);
    }

    public static void main(String[] args) {
        int oyuncuPuani = 100;
        puanArtir(oyuncuPuani);
        puanArtir(oyuncuPuani);
        System.out.println("Son puan: " + oyuncuPuani);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Kodun Çıktısı:
 *   Metot içi puan: 125
 *   Metot içi puan: 125
 *   Son puan: 100
 *   (Pass-by-Value nedeniyle oyuncuPuani her iki çağrıda da 100 kalır.)
 *
 * Değişiklik Sonrası Ekran Çıktısı:
 *   (Yalnızca ilk çağrı atanırsa: 125, 150, Son puan: 125)
 *   (Her iki çağrı da 'oyuncuPuani = puanArtir(oyuncuPuani);' yapılırsa:)
 *   Metot içi puan: 125
 *   Metot içi puan: 150
 *   Son puan: 150
 *
 * Açıklama:
 * İlkel bir değişkenin değerini bir metot aracılığıyla kalıcı olarak güncellemenin
 * yolu, metodun yeni değeri 'return' etmesi ve çağıran tarafta bu dönüş değerinin
 * tekrar ilgili değişkene atanmasıdır.
 * - Eğer sadece 1. çağrı atanıp 2. çağrı atanmazsa:
 *   1. çağrıda oyuncuPuani 125 olur; 2. çağrıda metot içi 150 yazar ama atanmadığı için
 *   Son puan 125 kalır.
 */
