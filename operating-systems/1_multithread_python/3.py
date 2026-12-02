"""
Örnek 3: Değişkene Bağlı Thread Sayısı ile Döngüde Thread Oluşturma
Konu: İşletim Sistemleri - Dinamik Sayıda İş Parçacığı Yönetimi

Bu örnekte:
- Oluşturulacak thread sayısı tek bir değişkende (THREAD_SAYISI) tutulur.
- İlk for döngüsüyle thread'ler oluşturulup başlatılır ve bir listede saklanır.
- İkinci for döngüsüyle tüm thread'lerin bitmesi join() ile beklenir.
  (Not: join() ilk döngünün içine yazılırsa thread'ler eşzamanlı değil, sırayla çalışır.)
"""

import threading
import time


def gorev_calistir(is_no: int, tekrar: int):
    """Her işçi thread'in kendi numarasıyla çalıştırdığı görev fonksiyonu."""
    ad = threading.current_thread().name
    toplam = 0

    for adim in range(1, tekrar + 1):
        toplam += is_no * adim
        print(f"[{ad}] Adım {adim}/{tekrar} işleniyor... (Ara toplam: {toplam})")
        time.sleep(0.15)

    print(f"[{ad}] Görev tamamlandı. Nihai sonuç: {toplam}")


if __name__ == "__main__":
    THREAD_SAYISI = 5
    ADIM_SAYISI = 3

    print(f"[Ana Thread] {THREAD_SAYISI} adet thread oluşturuluyor...\n")

    threadler = []

    # 1. Döngü: Thread'leri oluştur, listeye ekle ve başlat
    for i in range(1, THREAD_SAYISI + 1):
        t = threading.Thread(
            target=gorev_calistir,
            args=(i, ADIM_SAYISI),
            name=f"Isci-Thread-{i}",
        )
        threadler.append(t)
        t.start()

    # 2. Döngü: Tüm thread'lerin işini bitirmesini bekle
    for t in threadler:
        t.join()

    print(f"\n[Ana Thread] {THREAD_SAYISI} thread'in tamamı işini bitirdi.")