/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program bir Windows dosya yolunu tam olarak
 * "C:\temp\notlar.txt" şeklinde ekrana yazdırmak için yazılmıştır.
 * Kod derlenip hatasız çalışmakta ancak çıktı bozuk görünmektedir.
 * Bu mantık hatasının sebebi nedir ve nasıl düzeltilmelidir?
 */
class KacisKarakteriDosyaYoluMantikHatasi {
    public static void main(String[] args) {
        String dosyaYolu = "C:\temp\notlar.txt";
        System.out.println(dosyaYolu);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Çıktı (Hatalı):
 * C:	emp
 * otlar.txt
 *
 * Mantık Hatası:
 * - String içinde tek ters bölü (\) kaçış dizisi başlatır.
 * - '\t' ifadesi sekme (tab) karakteri olarak yorumlandığı için "\temp" kısmı
 *   [TAB]emp şeklinde basılır.
 * - '\n' ifadesi yeni satır (newline) olarak yorumlandığı için "\notlar.txt"
 *   kısmı alt satıra geçip "otlar.txt" şeklinde basılır.
 *
 * Düzeltme (Her ters bölü için '\\' kullanmak):
 *   String dosyaYolu = "C:\\temp\\notlar.txt";
 *
 * Düzeltme Sonrası Doğru Çıktı:
 * C:\temp\notlar.txt
 */
