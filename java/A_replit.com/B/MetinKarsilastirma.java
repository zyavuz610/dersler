public class MetinKarsilastirma {
    public static void main(String[] args) {
        String[] kullanicilar = { "admin", "moderator", "ogrenci" };
        String aranan = new String("admin");

        // ❌ BÜYÜK HATA: '==' bellek adreslerini karşılaştırır!
        // 'aranan' yeni bir nesne olduğu için dizi hücresindeki adresle eşleşmez ve FALSE döner!
        if (kullanicilar[0] == aranan) {
            System.out.println("== ile eşleşti.");
        } else {
            System.out.println("== ile EŞLEŞMEDİ! (Bellek adresleri farklı)");
        }

        // ✅ DOĞRU YOL: Metin içeriklerini harf harf kıyaslamak için daima .equals() kullanılır:
        if (kullanicilar[0].equals(aranan)) {
            System.out.println("Kullanıcı bulundu!");
        }

        // Büyük/küçük harf duyarsız arama için:
        if (kullanicilar[0].equalsIgnoreCase("ADMIN")) {
            System.out.println("Yönetici girişi onaylandı.");
        }
    }
}
