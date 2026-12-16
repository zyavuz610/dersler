public class SplitOrnek {
    public static void main(String[] args) {
        // CSV Formatında bir veri satırı:
        String veri = "Ahmet,Yılmaz,Bilgisayar Mühendisliği,2024";

        // Virgüllerden bölerek diziye çevirelim:
        String[] parcalar = veri.split(",");

        System.out.println("Ad       : " + parcalar[0]);
        System.out.println("Soyad    : " + parcalar[1]);
        System.out.println("Bölüm    : " + parcalar[2]);
        System.out.println("Giriş Yılı: " + parcalar[3]);

        // Cümleyi kelimelerine ayırma (Boşluğa göre split):
        String cumle = "Java programlama dili çok güçlüdür";
        String[] kelimeler = cumle.split(" ");
        System.out.println("Cümledeki Kelime Sayısı: " + kelimeler.length); // 5
    }
}
