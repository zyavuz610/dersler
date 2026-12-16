/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı derlenip çalıştırıldığında ekrana (konsola)
 * tam olarak ne yazar? Satır sonlarına ve boşluklara dikkat ediniz.
 */
class PrintVePrintlnCikti {
    public static void main(String[] args) {
        System.out.println("Java Dersine");
        System.out.print("Hoş ");
        System.out.print("Geldiniz!");
        // System.out.println("Bu satır yazdırılmaz");
        System.out.println();
        /*
         * System.out.println("Yorum bloğu içindeki kod");
         */
        System.out.println("Başarılar.");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Java Dersine
 * Hoş Geldiniz!
 * Başarılar.
 *
 * Açıklama:
 * 1. System.out.println("Java Dersine") metni yazar ve imleci bir alt satıra indirir.
 * 2. System.out.print("Hoş ") metni yazar ama alt satıra geçmez.
 * 3. System.out.print("Geldiniz!") aynı satırda hemen yanına eklenir -> "Hoş Geldiniz!".
 * 4. "//" ile başlayan tek satırlı yorum ve "/* ... * /" arasındaki çok satırlı
 *    yorum bloğu derleyici tarafından yok sayılır, çalıştırılmaz.
 * 5. Boş System.out.println() komutu imleci bir alt satıra geçirir.
 * 6. Son olarak "Başarılar." yeni satıra yazdırılır.
 */
