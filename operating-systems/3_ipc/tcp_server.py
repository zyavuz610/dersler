import socket
import threading

HOST = "127.0.0.1"
PORT = 65432

clients: list[tuple[socket.socket, tuple]] = []
clients_lock = threading.Lock()
running = threading.Event()
running.set()


def broadcast(message: str) -> None:
    """Bagli tum istemcilere mesaj gonderir."""
    encoded = message.encode("utf-8")
    with clients_lock:
        if not clients:
            print("[Sunucu] Bagli istemci yok.")
            return

        disconnected = []
        for client_socket, client_address in clients:
            try:
                client_socket.sendall(encoded)
            except OSError:
                disconnected.append((client_socket, client_address))

        for item in disconnected:
            clients.remove(item)


def receive_from_client(client_socket: socket.socket, client_address: tuple) -> None:
    """Belirli bir istemciden gelen mesajlari surekli dinler."""
    print(f"\n[Sunucu] Yeni baglanti: {client_address}")
    with client_socket:
        while running.is_set():
            try:
                data = client_socket.recv(1024)
            except OSError:
                break

            if not data:
                print(f"\n[Sunucu] {client_address} baglantiyi kapatti.")
                break

            message = data.decode("utf-8").strip()
            print(f"\n[Istemci {client_address}] {message}")

            if message.lower() in ("exit", "cikis", "q"):
                try:
                    client_socket.sendall("Sunucu: Baglanti sonlandiriliyor.".encode("utf-8"))
                except OSError:
                    pass
                print(f"[Sunucu] {client_address} cikis yapti.")
                break

    with clients_lock:
        clients[:] = [(s, a) for s, a in clients if s is not client_socket]


def accept_clients(server_socket: socket.socket) -> None:
    """Yeni istemci baglantilarini kabul eder."""
    while running.is_set():
        try:
            client_socket, client_address = server_socket.accept()
        except socket.timeout:
            continue
        except OSError:
            break

        with clients_lock:
            clients.append((client_socket, client_address))

        threading.Thread(
            target=receive_from_client,
            args=(client_socket, client_address),
            daemon=True,
        ).start()


def start_server() -> None:
    # 1. TCP soketi olustur (IPv4 + TCP)
    with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as server_socket:
        server_socket.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)

        # 2. IP ve port bilgisini sokete bagla (bind)
        server_socket.bind((HOST, PORT))

        # 3. Dinlemeye basla (listen)
        server_socket.listen(5)
        server_socket.settimeout(1.0)
        print(f"[Sunucu] {HOST}:{PORT} adresinde dinleniyor...")
        print("[Sunucu] Istemcilere mesaj gondermek icin yazip Enter'a basin. (Cikis: exit)")

        # Baglanti kabul dongusunu arka planda baslat
        accept_thread = threading.Thread(
            target=accept_clients,
            args=(server_socket,),
            daemon=True,
        )
        accept_thread.start()

        try:
            while running.is_set():
                message = input().strip()
                if not message:
                    continue

                if message.lower() in ("exit", "cikis", "q"):
                    broadcast("Sunucu: Sunucu kapatiliyor.")
                    break

                broadcast(f"Sunucu: {message}")
        except (KeyboardInterrupt, EOFError):
            print("\n[Sunucu] Kapatiliyor...")
        finally:
            running.clear()
            with clients_lock:
                for client_socket, _ in clients:
                    try:
                        client_socket.close()
                    except OSError:
                        pass
                clients.clear()


if __name__ == "__main__":
    start_server()
