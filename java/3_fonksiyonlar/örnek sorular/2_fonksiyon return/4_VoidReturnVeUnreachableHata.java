/*
 * SORU TÜRÜ: Hata Bulma (Derleme Hatası)
 *
 * SORU:
 * Aşağıdaki koddaki 2 farklı derleme hatasını bulunuz ve nedenlerini açıklayınız.
 */
class VoidReturnVeUnreachableHata {

    public static void bilgiYaz(String ad) {
        System.out.println("Kullanıcı: " + ad);
        return ad;
    }

    public static int ilkPozitif(int[] dizi) {
        for (int s : dizi) {
            if (s > 0) {
                return s;
            }
        }
    }

    public static void main(String[] args) {
        bilgiYaz("Deniz");
        int[] sayilar = {-3, -1, 5, 8};
        System.out.println(ilkPozitif(sayilar));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * 1. Hata (void metotta değer döndürme):
 *    bilgiYaz metodunun dönüş tipi 'void' olarak tanımlanmıştır. void metotlar
 *    geriye değer döndüremez; 'return ad;' satırı derleme hatası verir
 *    ("incompatible types: unexpected return value").
 *    Düzeltme: 'return ad;' satırı kaldırılmalı (veya sadece 'return;' yazılmalı) ya da
 *    dönüş tipi String yapılmalıdır.
 *
 * 2. Hata (Döngü sonrası eksik return - Missing return statement):
 *    ilkPozitif metodunda return yalnızca for döngüsünün içindeki if bloğundadır.
 *    Dizi boşsa veya içinde hiç pozitif sayı yoksa döngü biter ve metot geriye bir
 *    değer döndüremez. Derleyici bu ihtimali gördüğü için hata verir.
 *    Düzeltme: Döngüden sonra varsayılan dönüş olarak 'return -1;' eklenmelidir.
 */
