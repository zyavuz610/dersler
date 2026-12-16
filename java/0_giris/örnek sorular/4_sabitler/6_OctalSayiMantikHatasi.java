/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program, yılın 12. ayı olan Aralık ayını ekrana "Ay: 12" şeklinde
 * yazdırmak için yazılmıştır. Kod derlenmekte ve hata vermeden çalışmaktadır;
 * ancak ekrana beklenmedik bir değer basmaktadır.
 * Ekrana ne yazar, mantık hatası nedir ve nasıl düzeltilir?
 */
class OctalSayiMantikHatasi {
    public static void main(String[] args) {
        int gun = 05;
        int ay = 012;

        System.out.println("Gün: " + gun);
        System.out.println("Ay: " + ay);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Çıktı (Hatalı):
 * Gün: 5
 * Ay: 10
 *
 * Mantık Hatası:
 * - '012' literalinin başına hizalama amacıyla '0' konulduğu için Java bunu
 *   onluk (decimal) 12 olarak değil, sekizlik (octal) 12 olarak okur.
 * - Sekizlik 012 sayısının onluk karşılığı: 1 * 8^1 + 2 * 8^0 = 8 + 2 = 10'dur.
 * - 1 ve 2 rakamları sekizlik tabanda geçerli olduğu için derleyici hata vermez,
 *   bu da sessiz bir mantık hatasına yol açar.
 *
 * Düzeltme:
 *   int gun = 5;
 *   int ay = 12;
 *
 * Düzeltme Sonrası Doğru Çıktı:
 * Gün: 5
 * Ay: 12
 */
