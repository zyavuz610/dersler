/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodunda tarih bilgilerini tutmak için tanımlanan değişkenlerden
 * hangileri derleme hatası verir? Nedenini açıklayınız.
 */
class OctalSayiDerlemeHata {
    public static void main(String[] args) {
        int gun = 07;
        int ay = 09;   // HATALI SATIR
        int yil = 2026;

        System.out.println(gun + "/" + ay + "/" + yil);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Hatalı Satır:
 *   int ay = 09;
 *
 * Hata Nedeni:
 * - Java'da başında '0' (sıfır) bulunan tamsayı literalleri sekizlik (Octal)
 *   sayı tabanında değerlendirilir.
 * - Sekizlik tabanda yalnızca 0, 1, 2, 3, 4, 5, 6 ve 7 rakamları geçerlidir.
 * - '07' geçerli bir sekizlik sayıdır (onluk karşılığı 7), bu yüzden hata vermez.
 * - Ancak '09' içinde sekizlik tabanda bulunmayan '9' rakamı yer aldığı için
 *   derleyici hata verir.
 * - Derleme Hatası: integer number too large (bazı JDK sürümlerinde: octal number too large)
 *
 * Doğrusu:
 *   int ay = 9;
 */
