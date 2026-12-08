public class NullKontrolluArama {
    public static void main(String[] args) {
        String[] liste = new String[5];
        liste[0] = "Elma";
        liste[1] = "Armut";
        // liste[2], liste[3], liste[4] HALA null!

        for (String eleman : liste) {
            // ❌ TEHLİKE: eleman null olduğunda NullPointerException patlar!
            // if (eleman.equals("Elma")) { ... }

            // ✅ DOĞRU VE GÜVENLİ KONTROL:
            if (eleman != null && eleman.equals("Elma")) {
                System.out.println("Bulundu!");
            }
        }
    }
}
