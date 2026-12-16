/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı nedir? Satır satır yazınız.
 */

class Soru1_SplitVeJoinCikti {
    public static void main(String[] args) {
        String metin = "Karadeniz-Teknik-Universitesi-Bilgisayar";
        String[] parcalar = metin.split("-");

        System.out.println("Boyut: " + parcalar.length);
        System.out.println("İlk: " + parcalar[0] + " (" + parcalar[0].length() + ")");
        System.out.println("Son: " + parcalar[parcalar.length - 1]);
        System.out.println("Birleşim: " + String.join(" ", parcalar));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Boyut: 4
 * İlk: Karadeniz (9)
 * Son: Bilgisayar
 * Birleşim: Karadeniz Teknik Universitesi Bilgisayar
 *
 * Açıklama:
 * - `split("-")` metni `-` karakterlerinden 4 parçaya böler:
 *   ["Karadeniz", "Teknik", "Universitesi", "Bilgisayar"].
 * - `parcalar.length` dizideki eleman sayısını (4), `parcalar[0].length()` ise "Karadeniz" kelimesinin karakter sayısını (9) verir.
 * - `parcalar[parcalar.length - 1]` son eleman olan `parcalar[3]` ("Bilgisayar") değerini döndürür.
 * - `String.join(" ", parcalar)` dizinin elemanlarını aralarına boşluk koyarak tek bir metinde birleştirir.
 */
