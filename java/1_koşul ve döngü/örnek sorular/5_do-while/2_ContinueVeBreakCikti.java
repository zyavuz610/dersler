/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: `continue` ve `break` ifadelerini birlikte kullanan aşağıdaki `do-while`
 *       döngüsünün ekran çıktısı ne olur?
 */

class ContinueVeBreakCikti {
    public static void main(String[] args) {
        int i = 0;

        do {
            i++;
            if (i % 2 == 0) {
                continue;
            }
            if (i == 5) {
                System.out.println("Eşik bulundu!");
                break;
            }
            System.out.println("Tek sayı: " + i);
        } while (i < 6);

        System.out.println("Son i: " + i);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * Tek sayı: 1
 * Tek sayı: 3
 * Eşik bulundu!
 * Son i: 5
 *
 * Adım Adım Açıklama:
 * - Tur 1: `i` 1 olur -> çift değil, 5 değil -> `Tek sayı: 1` -> `1 < 6` (`true`)
 * - Tur 2: `i` 2 olur -> çift -> `continue;` çalışır, doğrudan `while (2 < 6)` (`true`) kontrolüne atlar.
 * - Tur 3: `i` 3 olur -> çift değil, 5 değil -> `Tek sayı: 3` -> `3 < 6` (`true`)
 * - Tur 4: `i` 4 olur -> çift -> `continue;` -> `while (4 < 6)` (`true`)
 * - Tur 5: `i` 5 olur -> çift değil, `i == 5` (`true`) -> `Eşik bulundu!` basılır ve
 *   `break;` döngüyü `while` koşuluna bakmadan anında kırar.
 * - Döngü sonrası `Son i: 5` yazdırılır.
 */
