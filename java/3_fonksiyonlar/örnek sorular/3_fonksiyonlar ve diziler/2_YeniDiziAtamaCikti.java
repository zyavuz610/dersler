/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki programda iki farklı metot dizi parametresi üzerinde işlem yapmaktadır.
 * Birincisi 'new' ile yeni dizi atamakta, ikincisi ise elemanı doğrudan güncellemektedir.
 * Programın ekran çıktısı nedir?
 */
class YeniDiziAtamaCikti {

    public static void yeniDiziAta(int[] dizi) {
        dizi = new int[] {100, 200, 300};
        dizi[0] = 999;
    }

    public static void elemaniGuncelle(int[] dizi) {
        dizi[1] = 77;
    }

    public static void main(String[] args) {
        int[] sayilar = {1, 2, 3};

        yeniDiziAta(sayilar);
        System.out.println("1. çağrı sonrası: " + sayilar[0] + " " + sayilar[1] + " " + sayilar[2]);

        elemaniGuncelle(sayilar);
        System.out.println("2. çağrı sonrası: " + sayilar[0] + " " + sayilar[1] + " " + sayilar[2]);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * 1. çağrı sonrası: 1 2 3
 * 2. çağrı sonrası: 1 77 3
 *
 * Açıklama:
 * 1. yeniDiziAta(sayilar) çağrıldığında metot içindeki yerel 'dizi' referansı,
 *    'new int[]{100, 200, 300}' satırıyla Heap'te bambaşka bir diziye bağlanır.
 *    Ardından yapılan 'dizi[0] = 999' bu yeni diziyi değiştirir; main'deki
 *    'sayilar' referansı hala eski {1, 2, 3} dizisini göstermektedir.
 * 2. elemaniGuncelle(sayilar) çağrısında ise referans koparılmadan doğrudan aynı
 *    dizi nesnesinin 1. indeksi 77 yapılır; bu nedenle main'deki dizi {1, 77, 3} olur.
 */
