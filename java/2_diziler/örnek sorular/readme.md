# 2_diziler — Örnek Sınav Soruları İndeksi

Bu dizin, **2_diziler** modülündeki konu anlatımları, alıştırmalar ve ödevlerden derlenmiş, doğrudan sınav sorusu hazırlamaya uygun küçük ve odaklanmış `.java` örneklerini içerir.

Her alt dizinde dört temel soru türü yer almaktadır:
- **Ekran Çıktısı:** Kodun adım adım izlenmesi ve çıktısının bulunması.
- **Kod Değişikliği:** Belirli bir satır/koşul değiştirildiğinde davranışın ve çıktının analizi.
- **Hata Bulma (Derleme / Çalışma Zamanı):** Sözdizimi veya çalışma zamanı istisnalarının tespiti.
- **Mantık Hatası:** Derlenip çalışan ancak yanlış sonuç üreten algoritmaların analizi.

> **Not:** Dosya adları rakamla başladığı için sınıflar paket-özel (`class ...`) tanımlanmıştır; derleme hatası içermeyen tüm sorular doğrudan `java DosyaAdi.java` komutuyla çalıştırılabilir.

---

## 1. `1_dizi giriş` (8 Soru)

| # | Dosya | Soru Türü | Odak Konu |
| :---: | :--- | :--- | :--- |
| 1 | [1_VarsayilanDegerCikti.java](./1_dizi%20giri%C5%9F/1_VarsayilanDegerCikti.java) | Ekran Çıktısı | `int[]` ve `boolean[]` varsayılan değerleri, döngüyle güncelleme |
| 2 | [2_ReferansKopyalamaCikti.java](./1_dizi%20giri%C5%9F/2_ReferansKopyalamaCikti.java) | Ekran Çıktısı | Stack-Heap bellek modeli, referans ataması (`=`) vs `clone()` |
| 3 | [3_ForEachGuncellemeDegisiklik.java](./1_dizi%20giri%C5%9F/3_ForEachGuncellemeDegisiklik.java) | Kod Değişikliği | `for-each` ile salt okunur gezinme vs klasik `for` ile güncelleme |
| 4 | [4_TersGezinmeDegisiklik.java](./1_dizi%20giri%C5%9F/4_TersGezinmeDegisiklik.java) | Kod Değişikliği | Sondan başa gezinme, döngü sınırı ve `ArrayIndexOutOfBoundsException` |
| 5 | [5_SinirAsimiVeLengthHata.java](./1_dizi%20giri%C5%9F/5_SinirAsimiVeLengthHata.java) | Hata Bulma (Derleme / Çalışma Zamanı) | `length()`, negatif dizi boyutu (`NegativeArraySizeException`), `<=` sınır aşımı |
| 6 | [6_OrtalamaTamSayiBolmeMantik.java](./1_dizi%20giri%C5%9F/6_OrtalamaTamSayiBolmeMantik.java) | Mantık Hatası | Ortalama hesabında tamsayı bölmesi ve sınır koşulu (`>` vs `>=`) |
| 7 | [7_EnBuyukSifirBaslangicMantik.java](./1_dizi%20giri%C5%9F/7_EnBuyukSifirBaslangicMantik.java) | Mantık Hatası | Negatif sayılarda `enBuyuk = 0` başlatma tuzağı |
| 8 | [8_SagaKaydirmaDegisiklik.java](./1_dizi%20giri%C5%9F/8_SagaKaydirmaDegisiklik.java) | Kod Değişikliği | Diziyi 1 adım sağa döndürmede döngü yönü değişikliği |

---

## 2. `2_string dizi` (7 Soru)

| # | Dosya | Soru Türü | Odak Konu |
| :---: | :--- | :--- | :--- |
| 1 | [1_SplitVeJoinCikti.java](./2_string%20dizi/1_SplitVeJoinCikti.java) | Ekran Çıktısı | `split("-")`, `dizi.length` vs `dizi[0].length()`, `String.join()` |
| 2 | [2_StringEsitlikVeAramaCikti.java](./2_string%20dizi/2_StringEsitlikVeAramaCikti.java) | Ekran Çıktısı | `==` vs `.equals()` vs `.equalsIgnoreCase()` karşılaştırması |
| 3 | [3_NullPointerHata.java](./2_string%20dizi/3_NullPointerHata.java) | Hata Bulma (Derleme / Çalışma Zamanı) | `sehirler.length()`, atanmamış `null` elemanda `NullPointerException`, sınır aşımı |
| 4 | [4_SplitNoktaRegexMantik.java](./2_string%20dizi/4_SplitNoktaRegexMantik.java) | Mantık Hatası | `split(".")` regex tuzağı ve `split("\\.")` çözümü |
| 5 | [5_HarfFiltrelemeDegisiklik.java](./2_string%20dizi/5_HarfFiltrelemeDegisiklik.java) | Kod Değişikliği | `startsWith("A")` büyük/küçük harf duyarlılığı ve `toUpperCase()` |
| 6 | [6_EnUzunKelimeDegisiklik.java](./2_string%20dizi/6_EnUzunKelimeDegisiklik.java) | Kod Değişikliği | Eşit uzunluklu kelimelerde `>` vs `>=` seçimi |
| 7 | [7_PalindromKontrolMantik.java](./2_string%20dizi/7_PalindromKontrolMantik.java) | Mantık Hatası | Palindrom kontrolünde `ters` değişkeninin dış döngüde sıfırlanmaması |

---

## 3. `3_2D diziler` (7 Soru)

| # | Dosya | Soru Türü | Odak Konu |
| :---: | :--- | :--- | :--- |
| 1 | [1_MatrisDesenCikti.java](./3_2D%20diziler/1_MatrisDesenCikti.java) | Ekran Çıktısı | 3x3 matriste `i == j`, `i > j`, `i < j` desen oluşturma |
| 2 | [2_KosegenToplamlariCikti.java](./3_2D%20diziler/2_KosegenToplamlariCikti.java) | Ekran Çıktısı | Kare matriste asıl (`[i][i]`) ve ters (`[i][n - 1 - i]`) köşegen toplamları |
| 3 | [3_JaggedArrayNullHata.java](./3_2D%20diziler/3_JaggedArrayNullHata.java) | Hata Bulma (Çalışma Zamanı) | Düzensiz dizide ilklendirilmemiş satır (`NullPointerException`) ve `<=` sınır aşımı |
| 4 | [4_DikdortgenSinirMantik.java](./3_2D%20diziler/4_DikdortgenSinirMantik.java) | Mantık Hatası | Dikdörtgen matriste iç döngü sınırına `tablo[i].length` yerine `tablo.length` yazmak |
| 5 | [5_TranspozDegisiklik.java](./3_2D%20diziler/5_TranspozDegisiklik.java) | Kod Değişikliği | 2x3 matris transpozunda hedef boyutların ters verilmesi |
| 6 | [6_SatirSutunToplamDegisiklik.java](./3_2D%20diziler/6_SatirSutunToplamDegisiklik.java) | Kod Değişikliği | Satır toplamı sayacının dış döngü dışına alınması (kümülatif toplam) |
| 7 | [7_ArraysToString2DMantik.java](./3_2D%20diziler/7_ArraysToString2DMantik.java) | Mantık Hatası | 2D dizide `Arrays.toString()` yerine `Arrays.deepToString()` gerekliliği |

---

## 4. `4_dizi algoritma` (8 Soru)

| # | Dosya | Soru Türü | Odak Konu |
| :---: | :--- | :--- | :--- |
| 1 | [1_BubbleSortIlkTurCikti.java](./4_dizi%20algoritma/1_BubbleSortIlkTurCikti.java) | Ekran Çıktısı | Bubble Sort algoritmasının 1. dış döngü turu sonundaki dizi durumu |
| 2 | [2_BinarySearchAdimCikti.java](./4_dizi%20algoritma/2_BinarySearchAdimCikti.java) | Ekran Çıktısı | İkili aramada `orta` indekslerinin adım adım izlenmesi |
| 3 | [3_SelectionSortDegisiklik.java](./4_dizi%20algoritma/3_SelectionSortDegisiklik.java) | Kod Değişikliği | Selection Sort karşılaştırma yönünün `<` yerine `>` yapılması |
| 4 | [4_TersCevirmeDonguMantik.java](./4_dizi%20algoritma/4_TersCevirmeDonguMantik.java) | Mantık Hatası | Ters çevirmede döngünün `n / 2` yerine `n`'e kadar dönmesi |
| 5 | [5_MedyanSiralamaVeBolmeMantik.java](./4_dizi%20algoritma/5_MedyanSiralamaVeBolmeMantik.java) | Mantık Hatası | Medyan hesabında sıralama eksikliği, klonlama ve tamsayı bölmesi |
| 6 | [6_BosDiziVeNullHata.java](./4_dizi%20algoritma/6_BosDiziVeNullHata.java) | Hata Bulma (Çalışma Zamanı) | Boş dizi ve `null` kontrolü olmadan `dizi[0]` erişimi |
| 7 | [7_BinarySearchSirasizMantik.java](./4_dizi%20algoritma/7_BinarySearchSirasizMantik.java) | Mantık Hatası | Sırasız dizide Binary Search çalıştırma hatası |
| 8 | [8_IkinciEnBuyukDegisiklik.java](./4_dizi%20algoritma/8_IkinciEnBuyukDegisiklik.java) | Kod Değişikliği | Tekrarlı en büyük elemanda `s != enBuyuk` koşulunun kaldırılması |

---

**Toplam:** 4 alt dizin, **30** örnek soru dosyası.
