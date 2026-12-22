import java.io.File;
import java.io.IOException;

public class FileDemo {
    public static void main(String[] args) {
        // Dosya nesnesi oluşturulur (Henüz diskte oluşturulmadı! Sadece bir yol temsil eder):
        File dosya = new File("ogrenciler.txt");

        try {
            // 1. Dosya diskte var mı kontrolü:
            if (dosya.exists()) {
                System.out.println("Dosya zaten mevcut.");
            } else {
                // Diskte yeni ve boş bir dosya oluşturur:
                boolean olustuMu = dosya.createNewFile();
                if (olustuMu) {
                    System.out.println("Dosya başarıyla oluşturuldu: " + dosya.getName());
                }
            }

            // 2. Dosya Meta Verilerini Okuma:
            System.out.println("Dosya Adı        : " + dosya.getName());
            System.out.println("Tam Dosya Yolu   : " + dosya.getAbsolutePath());
            System.out.println("Dosya Boyutu     : " + dosya.length() + " Bayt");
            System.out.println("Okunabilir mi?   : " + dosya.canRead());
            System.out.println("Yazılabilir mi?  : " + dosya.canWrite());
            System.out.println("Bu bir klasör mü?: " + dosya.isDirectory());
        } catch (IOException e) {
            System.out.println("Dosya oluşturulurken hata oluştu: " + e.getMessage());
        }
    }
}