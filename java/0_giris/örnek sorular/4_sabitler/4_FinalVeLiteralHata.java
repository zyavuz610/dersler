/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodunda sabitler ve literallerle ilgili 4 farklı derleme
 * hatası bulunmaktadır. Her bir hatayı ve nedenini açıklayarak düzeltiniz.
 */
class FinalVeLiteralHata {
    public static void main(String[] args) {
        final int YIL = 2026;
        YIL = 2027;                  // HATA 1

        long nufus = 8000000000;     // HATA 2
        boolean aktif = 1;           // HATA 3
        int sayi = null;             // HATA 4
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Tespit Edilen Hatalar:
 * 1. HATA 1 (final sabiti değiştirme):
 *    'final' olarak tanımlanan YIL değişkenine ikinci kez değer atanamaz.
 *    Derleme Hatası: cannot assign a value to final variable YIL
 *    Çözüm: Yeniden atama satırı kaldırılmalı veya değişken final olmamalıdır.
 *
 * 2. HATA 2 (long literalinde 'L' eksik):
 *    Java'da tam sayı literalleri varsayılan olarak int'tir. 8000000000 sayısı
 *    int sınırını (~2.14 milyar) aşar.
 *    Derleme Hatası: integer number too large
 *    Doğrusu: long nufus = 8000000000L;
 *
 * 3. HATA 3 (boolean için sayısal literal kullanımı):
 *    C/C++'ın aksine Java'da boolean yalnızca 'true' veya 'false' alabilir;
 *    1 veya 0 kullanılamaz.
 *    Derleme Hatası: incompatible types: int cannot be converted to boolean
 *    Doğrusu: boolean aktif = true;
 *
 * 4. HATA 4 (ilkel tipe null atama):
 *    'null' literali yalnızca referans tiplerine (String, nesneler vb.)
 *    atanabilir; int gibi ilkel (primitive) tiplere atanamaz.
 *    Derleme Hatası: incompatible types: <null> cannot be converted to int
 *    Doğrusu: int sayi = 0; (veya referans tip kullanmak)
 */
