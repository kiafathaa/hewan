public class Kucing extends Mamalia {

    public Kucing(String nama, int umur) {
        super(nama, umur);
    }

    public void suara() {
        System.out.println(getNama() + " berkata: Meong!");
    }
}
