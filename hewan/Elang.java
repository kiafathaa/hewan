public class Elang extends Burung {

    public Elang(String nama, int umur) {
        super(nama, umur);
    }

    public void berburu() {
        System.out.println(getNama() + " sedang berburu mangsa.");
    }
}
