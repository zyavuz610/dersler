import java.util.Scanner;
import java.util.Arrays;

public class AkilliRehberVeAramaMotoru {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Maksimum 50 kişilik telefon rehberi veritabanı:
        final int KAPASITE = 50;
        String[] isimler = new String[KAPASITE];
        String[] telefonlar = new String[KAPASITE];
        int kisiSayisi = 0;

        // Başlangıç için birkaç örnek kayıt ekleyelim:
        isimler[kisiSayisi] = "Ahmet Yılmaz";   telefonlar[kisiSayisi++] = "05321112233";
        isimler[kisiSayisi] = "Zeynep Kaya";    telefonlar[kisiSayisi++] = "05442223344";
        isimler[kisiSayisi] = "Canan Demir";    telefonlar[kisiSayisi++] = "05553334455";
        isimler[kisiSayisi] = "Burak Çelik";    telefonlar[kisiSayisi++] = "05054445566";

        int secim;

        do {
            System.out.println("\n==========================================");
            System.out.println("      KTÜ AKILLI TELEFON REHBERİ          ");
            System.out.println("==========================================");
            System.out.println("1 - Tüm Rehberi Listele");
            System.out.println("2 - İsim ile Kişi Ara (İçerik Arama)");
            System.out.println("3 - Hızlı Kişi Ekle (Ad Soyad,Telefon)");
            System.out.println("4 - Baş Harfe Göre Filtrele");
            System.out.println("0 - Çıkış Yap");
            System.out.print("Lütfen bir işlem seçiniz (0-4): ");
            secim = scanner.nextInt();
            scanner.nextLine(); // Boşluk karakterini temizle (Buffer flush)

            switch (secim) {
                case 1:
                    System.out.println("\n--- KAYITLI KİŞİ LİSTESİ (" + kisiSayisi + " Kişi) ---");
                    for (int i = 0; i < kisiSayisi; i++) {
                        System.out.printf("%d) %-20s : %s\n", (i + 1), isimler[i], telefonlar[i]);
                    }
                    break;

                case 2:
                    System.out.print("\nAranacak kişinin adını veya bir kısmını giriniz: ");
                    String aranan = scanner.nextLine().trim().toLowerCase();
                    boolean bulundu = false;

                    for (int i = 0; i < kisiSayisi; i++) {
                        // Küçük harfe çevirerek duyarsız içerik kontrolü:
                        if (isimler[i].toLowerCase().contains(aranan)) {
                            System.out.println("-> Eşleşen Kayıt: " + isimler[i] + " (" + telefonlar[i] + ")");
                            bulundu = true;
                        }
                    }
                    if (!bulundu) {
                        System.out.println("❌ Aradığınız kriterde hiçbir kişi bulunamadı.");
                    }
                    break;

                case 3:
                    if (kisiSayisi >= KAPASITE) {
                        System.out.println("❌ Rehber hafızası dolu! Yeni kayıt eklenemez.");
                        break;
                    }

                    System.out.print("\nKişi Bilgisini 'Ad Soyad,Telefon' formatında giriniz: ");
                    String hamGirdi = scanner.nextLine();

                    // split() ile virgülü baz alarak parçalayalım:
                    String[] parcalar = hamGirdi.split(",");

                    if (parcalar.length == 2 && !parcalar[0].trim().isEmpty() && !parcalar[1].trim().isEmpty()) {
                        isimler[kisiSayisi] = parcalar[0].trim();
                        telefonlar[kisiSayisi] = parcalar[1].trim();
                        kisiSayisi++;
                        System.out.println("✅ Kişi başarıyla eklendi: " + parcalar[0].trim());
                    } else {
                        System.out.println("❌ Geçersiz format! Lütfen araya virgül koyarak giriniz.");
                    }
                    break;

                case 4:
                    System.out.print("\nFiltrelemek istediğiniz baş harfi giriniz: ");
                    String harf = scanner.nextLine().trim().toUpperCase();

                    System.out.println("\n'" + harf + "' Harfi ile Başlayan Kişiler:");
                    int sayac = 0;
                    for (int i = 0; i < kisiSayisi; i++) {
                        if (isimler[i].toUpperCase().startsWith(harf)) {
                            System.out.println("-> " + isimler[i] + " - " + telefonlar[i]);
                            sayac++;
                        }
                    }
                    if (sayac == 0) {
                        System.out.println("Bu harfle başlayan kayıt bulunamadı.");
                    }
                    break;

                case 0:
                    System.out.println("-> Rehberden güvenle çıkıldı. İyi günler dileriz!");
                    break;

                default:
                    System.out.println("❌ Geçersiz işlem seçimi!");
                    break;
            }

        } while (secim != 0);

        scanner.close();
    }
}
