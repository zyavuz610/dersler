/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı çalıştırıldığında ekran çıktısı ne olur?
 * Pass-by-Value (Değer ile Çağırma) kuralını dikkate alarak adım adım açıklayınız.
 */
class PassByValueCikti {

    public static int islem(int a, int b) {
        a = a * 2;
        b = b + 5;
        System.out.println("Metot içi -> a: " + a + ", b: " + b);
        return a + b;
    }

    public static void main(String[] args) {
        int x = 4;
        int y = 6;
        int z = islem(x, y);

        System.out.println("Main içi  -> x: " + x + ", y: " + y + ", z: " + z);
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Metot içi -> a: 8, b: 11
 * Main içi  -> x: 4, y: 6, z: 19
 *
 * Açıklama:
 * 1. Java'da ilkel (primitive) tipler metotlara "Değer ile Çağırma" (Pass-by-Value)
 *    yöntemiyle aktarılır. Yani x ve y değişkenlerinin kendileri değil, o anki
 *    değerlerinin kopyaları (4 ve 6) parametre olarak a ve b'ye kopyalanır.
 * 2. islem metodu içinde a = 4 * 2 = 8 ve b = 6 + 5 = 11 olur.
 *    İlk println satırı "Metot içi -> a: 8, b: 11" yazar.
 * 3. Metot a + b = 8 + 11 = 19 değerini return eder ve bu değer main'deki z'ye atanır.
 * 4. Metot içindeki değişiklikler yalnızca kopyalar üzerinde yapıldığı için
 *    main metodundaki x (4) ve y (6) değerleri hiç değişmez.
 */
