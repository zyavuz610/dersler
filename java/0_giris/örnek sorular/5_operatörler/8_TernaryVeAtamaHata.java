/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodunda operatör kullanımıyla ilgili 2 derleme hatası vardır.
 * Hatalı satırları, hata nedenlerini ve doğru yazılışlarını belirtiniz.
 */
class TernaryVeAtamaHata {
    public static void main(String[] args) {
        int notDegeri = 70;

        boolean tamNotMu = (notDegeri = 100);               // HATA 1
        String durum = (notDegeri >= 60) ? "Geçti" : 0;     // HATA 2

        System.out.println(tamNotMu + " " + durum);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Tespit Edilen Hatalar:
 * 1. HATA 1 ('=' ile '==' karışıklığı):
 *    '(notDegeri = 100)' ifadesi karşılaştırma değil, atama yapar ve sonuç
 *    olarak int (100) döndürür. int değer boolean değişkene atanamaz.
 *    Derleme Hatası: incompatible types: int cannot be converted to boolean
 *    Doğrusu: boolean tamNotMu = (notDegeri == 100);
 *
 * 2. HATA 2 (Ternary operatöründe uyumsuz tip):
 *    Ternary ifadesinin ilk dalı String ("Geçti"), ikinci dalı int (0) döndürür.
 *    Sonuç String türünde bir değişkene atanacağı için her iki dal da String
 *    uyumlu olmalıdır.
 *    Derleme Hatası: incompatible types: bad type in conditional expression
 *    (int cannot be converted to String)
 *    Doğrusu: String durum = (notDegeri >= 60) ? "Geçti" : "Kaldı";
 */
