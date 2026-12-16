/*
 * SORU TÜRÜ: Hata Bulma (Derleme / Çalışma Zamanı)
 * SORU: Aşağıdaki kodda bulunan 1 derleme hatasını ve 2 çalışma zamanı (Runtime) hatasını tespit edip düzeltiniz.
 */

class Soru3_NullPointerHata {
    public static void main(String[] args) {
        String[] sehirler = new String[3];
        sehirler[0] = "Ankara";
        sehirler[1] = "İzmir";

        System.out.println("Şehir sayısı: " + sehirler.length());

        for (int i = 0; i <= sehirler.length; i++) {
            if (sehirler[i].equals("Ankara")) {
                System.out.println("Başkent bulundu");
            }
        }
    }
}

/*
 * CEVAP VE AÇIKLAMA:
 * Kodda 3 hata vardır:
 *
 * 1) Derleme Hatası — `sehirler.length()`:
 *    Dizinin eleman sayısı parantezsiz `sehirler.length` ile alınır. (`length()` sadece String nesnesinin metodudur.)
 *    Düzeltme: `sehirler.length`
 *
 * 2) Çalışma Zamanı Hatası — `NullPointerException` (`sehirler[2].equals("Ankara")`):
 *    `sehirler[2]` atanmadığı için varsayılan değeri `null`'dır. `null` üzerinde `.equals()` çağrılınca program çöker.
 *    Düzeltme: `if (sehirler[i] != null && sehirler[i].equals("Ankara"))` veya `"Ankara".equals(sehirler[i])`
 *
 * 3) Çalışma Zamanı Hatası — `ArrayIndexOutOfBoundsException` (`i <= sehirler.length`):
 *    Döngü `i = 3` olduğunda geçersiz indeks olan `sehirler[3]`'e erişmeye çalışır.
 *    Düzeltme: `i < sehirler.length`
 */
