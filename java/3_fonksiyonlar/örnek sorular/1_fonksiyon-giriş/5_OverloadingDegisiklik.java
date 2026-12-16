/*
 * SORU TÜRÜ: Kod Değişikliği
 *
 * SORU:
 * Aşağıdaki kargo ücret hesaplama programında verilen değişiklik yapılırsa
 * program nasıl çalışır ve ekran çıktısı ne olur?
 *
 * DEĞİŞİKLİK SENARYOSU:
 * 1) 2 parametreli kargoUcreti(double sepetTutari, double desi) metodundaki
 *    'false' argümanı 'true' olarak değiştirilirse,
 * 2) main içindeki kargoUcreti(300.0) çağrısı kargoUcreti(500.0) yapılırsa
 * ekran çıktısı nasıl değişir?
 */
class OverloadingDegisiklik {

    public static double kargoUcreti(double sepetTutari, double desi, boolean hizliTeslimat) {
        double ucret = (sepetTutari >= 500.0) ? 0.0 : (30.0 + desi * 5.0);
        if (hizliTeslimat) {
            ucret += 40.0;
        }
        return ucret;
    }

    public static double kargoUcreti(double sepetTutari, double desi) {
        return kargoUcreti(sepetTutari, desi, false);
    }

    public static double kargoUcreti(double sepetTutari) {
        return kargoUcreti(sepetTutari, 1.0);
    }

    public static void main(String[] args) {
        System.out.println("Sipariş 1: " + kargoUcreti(300.0));
        System.out.println("Sipariş 2: " + kargoUcreti(400.0, 4.0));
        System.out.println("Sipariş 3: " + kargoUcreti(600.0, 2.0, true));
    }
}
/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Kodun Çıktısı:
 *   Sipariş 1: 35.0   (300 < 500 -> 30 + 1*5 = 35.0, hızlı=false)
 *   Sipariş 2: 50.0   (400 < 500 -> 30 + 4*5 = 50.0, hızlı=false)
 *   Sipariş 3: 40.0   (600 >= 500 -> 0.0 + 40.0 = 40.0)
 *
 * Değişiklik Sonrası Ekran Çıktısı:
 *   Sipariş 1: 40.0
 *   Sipariş 2: 90.0
 *   Sipariş 3: 40.0
 *
 * Açıklama:
 * - Tek parametreli kargoUcreti(500.0), 2 parametreli kargoUcreti(500.0, 1.0) metodunu
 *   çağırır. 2 parametreli metot artık varsayılan olarak hizliTeslimat = true gönderdiği
 *   için 500 >= 500 -> standart kargo 0.0 + 40.0 hızlı teslimat = 40.0 olur.
 * - Sipariş 2 (400.0, 4.0): 30 + 4*5 = 50.0 + 40.0 (yeni varsayılan hızlı teslimat) = 90.0.
 * - Sipariş 3 doğrudan 3 parametreli metodu çağırdığı için etkilenmez ve 40.0 kalır.
 */
