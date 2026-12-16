/*
 * SORU TÜRÜ: Mantık Hatası
 * SORU: Aşağıdaki `medyanBul` metodu bir dizinin ortanca değerini (medyanını) hesaplamak istemektedir.
 *       `{10, 40, 20, 35}` dizisi için doğru medyan (20 + 35) / 2.0 = 27.5 olmalıdır ancak kod 30.0 döndürüyor.
 *       Metottaki 2 kritik mantık hatasını (ve ek olarak orijinal diziyi korumak için gereken önlemi) belirtiniz.
 */

class Soru5_MedyanSiralamaVeBolmeMantik {
    public static double medyanBul(int[] dizi) {
        int n = dizi.length;
        if (n % 2 != 0) {
            return dizi[n / 2];
        } else {
            return (dizi[(n / 2) - 1] + dizi[n / 2]) / 2;
        }
    }

    public static void main(String[] args) {
        int[] veriler = {10, 40, 20, 35};
        System.out.println("Medyan: " + medyanBul(veriler));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Mevcut Çıktı: Medyan: 30.0 (YANLIŞ — (40 + 20) / 2 = 30.0)
 *
 * Mantık Hataları:
 * 1) Dizi Sıralanmamış:
 *    Medyan hesaplanmadan önce dizi mutlaka küçükten büyüğe sıralanmalıdır ({10, 20, 35, 40}).
 *    Ayrıca orijinal dizinin sırasını bozmamak (side effect önlemek) için kopyası sıralanmalıdır:
 *    `int[] sirali = dizi.clone(); Arrays.sort(sirali);`
 *
 * 2) Tamsayı Bölmesi:
 *    `(sirali[(n / 2) - 1] + sirali[n / 2]) / 2` ifadesinde her iki taraf da `int` olduğu için
 *    (20 + 35) / 2 = 55 / 2 = 27 -> `27.0` döner (küsurat `.5` kaybolur).
 *    Düzeltme: `/ 2.0` ile bölünmelidir -> `27.5`
 */
