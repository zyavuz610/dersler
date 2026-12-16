public class SplitRegexTuzagi {
    public static void main(String[] args) {
        String dosya = "proje.rapor.pdf";

        // ❌ HATA: Noktaya göre bölmez, boş dizi üretir veya tüm harfleri siler!
        // String[] parcalar = dosya.split(".");

        // ✅ DOĞRU YOL: Regex kaçış karakteri (çift ters bölü) kullanılmalıdır:
        String[] parcalar = dosya.split("\\.");
        System.out.println("Uzantı: " + parcalar[parcalar.length - 1]); // pdf
    }
}
