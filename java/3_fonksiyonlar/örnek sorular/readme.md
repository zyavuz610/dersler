# 3. Modül: Fonksiyonlar — Sınav İçin Örnek Sorular İndeksi

Bu dizin, `3_fonksiyonlar` modülündeki konu anlatımları, alıştırmalar ve ödevlerden yararlanılarak sınav sorusu hazırlamak amacıyla oluşturulmuş küçük ve odaklanmış `.java` dosyalarını içerir.

Her dosya üstte **soru metnini**, altta ise **detaylı cevap ve açıklamasını** içerir. Dosyalar rakamla başladığı için sınıf tanımları paket-özel (`class ...`) yapılmıştır; derleme hatası soruları dışındaki tüm dosyalar doğrudan `java DosyaAdi.java` komutuyla çalıştırılabilir.

---

## 1. `1_fonksiyon-giriş` (7 Soru)

| # | Dosya Adı | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | `1_PassByValueCikti.java` | Ekran Çıktısı | Değer ile Çağırma (Pass-by-Value) ve çağrı izleme |
| 2 | `2_MethodOverloadingCikti.java` | Ekran Çıktısı | Metot Aşırı Yükleme ile varsayılan parametre simülasyonu |
| 3 | `3_StaticEksikligiHata.java` | Hata Bulma (Derleme) | `static` olmayan metodu `main` içinden çağırma |
| 4 | `4_IcIceMetotVeUnreachableHata.java` | Hata Bulma (Derleme) | Metot içinde metot tanımlama ve `return` sonrası erişilemeyen kod |
| 5 | `5_OverloadingDegisiklik.java` | Kod Değişikliği | Overloading yönlendirme zincirinde varsayılan değer değişikliği |
| 6 | `6_AsalMiMantikHatasi.java` | Mantık Hatası | Döngü içinde erken `else return true` ve `sayi <= 1` eksikliği |
| 7 | `7_PassByValueDegisiklik.java` | Kod Değişikliği | `void` yerine dönüş değerini değişkene geri atama |

---

## 2. `2_fonksiyon return` (7 Soru)

| # | Dosya Adı | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | `1_ErkenReturnCikti.java` | Ekran Çıktısı | Çoklu `return` ifadeleri ve erken çıkış akış izleme |
| 2 | `2_ZincirlemeCagriCikti.java` | Ekran Çıktısı | İç içe metot çağrısı ve `void` metotta `return;` kullanımı |
| 3 | `3_EksikReturnVeTipHata.java` | Hata Bulma (Derleme) | Eksik `return` (missing return statement) ve tip uyuşmazlığı |
| 4 | `4_VoidReturnVeUnreachableHata.java` | Hata Bulma (Derleme) | `void` metotta değer döndürme ve döngü sonrası eksik `return` |
| 5 | `5_GuardClauseDegisiklik.java` | Kod Değişikliği | Döngü içinde `return` yerine `break` kullanımının farkı |
| 6 | `6_VergiDilimiMantikHatasi.java` | Mantık Hatası | `else-if` koşul sırası hatası nedeniyle üst dallara ulaşamama |
| 7 | `7_DiziCokluDonusDegisiklik.java` | Kod Değişikliği | `int[]` ile çoklu değer döndürmede indeks sözleşmesi |

---

## 3. `3_fonksiyonlar ve diziler` (7 Soru)

| # | Dosya Adı | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | `1_ReferansVeIlkelCikti.java` | Ekran Çıktısı | Dizi referansı (Heap) ile ilkel tip (Stack) aktarımı farkı |
| 2 | `2_YeniDiziAtamaCikti.java` | Ekran Çıktısı | Metot içinde `new` ile yeni dizi atama vs eleman güncelleme |
| 3 | `3_VarargsVeCagriHata.java` | Hata Bulma (Derleme) | Varargs parametre sırası ve dizi çağrısında `[]` kullanımı |
| 4 | `4_NullVeSinirAsimiHata.java` | Hata Bulma (Çalışma Zamanı) | `ArrayIndexOutOfBoundsException` ve `NullPointerException` |
| 5 | `5_YerindeVsYeniDiziDegisiklik.java` | Kod Değişikliği | Yerinde değiştiren (*in-place*) vs yeni dizi üreten metot |
| 6 | `6_TersCevirMantikHatasi.java` | Mantık Hatası | Diziyi tam uzunluk boyunca takas ederek eski haline döndürme |
| 7 | `7_MatrisKosegenDegisiklik.java` | Kod Değişikliği | 2B matriste ana köşegen yerine yedek köşegen toplamı |

---

## 4. `4_rekürsif fonksiyonlar` (7 Soru)

| # | Dosya Adı | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | `1_DalisVeCikisCikti.java` | Ekran Çıktısı | İleri sarma (winding) ve geri sarma (unwinding) çıktısı |
| 2 | `2_EbobVeBasamakCikti.java` | Ekran Çıktısı | Öklid EBOB ve rekürsif basamak toplamı adım izleme |
| 3 | `3_StackOverflowHata.java` | Hata Bulma (Çalışma Zamanı) | Taban durumunu atlayan adım (`n - 2`) ve `StackOverflowError` |
| 4 | `4_ParametreKucultmemeHata.java` | Hata Bulma (Çalışma Zamanı) | `n--` post-decrement tuzağı ile sonsuz özyineleme |
| 5 | `5_YazdirmaSirasiDegisiklik.java` | Kod Değişikliği | Yazdırma satırının çağrı öncesi/sonrası konum değişikliği |
| 6 | `6_TabanDurumuMantikHatasi.java` | Mantık Hatası | Çarpma tabanlı rekürsiyonda taban durumunun `0` döndürmesi |
| 7 | `7_StringTersCevirDegisiklik.java` | Kod Değişikliği | String birleştirme sırasının ters çevirme sonucuna etkisi |

---

**Toplam:** 4 alt dizin, 28 `.java` soru dosyası.
