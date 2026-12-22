# 4. Modül: Dosyalar — Sınav İçin Örnek Sorular İndeksi

Bu dizin, `4_dosyalar` modülündeki sıralı dosya okuma/yazma konu anlatımı (`1_dosya oku-yaz.md`), alıştırmalar ve ödevlerden yararlanılarak sınav sorusu hazırlamak amacıyla oluşturulmuş küçük ve odaklanmış `.java` dosyalarını içerir. *(Rasgele erişimli dosyalar konusu bu sete dahil edilmemiştir.)*

Her dosya üstte **soru metnini**, ortada **Java kodunu**, altta ise **detaylı cevap ve açıklamasını** içerir. Dosyalar rakamla başladığı için sınıf tanımları paket-özel (`class ...`) yapılmıştır; derleme hatası soruları dışındaki tüm dosyalar doğrudan `java DosyaAdi.java` komutuyla çalıştırılabilir.

---

## 1. `1_dosya-oku-yaz` (12 Soru)

| # | Dosya Adı | Soru Türü | Odak Kavram |
| :-: | :--- | :--- | :--- |
| 1 | `1_FileSinifiVeExistsCikti.java` | Ekran Çıktısı | `new File(...)`, `exists()`, `createNewFile()`, `isDirectory()` |
| 2 | `2_OverwriteVeAppendCikti.java` | Ekran Çıktısı | `FileWriter` üzerine yazma (`false`) vs sonuna ekleme (`true`) |
| 3 | `3_CheckedExceptionHata.java` | Hata Bulma (Derleme) | `IOException` için `try-catch` veya `throws` eksikliği |
| 4 | `4_TersBoluVeKacisHata.java` | Hata Bulma (Derleme) | Windows dosya yolunda tek `\` kaçış karakteri hatası |
| 5 | `5_CloseUnutmaMantikHatasi.java` | Mantık Hatası | `BufferedWriter` kapatılmadan (`close`/`flush`) verinin diske yazılmaması |
| 6 | `6_BufferedReaderNullKontrolCikti.java` | Ekran Çıktısı | `while ((satir = br.readLine()) != null)` ile satır okuma ve sayma |
| 7 | `7_ScannerHasNextVeTipCikti.java` | Ekran Çıktısı | `Scanner(File)` ile `hasNextInt()` / `hasNextLine()` okuma |
| 8 | `8_CatchSirasiVeDosyaYokHata.java` | Hata Bulma (Derleme) | `catch (IOException)` bloğunun `FileNotFoundException`'dan önce yazılması |
| 9 | `9_AppendUnutmaDegisiklik.java` | Kod Değişikliği | Eski veriyi silmeden sonuna ekleme (`append = true`) değişikliği |
| 10 | `10_TryWithResourcesDegisiklik.java` | Kod Değişikliği | Manuel `close()` yapısını `try-with-resources` mimarisine çevirme |
| 11 | `11_CsvSplitVeOrtalamaCikti.java` | Ekran Çıktısı | CSV satırlarını `split(",")` ile parçalayıp ortalama hesaplama |
| 12 | `12_NewLineEksikligiMantikHatasi.java` | Mantık Hatası | `BufferedWriter.write()` sonrası `newLine()` unutulması |

---

**Toplam:** 1 alt dizin, 12 `.java` soru dosyası.
