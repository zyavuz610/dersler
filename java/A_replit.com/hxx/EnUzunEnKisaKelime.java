public class EnUzunEnKisaKelime {
    public static void main(String[] args) {
        String[] kelimeler = { "Java", "Mühendislik", "Algoritma", "Kod", "Veri" };

        String enUzun = kelimeler[0];
        String enKisa = kelimeler[0];

        for (int i = 1; i < kelimeler.length; i++) {
            if (kelimeler[i].length() > enUzun.length()) {
                enUzun = kelimeler[i];
            }
            if (kelimeler[i].length() < enKisa.length()) {
                enKisa = kelimeler[i];
            }
        }

        System.out.println("En Uzun Kelime : " + enUzun + " (" + enUzun.length() + " harf)");
        System.out.println("En Kısa Kelime : " + enKisa + " (" + enKisa.length() + " harf)");
    }
}
