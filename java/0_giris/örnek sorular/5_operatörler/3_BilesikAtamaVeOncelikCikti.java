/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki programda bileşik atama operatörleri, operatör önceliği ve
 * üçlü (ternary) operatör kullanılmıştır. Ekran çıktısı ne olur?
 */
class BilesikAtamaVeOncelikCikti {
    public static void main(String[] args) {
        int puan = 20;
        puan += 10 * 2;
        puan /= 6;
        puan %= 4;

        String durum = (puan >= 2) ? "BAŞARILI" : "TEKRAR";
        System.out.println("Puan : " + puan);
        System.out.println("Durum: " + durum);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * Puan : 2
 * Durum: BAŞARILI
 *
 * Adım Adım Açıklama:
 * 1. puan = 20
 * 2. puan += 10 * 2 -> Önce 10 * 2 = 20 hesaplanır; puan = 20 + 20 = 40.
 * 3. puan /= 6 -> Tamsayı bölmesi: 40 / 6 = 6 (kalan 4 atılır). puan = 6.
 * 4. puan %= 4 -> 6'nın 4'e bölümünden kalan 2'dir. puan = 2.
 * 5. Ternary: (2 >= 2) true olduğu için durum = "BAŞARILI".
 */
