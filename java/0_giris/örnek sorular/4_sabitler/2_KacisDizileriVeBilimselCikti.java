/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı kaçış dizileri (escape sequences), Unicode karakteri
 * ve bilimsel (E-notasyonu) literal içermektedir.
 * Program çalıştırıldığında ekran çıktısı tam olarak ne olur?
 */
class KacisDizileriVeBilimselCikti {
    public static void main(String[] args) {
        char harf = '\u0041';
        double kucuk = 1.5e-3;

        System.out.println("Ders: \"Java\"\n\tHarf: " + harf);
        System.out.println("Yol: C:\\proje\\Main.java");
        System.out.println("Değer: " + kucuk);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Ders: "Java"
 * 	Harf: A
 * Yol: C:\proje\Main.java
 * Değer: 0.0015
 *
 * Açıklama:
 * - \" : Çift tırnak karakterini metnin içinde yazdırır.
 * - \n : Yeni satıra geçer.
 * - \t : Bir sekme (tab) boşluğu bırakır.
 * - \u0041 : Unicode 0x0041 (onluk 65) kodu büyük 'A' harfine karşılık gelir.
 * - \\ : Tek bir ters bölü (\) karakteri yazdırır.
 * - 1.5e-3 : 1.5 * 10^(-3) = 0.0015 olarak hesaplanır.
 */
