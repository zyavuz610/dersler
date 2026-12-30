# İşletim Sistemleri - İzlence

| Tarih | Hafta No | Telafi Açıklaması | İşlenen Konular |
| :----------- | :-------------: | :----------- | :-------------- |
| 14 Ekim | 4. Hafta | 1. ders | İşletim sistemine giriş (`Hafta 1` Word dosyası), Linux–Windows karşılaştırması, `replit.com` üzerinden Linux ortamında çalışma |
| 20 Ekim | 6. Hafta | 2. ders (28 Ekim telafi dersi) | Temel shell bilgi komutları (`uname`, `hostname`, `whoami`, `pwd`), dosya ve dizin işlemleri (`ls`, `ls -a`, `ls -l`, `ls -al`, `cd`, `..`, `mkdir`, `rm`, `rmdir`, `cp`, `mv`, `touch`, `tree`) |
| 21 Ekim | 5. Hafta | 3. ders | `chmod` ve dosya izinleri, process komutları (`sleep 300 &`, `jobs`, `ps aux`), program–process farkı, dosya/dizin uygulaması *(detaylar aşağıda)* |
| -  | 28 Ekim | Tatil (öğleden sonra) | Ders yapılmadı |
| 3 Kasım | 3. Hafta | 4. ders (Telafi dersi) | Linux komutları tekrarı, softlink & hardlink, işletim sistemi yapıları (dual mode, monolitik, microkernel), sistem çağrıları |
| 4 Kasım | 7. Hafta | 5. ders | Süreç ve program tanımı, süreç bellek yapısı, süreç durumları ve geçiş mantığı (5 durum), süreç PCB, süreç bağlam değiştirme |
| 11 Kasım | 8. Hafta | **Arasınav Haftası** | 6 soruluk arasınav uygulandı |
| 18 Kasım | 9. Hafta | 6. ders  | Planlanan konu: thread (process görüntüleme ve ayrı bellekler, aynı process içinde thread çalıştırma, thread fonksiyonu tanımlama ve parametre aktarma) |
| 25 Kasım | 10. Hafta | 7. ders | Thread nedir ve process'ten farkı, ders notu teorik anlatımı, Python ile thread programlama uygulaması, birden çok thread'in otomatik oluşturulup çalıştırılması |
| 2 Aralık | 11. Hafta | 8. ders | Thread oluşturma örnekleri (`1.py`), parametre alan thread (`2.py`), liste halinde dinamik thread (`3.py`), senkronizasyon içermeyen sayaç problemi (`4.py`), senkronizasyon içeren sayaç problemi (`5.py`), senkronizasyon ve yarış durumu. **Ödev:** Sanal makineye 2 Linux dağıtımı (Ubuntu, Fedora) kurup `ps -aux` ile süreç gözetleme *(Sonraki hafta: tarifeleme algoritmaları)* |
| 9 Aralık | 12. Hafta | 9. ders | tarifeleme algoritmaları, FCFS, SJF, SRT, öncelikli algoritmalar, RR tarifeleme, Python ile uygulamalar,  *(Sonraki hafta: süreçler arası haberleşme)* |
| 16 Aralık | 13. Hafta | 10. ders | Süreçler arası haberleşme, boru hattı (pipe), paylaşımlı bellek (shared memory), mesajlaşma (message passing). | 
| 16 Aralık | 2. Hafta | 11. ders (2. hafta online telafi dersi) | Soket programlama örnek python kodları. | 
| 23 Aralık | 14. Hafta | 12. ders | Senkronizasyon giriş (race condition, kritik bölge), donanım (test and set, compare and swap) ve yazılım (mutex, semaphore,monitor) tabanlı senkronizasyon çözümleri,  | 
| 23 Aralık | 1. Hafta | 13. ders (1. hafta telafi dersi) | senkronizasyon problemleri (producer-consumer, reader-writer, dining philosophers) | 
| 30 Aralık | 15. Hafta | 14. ders | Disk ve bellek yönetimi kavramları | 
| 6 Ocak | 16. Hafta | Final sınavı | -- | 

## 5. Hafta (21 Ekim) Notları ve Uygulama

### `chmod` İzin Örneği
`f1` adında bir dosya oluşturup diğer kullanıcılara yazma yetkisi verme:
- Mevcut izinler: `-rw-r--r--` → `(110)(100)(100)` → `644`
- Yeni izinler (herkese okuma/yazma): `-rw-rw-rw-` → `(110)(110)(110)` → `666`
- Tüm izinleri kaldırma: `----------` → `000`

### Uygulama Adımları
1. `h03` adında bir çalışma klasörü oluşturun.
2. `h03` içine `d1`, `d2`, `d3` isminde 3 dizin oluşturun.
3. `d1` dizini içine `f1` ve `f2` adında 2 boş dosya oluşturun.
4. `cat /etc/hosts > f1` komutunu çalıştırın.
5. `cat /etc/passwd > f2` komutunu çalıştırın.
6. `ls -al` ile dosyaların konum ve boyutlarını kontrol edin.
7. `f1` dosyasını `d2` dizinine kopyalayın ve adını `f1d2` yapın.
8. `f2` dosyasını `d3` dizinine kopyalayın ve adını `f2d3` yapın.
9. `d1` dizinini silin.
10. `d3/f2d3` dosyasını silin.
