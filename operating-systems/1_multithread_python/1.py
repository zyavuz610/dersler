"""
Örnek 1: Temel Thread Kullanımı (3 Ayrı Fonksiyon ve 3 Ayrı Değişken)
Konu: İşletim Sistemleri - Çoklu İş Parçacığı (Multithreading) Temelleri

Bu örnekte:
- Her thread için ayrı bir fonksiyon tanımlanır.
- Thread nesneleri bir listede değil, t1, t2 ve t3 şeklinde ayrı değişkenlerde tutulur.
- start() ile eşzamanlı (concurrent) yürütme başlatılır, join() ile ana thread'in
  diğer thread'lerin bitmesini beklemesi sağlanır.
"""

import threading
import time


def dosya_indir():
    """1. thread'in çalıştıracağı fonksiyon."""
    ad = threading.current_thread().name
    for adim in range(1, 4):
        print(f"[{ad}] Dosya indiriliyor... (%{adim * 33})")
        time.sleep(0.25)
    print(f"[{ad}] Dosya indirme tamamlandı.")


def veri_isle():
    """2. thread'in çalıştıracağı fonksiyon."""
    ad = threading.current_thread().name
    for paket in range(1, 4):
        print(f"[{ad}] Veri paketi #{paket} işleniyor...")
        time.sleep(0.20)
    print(f"[{ad}] Veri işleme tamamlandı.")


def log_yaz():
    """3. thread'in çalıştıracağı fonksiyon."""
    ad = threading.current_thread().name
    for kayit in range(1, 4):
        print(f"[{ad}] Sistem günlüğü (log) #{kayit} kaydedildi.")
        time.sleep(0.15)
    print(f"[{ad}] Günlük kaydı tamamlandı.")


if __name__ == "__main__":
    print("[Ana Thread] Program başladı.\n")

    # 3 thread, liste kullanmadan doğrudan ayrı değişkenlerde oluşturulur
    t1 = threading.Thread(target=dosya_indir, name="Thread-1-Indirme")
    t2 = threading.Thread(target=veri_isle, name="Thread-2-Isleme")
    t3 = threading.Thread(target=log_yaz, name="Thread-3-Log")

    # Thread'leri başlat (run() değil, start() çağrılır!)
    t1.start()
    t2.start()
    t3.start()

    # Ana thread'in, 3 thread de işini bitirene kadar beklemesini sağla
    t1.join()
    t2.join()
    t3.join()

    print("\n[Ana Thread] Tüm thread'ler tamamlandı, program sonlandı.")