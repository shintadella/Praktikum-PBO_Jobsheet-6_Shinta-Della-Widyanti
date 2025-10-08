public class Hewan {
    public String nama;
    public int umur;
    public String habitat;

    // constructor tanpa parameter
    public Hewan() {
        System.out.println("Objek dari class Hewan dibuat");
    }

    // constructor berparameter
    public Hewan(String nama, int umur, String habitat) {
        this.nama = nama;
        this.umur = umur;
        this.habitat = habitat;
        System.out.println("Objek dari class Hewan dibuat");
    }

    //method getInfo
    public String getInfo() {
        String info = "";
        info += "Nama Hewan : " + nama + "\n";
        info += "Umur Hewan : " + umur + " tahun\n";
        info += "Habitat    : " + habitat + "\n";
        return info;
    }
}

