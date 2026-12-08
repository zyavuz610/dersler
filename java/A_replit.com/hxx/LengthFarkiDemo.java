public class LengthFarkiDemo {
    public static void main(String[] args) {
        String[] kelimeler = { "Elma", "Portakal" };

        int elemanSayisi = kelimeler.length;       // 2 (Parantezsiz!)
        int ilkKelimeHarf = kelimeler[0].length(); // 4 (Parantezli!)

        System.out.println("Dizideki eleman sayısı : " + elemanSayisi);
        System.out.println("İlk kelimenin harf sayısı: " + ilkKelimeHarf);
    }
}
