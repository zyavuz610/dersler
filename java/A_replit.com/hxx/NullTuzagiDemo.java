public class NullTuzagiDemo {
    public static void main(String[] args) {
        String[] ogrenciler = new String[3]; // [null, null, null]

        System.out.println(ogrenciler[0]); // Ekrana güvenle 'null' yazar

        // ❌ ÇÖKER: NullPointerException! null olan bir şeyin harfleri sayılamaz!
        // int harfSayisi = ogrenciler[0].length();

        // ✅ GÜVENLİ KOD YAKLAŞIMI:
        if (ogrenciler[0] != null) {
            System.out.println("Uzunluk: " + ogrenciler[0].length());
        } else {
            System.out.println("0. indeksteki öğrenci henüz atanmamış!");
        }
    }
}
