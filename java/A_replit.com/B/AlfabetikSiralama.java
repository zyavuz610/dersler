import java.util.Arrays;

public class AlfabetikSiralama {
    public static void main(String[] args) {
        String[] ogrenciler = { "Zeynep", "Ahmet", "Can", "Burak", "Ayşe" };

        Arrays.sort(ogrenciler);

        System.out.println("Alfabetik Sıralı Liste: " + Arrays.toString(ogrenciler));
        // Çıktı: [Ahmet, Ayşe, Burak, Can, Zeynep]
    }
}
