/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki kodda 5! (5 faktöriyel = 120) hesaplanmak ve ardından dizideki
 *       her notun 10 puan artırılması amaçlanmaktadır.
 *       Kod hatasız çalışır ancak her iki sonuç da yanlıştır.
 *       Mevcut ekran çıktısı ne olur ve 2 mantık hatası nerededir?
 */

class FaktoriyelVeForEachMantikHatasi {
    public static void main(String[] args) {
        int n = 5;
        int faktoriyel = 0;

        for (int i = 1; i <= n; i++) {
            faktoriyel *= i;
        }
        System.out.println("5! = " + faktoriyel);

        int[] notlar = {50, 60, 70};
        for (int not : notlar) {
            not += 10;
        }
        System.out.println("İlk not: " + notlar[0]);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Hatalı Çıktı:
 * 5! = 0
 * İlk not: 50
 *
 * Mantık Hataları:
 * 1. Çarpım Akümülatörünü 0 Başlatma (`int faktoriyel = 0;`):
 *    - Çarpma işleminde 0 yutan elemandır. Her adımda `0 * i = 0` olur.
 *    - Doğrusu: Çarpım biriktiricisi `1` ile başlatılmalıdır (`long faktoriyel = 1;`).
 *
 * 2. `for-each` ile Dizi Elemanını Değiştirmeye Çalışma:
 *    - `for (int not : notlar)` döngüsünde `not` değişkeni dizi elemanının bir KOPYASIDIR.
 *    - `not += 10;` yalnızca yerel kopyayı değiştirir, `notlar` dizisini ETKİLEMEZ.
 *    - Doğrusu: Dizi elemanlarını yerinde güncellemek için indeksli klasik `for`
 *      kullanılmalıdır (`for (int i = 0; i < notlar.length; i++) notlar[i] += 10;`).
 */
