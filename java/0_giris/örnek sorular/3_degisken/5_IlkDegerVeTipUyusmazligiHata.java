/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodunda derleme hatasına yol açan 3 farklı veri tipi ve
 * ilk değer atama hatası vardır. Her birini nedenleriyle açıklayıp düzeltiniz.
 */
class IlkDegerVeTipUyusmazligiHata {
    public static void main(String[] args) {
        int toplam;
        float pi = 3.14;      // HATA 1
        char harf = "A";      // HATA 2

        System.out.println(toplam); // HATA 3
        System.out.println(pi + " " + harf);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Tespit Edilen Hatalar:
 * 1. HATA 1 (float için 'f' soneki eksik):
 *    Java'da ondalıklı sayılar varsayılan olarak 'double' türündedir.
 *    64-bit double değer doğrudan 32-bit float değişkene atanamaz.
 *    Derleme Hatası: incompatible types: possible lossy conversion from double to float
 *    Doğrusu: float pi = 3.14f;
 *
 * 2. HATA 2 (char için çift tırnak kullanımı):
 *    Çift tırnak ("A") bir String literalidir; char türüne atanamaz.
 *    char değerleri tek tırnak ('A') içinde yazılmalıdır.
 *    Derleme Hatası: incompatible types: String cannot be converted to char
 *    Doğrusu: char harf = 'A';
 *
 * 3. HATA 3 (İlk değer atanmamış yerel değişken):
 *    Metot içindeki yerel (local) değişkenlere varsayılan değer atanmaz.
 *    'toplam' değişkeni okunmadan önce ilk değer almalıdır.
 *    Derleme Hatası: variable toplam might not have been initialized
 *    Doğrusu: int toplam = 0;
 */
