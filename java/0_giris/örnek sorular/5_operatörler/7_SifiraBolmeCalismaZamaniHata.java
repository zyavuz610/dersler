/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodu derlenirken hata verir mi? Program çalıştırıldığında
 * ne olur? Oluşan hatanın adını ve nedenini açıklayınız.
 */
class SifiraBolmeCalismaZamaniHata {
    public static void main(String[] args) {
        int toplamPuan = 120;
        int ogrenciSayisi = 0;

        int ortalama = toplamPuan / ogrenciSayisi; // ÇALIŞMA ZAMANI HATASI
        System.out.println("Ortalama: " + ortalama);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Derleme Durumu:
 * - Kod sözdizimi olarak geçerlidir, DERLEME HATASI VERMEZ (başarıyla derlenir).
 *
 * Çalışma Zamanı Hatası (Runtime Exception):
 * - Program çalıştırıldığında 'toplamPuan / ogrenciSayisi' satırında tamsayı
 *   sıfıra bölünmeye çalışıldığı için program çöker ve şu istisnayı fırlatır:
 *   java.lang.ArithmeticException: / by zero
 *
 * Çözüm:
 * - Bölme işlemi yapmadan önce bölenin sıfır olup olmadığı kontrol edilmelidir:
 *   if (ogrenciSayisi != 0) {
 *       int ortalama = toplamPuan / ogrenciSayisi;
 *       System.out.println("Ortalama: " + ortalama);
 *   }
 */
