public class KlasikForDolasma {
    public static void main(String[] args) {
        String[] diller = { "Java", "Python", "C++", "JavaScript" };

        for (int i = 0; i < diller.length; i++) {
            // diller[i] bir String olduğu için doğrudan String metotları kullanılabilir:
            System.out.println((i + 1) + ". Dil: " + diller[i].toUpperCase() + " (Harf Sayısı: " + diller[i].length() + ")");
        }
    }
}
