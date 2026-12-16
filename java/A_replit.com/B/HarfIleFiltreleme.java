public class HarfIleFiltreleme {
    public static void main(String[] args) {
        String[] sehirler = { "Ankara", "Antalya", "Trabzon", "Amasya", "Bursa" };

        System.out.println("'A' Harfi ile Başlayan Şehirler:");
        for (String sehir : sehirler) {
            if (sehir.startsWith("A")) {
                System.out.println("-> " + sehir);
            }
        }
    }
}
