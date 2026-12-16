/*
 * SORU TÜRÜ: Ekran Çıktısı
 * SORU: Aşağıdaki Java programının ekran çıktısı nedir? Stack-Heap bellek mantığına göre açıklayınız.
 */

class Soru2_ReferansKopyalamaCikti {
    public static void main(String[] args) {
        int[] a = {10, 20, 30};
        int[] b = a;
        int[] c = a.clone();

        b[0] = 99;
        c[1] = 77;

        System.out.println("a[0] = " + a[0] + ", a[1] = " + a[1]);
        System.out.println("b[0] = " + b[0] + ", c[1] = " + c[1]);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Ekran Çıktısı:
 * a[0] = 99, a[1] = 20
 * b[0] = 99, c[1] = 77
 *
 * Açıklama:
 * - `int[] b = a;` satırı yeni bir dizi oluşturmaz; `b` de Heap bellekteki `a` dizisinin aynı adresini işaret eder.
 *   Bu nedenle `b[0] = 99;` değişikliği `a[0]` değerini de 99 yapar.
 * - `int[] c = a.clone();` satırı ise Heap bellekte tamamen bağımsız yeni bir kopya oluşturur.
 *   Bu nedenle `c[1] = 77;` değişikliği `a[1]` değerini etkilemez (`a[1]` 20 olarak kalır).
 */
