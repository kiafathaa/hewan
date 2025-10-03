public class Burung extends Hewan {

    public Burung(String nama, int umur) {
        super(nama, umur);
    }

    public void terbang() {
        System.out.println(getNama() + " sedang terbang di langit.");
    }
}
