import socket
import threading

HOST = "127.0.0.1"
PORT = 65432


def receive_messages(client_socket: socket.socket, stop_event: threading.Event) -> None:
    """Sunucudan gelen mesajlari arka planda surekli dinler."""
    while not stop_event.is_set():
        try:
            data = client_socket.recv(1024)
        except OSError:
            break

        if not data:
            print("\n[Istemci] Sunucu baglantiyi kapatti.")
            stop_event.set()
            break

        print(f"\n{data.decode('utf-8')}")


def start_client() -> None:
    # 1. TCP soketi olustur (IPv4 + TCP)
    with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as client_socket:
        try:
            # 2. Sunucuya baglan (connect)
            client_socket.connect((HOST, PORT))
        except ConnectionRefusedError:
            print(f"[Istemci] {HOST}:{PORT} adresine baglanilamadi. Once tcp_server.py calistirin.")
            return

        print(f"[Istemci] {HOST}:{PORT} sunucusuna baglandi.")
        print("[Istemci] Mesaj gondermek icin yazip Enter'a basin. (Cikis: exit)")

        stop_event = threading.Event()
        recv_thread = threading.Thread(
            target=receive_messages,
            args=(client_socket, stop_event),
            daemon=True,
        )
        recv_thread.start()

        try:
            while not stop_event.is_set():
                message = input().strip()
                if not message:
                    continue

                try:
                    client_socket.sendall(message.encode("utf-8"))
                except OSError:
                    print("[Istemci] Mesaj gonderilemedi, baglanti kopmus.")
                    break

                if message.lower() in ("exit", "cikis", "q"):
                    break
        except (KeyboardInterrupt, EOFError):
            print("\n[Istemci] Baglanti kapatiliyor...")
        finally:
            stop_event.set()


if __name__ == "__main__":
    start_client()
