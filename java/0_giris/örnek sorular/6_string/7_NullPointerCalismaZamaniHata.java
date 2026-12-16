/*
 * SORU TÜRÜ: Hata Bulma (Çalışma Zamanı Hatası)
 *
 * SORU:
 * Aşağıdaki Java kodu derlenirken hata verir mi? Program çalıştırıldığında
 * hangi hatayı fırlatır ve bu hatayı güvenli bir şekilde önlemek için
 * karşılaştırma satırı nasıl yazılmalıdır?
 */
class NullPointerCalismaZamaniHata {
    public static void main(String[] args) {
        String kullanici = null;
        boolean yetkiliMi = kullanici.equals("admin"); // ÇALIŞMA ZAMANI HATASI

        System.out.println("Yetkili mi: " + yetkiliMi);
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Derleme Durumu:
 * - Kod hatasız derlenir.
 *
 * Çalışma Zamanı Hatası (Runtime Exception):
 * - 'kullanici' değişkeni 'null' değerine sahiptir (bellekte hiçbir String
 *   nesnesini göstermemektedir).
 * - null bir referans üzerinde '.equals()' metodu çağrıldığında program çöker:
 *   java.lang.NullPointerException
 *
 * Güvenli Çözüm (Sabit metni sola yazmak):
 *   boolean yetkiliMi = "admin".equals(kullanici); // Çökmez, false döner!
 *   // Alternatif: (kullanici != null) && kullanici.equals("admin")
 */
