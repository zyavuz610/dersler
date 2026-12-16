import java.util.Arrays;

public class StringDiziTanimlama {
    public static void main(String[] args) {
        // 1. Yol: Boyutunu Belirleyerek Boş Dizi Açma
        // 3 elemanlı boş bir String dizisi açılır (Tüm elemanlar başlangıçta 'null'dır):
        String[] sehirler = new String[3];

        sehirler[0] = "Trabzon";
        sehirler[1] = "İstanbul";
        sehirler[2] = "Ankara";

        System.out.println("Şehirler: " + Arrays.toString(sehirler));

        // 2. Yol: Dizi Literali ile Doğrudan Değer Atama
        String[] gunler = { "Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma" };

        System.out.println("Günler  : " + Arrays.toString(gunler));
    }
}
