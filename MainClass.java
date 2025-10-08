public class MainClass {
    public static void main(String[] args) {
        // Objek menggunakan constructor tanpa parameter
        Kucing k1 = new Kucing();
        k1.nama = "Milo";
        k1.umur = 2;
        k1.habitat = "Rumah";
        k1.ras = "Persia";
        System.out.println(k1.getInfo());

        // Objek menggunakan constructor berparameter
        Kucing k2 = new Kucing("Moli", 1, "Rumah", "Anggora");
        System.out.println(k2.getInfo());
    }
}

