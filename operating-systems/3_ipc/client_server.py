# === tcp_server_client_demo.py ===
import socket
import threading
import time

HOST = '127.0.0.1'
PORT = 8080

def run_server():
    # 1. TCP Soketi olustur (IPv4, TCP)
    server_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    # Adresin hizla yeniden kullanilabilmesini sagla
    server_socket.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
    
    # 2. IP adresi ve port numarasini bagla (bind)
    server_socket.bind((HOST, PORT))
    
    # 3. Dinlemeye basla
    server_socket.listen(1)
    print(f"[Sunucu] {HOST}:{PORT} adresinde dinleniyor...")
    
    # 4. Gelen baglantiyi kabul et (Blocking accept)
    client_socket, client_address = server_socket.accept()
    print(f"[Sunucu] {client_address} adresinden baglanti kabul edildi.")
    
    # 5. İstemciden veri oku ve yankila (echo/ACK)
    data = client_socket.recv(1024)
    if data:
        print(f"[Sunucu] Istemciden gelen veri: {data.decode('utf-8')}")
        response = "Sunucu: Mesajiniz basariyla alindi (ACK)."
        client_socket.sendall(response.encode('utf-8'))
    
    # 6. Soketleri kapat
    client_socket.close()
    server_socket.close()

def run_client():
    time.sleep(0.5)  # Sunucunun dinlemeye baslamasi icin kisa bir gecikme
    
    # 1. TCP Soketi olustur
    client_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    
    # 2. Sunucuya baglan
    client_socket.connect((HOST, PORT))
    print("[Istemci] Sunucuya baglandi.")
    
    # 3. Veri gonder
    message = "Merhaba Sunucu! Python soket istemcisinden selamlar."
    client_socket.sendall(message.encode('utf-8'))
    
    # 4. Sunucudan yanıt al
    response = client_socket.recv(1024)
    print(f"[Istemci] Sunucudan gelen yanit: {response.decode('utf-8')}")
    
    # 5. Soketi kapat
    client_socket.close()

if __name__ == "__main__":
    # Sunucuyu ayri bir is parcaciginda baslat
    server_thread = threading.Thread(target=run_server)
    server_thread.start()
    
    # Istemciyi calistir
    run_client()
    
    server_thread.join()