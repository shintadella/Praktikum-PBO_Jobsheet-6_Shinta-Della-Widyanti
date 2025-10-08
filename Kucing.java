public class Kucing extends Hewan {
    public String ras;

    // Constructor tanpa parameter
    public Kucing() {
        super(); // memanggil constructor Hewan tanpa parameter
        System.out.println("Objek dari class Kucing dibuat");
    }

    // Constructor berparameter (Overloading)
    public Kucing(String nama, int umur, String habitat, String ras) {
        super(nama, umur, habitat); // memanggil constructor Hewan berparameter
        this.ras = ras;
        System.out.println("Objek dari class Kucing dibuat");
    }

    // Method overriding
    public String getInfo() {
        String info = super.getInfo();
        info += "Ras         : " + ras + "\n"; 
        return info;
    }
}

