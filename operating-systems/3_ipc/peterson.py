# === peterson_algorithm.py ===
import threading
import time

# Paylaşılan değişkenler
turn = 0
flag = [False, False]
shared_counter = 0

def process(process_id):
    global turn, flag, shared_counter
    other_id = 1 - process_id
    
    for _ in range(5):
        # --- GİRİŞ BÖLGESİ ---
        flag[process_id] = True
        turn = other_id
        
        # Aktif bekleme (busy waiting)
        while flag[other_id] and turn == other_id:
            pass
        
        # --- KRİTİK BÖLGE ---
        temp = shared_counter
        time.sleep(0.001)  # Yarış durumunu simüle etmek için küçük bir gecikme
        shared_counter = temp + 1
        print(f"[İş Parçacığı {process_id}] Kritik bölgede. Sayaç: {shared_counter}")
        
        # --- ÇIKIŞ BÖLGESİ ---
        flag[process_id] = False
        
        # --- KALAN BÖLGE ---
        time.sleep(0.001)

# İş parçacıklarının oluşturulması ve başlatılması
t0 = threading.Thread(target=process, args=(0,))
t1 = threading.Thread(target=process, args=(1,))

t0.start()
t1.start()

t0.join()
t1.join()

print(f"Nihai Sayaç Değeri: {shared_counter}")