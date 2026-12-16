/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki programda split(), String.join(), isEmpty() ve isBlank()
 * metotları kullanılmıştır. Ekran çıktısı ne olur?
 */
class SplitJoinVeBoslukCikti {
    public static void main(String[] args) {
        String diller = "Java,Python,C++";
        String[] parcalar = diller.split(",");

        System.out.println("Adet: " + parcalar.length);
        System.out.println("Birleşik: " + String.join(" | ", parcalar));

        String bosluk = "   ";
        System.out.println("isEmpty: " + bosluk.isEmpty());
        System.out.println("isBlank: " + bosluk.isBlank());
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Adet: 3
 * Birleşik: Java | Python | C++
 * isEmpty: false
 * isBlank: true
 *
 * Açıklama:
 * - split(",") metni virgülden bölerek ["Java", "Python", "C++"] dizisini üretir (length = 3).
 * - String.join(" | ", parcalar) elemanların arasına " | " koyarak tek String yapar.
 * - bosluk = "   " içinde 3 adet boşluk karakteri olduğu için uzunluğu 3'tür:
 *   - isEmpty() yalnızca uzunluk 0 ise true döner -> false.
 *   - isBlank() (Java 11+) yalnızca boşluk karakterlerinden oluştuğu için true döner -> true.
 */
