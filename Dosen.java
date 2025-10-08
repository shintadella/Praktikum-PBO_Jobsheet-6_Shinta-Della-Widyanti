public class Dosen extends Pegawai {
    public String nidn;
    public String prodi;

    public Dosen(String nip, String nama, double gaji, String nidn, String prodi) {
        super(nip, nama, gaji);
        this.nidn = nidn;
        this.prodi = prodi;
    }

    public String getInfo() {
        return "NIDN       : " + this.nidn + "\n";
                "Prodi      : " + this.prodi + "\n";
    }

    public String getAllInfo() {
        String info = super.getInfo();
        info += "NIDN       : " + nidn + "\n";
        info += "Prodi      : " + prodi + "\n";

        return info;
    }
}

