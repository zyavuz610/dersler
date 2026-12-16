/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki programda metoda hem bir dizi hem de bir ilkel tamsayı gönderilmektedir.
 * Program çalıştırıldığında ekran çıktısı ne olur? Nedenini açıklayınız.
 */
class ReferansVeIlkelCikti {

    public static void gizemliIslem(int[] d, int x) {
        d[0] = d[0] + 10;
        d[1] = d[1] * 2;
        x = x + 10;
        System.out.println("Metot içi -> d[0]=" + d[0] + ", d[1]=" + d[1] + ", x=" + x);
    }

    public static void main(String[] args) {
        int[] sayilar = {5, 20};
        int deger = 50;

        gizemliIslem(sayilar, deger);

        System.out.println("Main içi  -> sayilar[0]=" + sayilar[0]
                + ", sayilar[1]=" + sayilar[1] + ", deger=" + deger);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Metot içi -> d[0]=15, d[1]=40, x=60
 * Main içi  -> sayilar[0]=15, sayilar[1]=40, deger=50
 *
 * Açıklama:
 * 1. Java'da diziler Heap bellekte tutulan nesnelerdir. sayilar dizisi metoda
 *    gönderildiğinde dizinin bellekteki referans adresi kopyalanır; yani metottaki
 *    'd' ile main'deki 'sayilar' aynı bellek alanını gösterir.
 * 2. Bu yüzden d[0] ve d[1] üzerinde yapılan değişiklikler main'deki sayilar dizisini
 *    kalıcı olarak değiştirir (sayilar[0]=15, sayilar[1]=40).
 * 3. 'deger' ise ilkel (int) bir değişkendir. Metoda yalnızca 50 değerinin kopyası
 *    gider; x'in 60 olması main'deki 'deger' değişkenini (50) etkilemez.
 */
