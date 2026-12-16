/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki program derlenir mi? Çalıştırıldığında ne olur?
 *       Koddaki hatayı ve nedenini açıklayınız.
 */

class NoktaliVirgulVeGuncellemeMantik {
    public static void main(String[] args) {
        int sayac = 1;

        while (sayac <= 5);
        {
            System.out.println("Sayaç: " + sayac);
            sayac++;
        }

        System.out.println("Program tamamlandı.");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Derleme Durumu:
 * - Kod sorunsuz DERLENİR (sözdizimi hatası değildir).
 *
 * Çalışma Davranışı ve Mantık Hatası:
 * - `while (sayac <= 5);` satırının sonundaki noktalı virgül (`;`), boş gövdeli bir
 *   `while` döngüsü oluşturur.
 * - `sayac` başlangıçta 1 olduğu için `1 <= 5` koşulu `true` olur ve döngü boş ifadeyi
 *   tekrarlayıp durur. `sayac++` satırı döngünün dışında kaldığı için `sayac` hiç artmaz.
 * - Program üstteki satırda SONSUZ DÖNGÜYE girip donar; ekrana hiçbir şey yazdırılmaz.
 *
 * Düzeltme:
 * `while (sayac <= 5)` ifadesinin sonundaki `;` kaldırılmalıdır.
 */
