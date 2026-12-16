/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodunda değişken isimlendirme kuralları, kapsam (tekrar tanım)
 * ve veri tipi sınırlarıyla ilgili 4 derleme hatası bulunmaktadır.
 * Hatalı satırları ve nedenlerini açıklayınız.
 */
class IsimlendirmeVeTekrarTanimHata {
    public static void main(String[] args) {
        int 1inciNot = 80;    // HATA 1
        int class = 5;        // HATA 2
        byte yas = 130;       // HATA 3

        int puan = 50;
        int puan = 75;        // HATA 4
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Tespit Edilen Hatalar:
 * 1. HATA 1 (Rakamla başlayan değişken adı):
 *    Değişken isimleri rakam ile başlayamaz.
 *    Doğrusu: int birinciNot = 80; veya int not1 = 80;
 *
 * 2. HATA 2 (Anahtar kelime kullanımı):
 *    'class' Java'nın ayrılmış anahtar kelimesidir (reserved keyword),
 *    değişken adı olarak kullanılamaz.
 *    Doğrusu: int sinif = 5;
 *
 * 3. HATA 3 (byte değer aralığı aşımı):
 *    'byte' tipi yalnızca -128 ile 127 arasındaki tamsayıları tutabilir.
 *    130 bu aralığın dışındadır.
 *    Derleme Hatası: incompatible types: possible lossy conversion from int to byte
 *    Doğrusu: int yas = 130; (veya short yas = 130;)
 *
 * 4. HATA 4 (Aynı isimle tekrar tanımlama):
 *    Aynı metot/blok içinde 'puan' değişkeni ikinci kez 'int puan' diye tanımlanamaz.
 *    Derleme Hatası: variable puan is already defined in method main
 *    Doğrusu: puan = 75; (türü tekrar yazmadan değeri güncellemek)
 */
