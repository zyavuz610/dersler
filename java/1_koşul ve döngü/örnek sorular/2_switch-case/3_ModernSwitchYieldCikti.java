/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Java 14+ modern `switch` ifadesi (arrow `->` ve `yield`) kullanan
 *       aşağıdaki programın ekran çıktısı ne olur?
 */

class ModernSwitchYieldCikti {
    public static void main(String[] args) {
        String ay = "Subat";
        int yil = 2024;

        int gunSayisi = switch (ay) {
            case "Ocak", "Mart", "Mayis", "Temmuz", "Agustos", "Ekim", "Aralik" -> 31;
            case "Nisan", "Haziran", "Eylul", "Kasim" -> 30;
            case "Subat" -> {
                System.out.println("Artık yıl kontrol ediliyor...");
                if ((yil % 4 == 0 && yil % 100 != 0) || (yil % 400 == 0)) {
                    yield 29;
                } else {
                    yield 28;
                }
            }
            default -> -1;
        };

        System.out.println(ay + " (" + yil + "): " + gunSayisi + " gün");
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Artık yıl kontrol ediliyor...
 * Subat (2024): 29 gün
 *
 * Açıklama:
 * 1. `ay = "Subat"` olduğu için `case "Subat" -> { ... }` bloğuna girilir.
 * 2. Önce `"Artık yıl kontrol ediliyor..."` yazdırılır.
 * 3. `2024 % 4 == 0 && 2024 % 100 != 0` koşulu `true` olduğundan `yield 29;` çalışır.
 * 4. `yield`, `return` gibi metodu bitirmez; yalnızca `switch` ifadesinden `29` değerini
 *    döndürür ve `gunSayisi` değişkenine atanmasını sağlar.
 * 5. Arrow (`->`) sözdiziminde fall-through olmadığı için `default` çalışmaz ve
 *    metodun devamındaki `println` satırı çalışır.
 */
