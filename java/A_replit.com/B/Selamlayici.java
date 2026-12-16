public class Selamlayici {
    public static void main(String[] args) {
        // Kullanıcı komut satırından parametre verdi mi kontrolü:
        if (args.length < 2) {
            System.out.println("❌ Kullanım Hatası: Lütfen adınızı ve yaşınızı giriniz!");
            System.out.println("Örnek: java Selamlayici Ahmet 22");
            return;
        }

        String isim = args[0];
        int yas = Integer.parseInt(args[1]); // String'i int'e çevir

        System.out.println("Hoş geldin " + isim + ", gelecek yıl " + (yas + 1) + " yaşında olacaksın.");
    }
}
