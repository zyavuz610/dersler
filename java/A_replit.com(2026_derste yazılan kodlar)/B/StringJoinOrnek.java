public class StringJoinOrnek {
    public static void main(String[] args) {
        String[] sehirler = { "Trabzon", "Rize", "Artvin", "Giresun" };

        // Elemanların arasına " -> " koyarak birleştirelim:
        String rota = String.join(" -> ", sehirler);
        System.out.println("Karadeniz Tur Rotası: " + rota);
        // Çıktı: Trabzon -> Rize -> Artvin -> Giresun

        // Noktalı virgülle birleştirip CSV satırı yapma:
        String csvSatiri = String.join(";", sehirler);
        System.out.println("CSV: " + csvSatiri);
        // Çıktı: Trabzon;Rize;Artvin;Giresun
    }
}
