/*
 * SORU TÜRÜ: Mantık Hatası
 *
 * SORU:
 * Aşağıdaki program, iki farklı öğrencinin (Ahmet ve Ayşe) bilgilerini
 * ayrı ayrı ekrana yazdırmak amacıyla yazılmıştır. Kod derlenip hatasız
 * çalışmaktadır ancak beklenen çıktıyı vermemektedir.
 * Koddaki mantık hatası nedir ve nasıl düzeltilmelidir?
 */
class OgrenciKart {
    String ad;
    int numara;

    void yazdir() {
        System.out.println(numara + " - " + ad);
    }
}

class NesneReferansMantikHatasi {
    public static void main(String[] args) {
        OgrenciKart ogr1 = new OgrenciKart();
        ogr1.ad = "Ahmet";
        ogr1.numara = 101;

        OgrenciKart ogr2 = new OgrenciKart();
        ogr1.ad = "Ayşe";
        ogr1.numara = 102;

        ogr1.yazdir();
        ogr2.yazdir();
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 *
 * Mevcut Çıktı (Hatalı):
 * 102 - Ayşe
 * 0 - null
 *
 * Mantık Hatası:
 * - İkinci öğrenci için 'ogr2' nesnesi oluşturulmuş ancak atama yapılırken
 *   yanlışlıkla tekrar 'ogr1.ad' ve 'ogr1.numara' güncellenmiştir.
 * - Bu yüzden 'ogr1' nesnesinin eski bilgileri (101 - Ahmet) ezilmiş,
 *   'ogr2' nesnesinin alanları ise hiç atanmadığı için varsayılan değerlerde
 *   (int için 0, String için null) kalmıştır.
 *
 * Düzeltme:
 *   ogr2.ad = "Ayşe";
 *   ogr2.numara = 102;
 *
 * Düzeltme Sonrası Doğru Çıktı:
 * 101 - Ahmet
 * 102 - Ayşe
 */
