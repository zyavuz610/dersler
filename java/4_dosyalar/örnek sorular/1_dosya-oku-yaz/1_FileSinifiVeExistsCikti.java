/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Çalışma dizininde "test_notlar.txt" adında bir dosya başlangıçta YOKTUR.
 * Aşağıdaki Java programı çalıştırıldığında ekran çıktısı ne olur?
 * Her satırın neden o sonucu ürettiğini açıklayınız.
 */
import java.io.File;
import java.io.IOException;

class FileSinifiVeExistsCikti {

    public static void main(String[] args) {
        File dosya; 
        dosya = new File("test_notlar.txt");
        System.out.println("1. Var mı? : " + dosya.exists());

        
        try {
            boolean ilk = dosya.createNewFile();
            boolean ikinci = dosya.createNewFile();

            System.out.println("2. İlk oluşturma : " + ilk);
            System.out.println("3. İkinci oluşturma : " + ikinci);
            System.out.println("4. Var mı? : " + dosya.exists());
            System.out.println("5. Klasör mü? : " + dosya.isDirectory());
            System.out.println("6. Boyut (Bayt) : " + dosya.length());
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
        } finally {
            dosya.delete(); // Test dosyasını temizle
        }
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * 1. Var mı? : false
 * 2. İlk oluşturma : true
 * 3. İkinci oluşturma : false
 * 4. Var mı? : true
 * 5. Klasör mü? : false
 * 6. Boyut (Bayt) : 0
 *
 * Açıklama:
 * 1. "new File(\"test_notlar.txt\")" çağrısı diskte fiziksel bir dosya OLUŞTURMAZ;
 *    yalnızca o dosya yolunu temsil eden bir Java nesnesi oluşturur. Bu yüzden
 *    ilk exists() çağrısı false döner.
 * 2. İlk createNewFile() çağrısı dosya diskte olmadığı için boş bir dosya oluşturur
 *    ve true döner.
 * 3. İkinci createNewFile() çağrısında dosya artık mevcut olduğu için yeni dosya
 *    oluşturulmaz ve false döner.
 * 4. Dosya oluşturulduktan sonra exists() true, bir klasör olmadığı için
 *    isDirectory() false ve içi boş olduğu için length() 0 döner.
 */
