/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı Hatası)
 *
 * SORU:
 * Aşağıdaki Java programı bir metnin son karakterini ekrana yazdırmak için
 * yazılmıştır. Kod derlenirken hata verir mi? Çalıştırıldığında ne olur?
 * Hatanın adını, nedenini ve doğru çözümünü yazınız.
 */
class IndisAsimiCalismaZamaniHata {
    public static void main(String[] args) {
        String metin = "Java!";
        char sonKarakter = metin.charAt(metin.length()); // ÇALIŞMA ZAMANI HATASI

        System.out.println("Son karakter: " + sonKarakter);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Derleme Durumu:
 * - Sözdizimi doğrudur, DERLEME HATASI VERMEZ.
 *
 * Çalışma Zamanı Hatası (Runtime Exception):
 * - "Java!" metninin uzunluğu 5'tir (metin.length() == 5).
 * - Karakter indisleri 0'dan başladığı için geçerli indisler: 0, 1, 2, 3, 4'tür.
 * - metin.charAt(5) çağrısı geçerli aralığın dışına çıktığı için program çöker:
 *   java.lang.StringIndexOutOfBoundsException: Index 5 out of bounds for length 5
 *
 * Doğru Çözüm:
 *   char sonKarakter = metin.charAt(metin.length() - 1); // '!'
 */
