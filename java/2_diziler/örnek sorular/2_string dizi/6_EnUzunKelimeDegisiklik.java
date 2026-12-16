/*
 * SORU TÜRÜ: Kod Değişikliği
 * SORU: Aşağıdaki kod bir String dizisindeki en uzun kelimeyi bulmaktadır.
 *       1) Mevcut kodun ekran çıktısı nedir?
 *       2) DEĞİŞİKLİK SENARYOSU:
 *          `if (kelimeler[i].length() > enUzun.length())` koşulundaki `>` operatörü `>=` yapılırsa ekran çıktısı ne olur?
 */

class Soru6_EnUzunKelimeDegisiklik {
    public static void main(String[] args) {
        String[] kelimeler = {"Java", "Algoritma", "Kod", "Bilgisayr", "Veri"};
        String enUzun = kelimeler[0];

        for (int i = 1; i < kelimeler.length; i++) {
            if (kelimeler[i].length() > enUzun.length()) {
                enUzun = kelimeler[i];
            }
        }

        System.out.println("En uzun: " + enUzun + " (" + enUzun.length() + ")");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * 1) Mevcut kodun çıktısı:
 *    En uzun: Algoritma (9)
 *    Açıklama: "Algoritma" ve "Bilgisayr" her ikisi de 9 karakterlidir. `>` kullanıldığında eşit uzunluktaki
 *    "Bilgisayr" geldiğinde `9 > 9` yanlış olduğu için `enUzun` güncellenmez ve İLK bulunan en uzun kelime kalır.
 *
 * 2) `>=` yapılırsa çıktı:
 *    En uzun: Bilgisayr (9)
 *    Açıklama: `9 >= 9` doğru olacağı için `enUzun` güncellenir ve SON bulunan en uzun kelime seçilir.
 */
