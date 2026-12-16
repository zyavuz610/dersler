/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki nesne yönelimli (OOP) Java programı çalıştırıldığında
 * ekran çıktısı ne olur?
 */
class KitapOrnek {
    String baslik;
    int sayfaSayisi;

    void bilgiYazdir() {
        System.out.println("Kitap: " + baslik + " (" + sayfaSayisi + " sayfa)");
    }
}

class SinifVeNesneCikti {
    public static void main(String[] args) {
        KitapOrnek k1 = new KitapOrnek();
        k1.baslik = "Java 101";
        k1.sayfaSayisi = 250;

        KitapOrnek k2 = new KitapOrnek();
        k2.baslik = "Algoritmalar";
        k2.sayfaSayisi = 320;

        k1.bilgiYazdir();
        k2.bilgiYazdir();
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Kitap: Java 101 (250 sayfa)
 * Kitap: Algoritmalar (320 sayfa)
 *
 * Açıklama:
 * - KitapOrnek sınıfı bir şablon (kalıp) olarak tanımlanmıştır.
 * - 'new KitapOrnek()' ifadesiyle bellekte birbirinden bağımsız iki nesne
 *   (k1 ve k2) oluşturulur.
 * - Her nesnenin kendi 'baslik' ve 'sayfaSayisi' alanları vardır.
 * - k1.bilgiYazdir() ve k2.bilgiYazdir() çağrıldığında her nesne kendi
 *   alan değerlerini ekrana basar.
 */
