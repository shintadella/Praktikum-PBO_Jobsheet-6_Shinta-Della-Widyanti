public class InheritanceDemo {
    public static void main(String[] args) {
        Dosen dosen1 = new Dosen("34329837","Yansy Ayuningtyas", 3000000, "1989432439", "Bais Data");
        System.out.println(dosen1.getAllInfo());

        Dosen dosen2 = new Dosen("12345678", "Eka Larasati", 4000000, "2001122334", "Rekayasa Perangkat Lunak");
        System.out.println(dosen2.getAllInfo());
    }
}
