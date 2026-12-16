/*
 * SORU TÜRÜ: Ekran Çıktısı
 *
 * SORU:
 * Aşağıdaki Java programı String Pool (Sabit Havuzu), 'new String()' ve
 * '==' ile '.equals()' farkını test etmektedir.
 * Program çalıştırıldığında ekran çıktısı ne olur?
 */
class PoolVeEqualsCikti {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println("1: " + (s1 == s2));
        System.out.println("2: " + (s1 == s3));
        System.out.println("3: " + s1.equals(s3));
        System.out.println("4: " + s1.equalsIgnoreCase("JAVA"));
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Ekran Çıktısı:
 * 1: true
 * 2: false
 * 3: true
 * 4: true
 *
 * Açıklama:
 * 1. s1 ve s2 çift tırnakla tanımlandığı için ikisi de String Pool'daki aynı
 *    nesne adresini gösterir -> s1 == s2 sonucu true.
 * 2. s3 'new' ile oluşturulduğu için Heap bellekte ayrı bir nesne açılır.
 *    '==' adres karşılaştırdığı için s1 == s3 sonucu false olur.
 * 3. '.equals()' bellek adresine değil karakter içeriğine bakar -> true.
 * 4. '.equalsIgnoreCase()' büyük/küçük harf farkını yok sayar -> true.
 */
