/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki rekürsif metot 1 ile n arasındaki sayıları ekrana yazdırmaktadır.
 * Verilen satır değişikliği yapıldığında ekran çıktısı nasıl değişir?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * yazdir metodundaki 'System.out.print(n + " ");' satırı ile
 * 'yazdir(n - 1);' satırının yerleri değiştirilirse ekran çıktısı ne olur?
 */
class YazdirmaSirasiDegisiklik {

    public static void yazdir(int n) {
        if (n == 0) {
            return;
        }
        System.out.print(n + " ");
        yazdir(n - 1);
    }

    public static void main(String[] args) {
        yazdir(5);
        System.out.println();
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Kodun Çıktısı (Azalan Sıra):
 *   5 4 3 2 1 
 *   (Ekrana yazdırma işlemi rekürsif çağrıdan ÖNCE yapıldığı için dalış esnasında
 *    büyükten küçüğe yazdırılır.)
 *
 * Değişiklik Sonrası Ekran Çıktısı (Artan Sıra):
 *   1 2 3 4 5 
 *
 * Açıklama:
 * 'yazdir(n - 1);' önce yazılıp 'System.out.print(n + " ");' sonraya alındığında,
 * metot önce taban durumuna (n == 0) kadar dalar ve ekrana hiçbir şey basmaz.
 * Taban durumundan geri dönerken (unwinding / çıkış aşamasında) Stack çerçeveleri
 * sondan başa çözülür: önce n=1, sonra n=2, ..., en son n=5 yazdırılır.
 */
