public class MainApp {
    public static void main(String[] args) {
        // Membuat objek Kucing
        Kucing kucing = new Kucing("Mimi", 2);
        System.out.println("Nama: " + kucing.getNama() + ", Umur: " + kucing.getUmur() + " tahun");
        kucing.makan();
        kucing.menyusui();
        kucing.suara();

        // Mengubah data menggunakan setter
        kucing.setNama("Momo");
        kucing.setUmur(3);
        System.out.println("Setelah diubah → Nama: " + kucing.getNama() + ", Umur: " + kucing.getUmur() + " tahun");

        // Membuat objek Elang
        Elang elang = new Elang("Garuda", 5);
        System.out.println("\nNama: " + elang.getNama() + ", Umur: " + elang.getUmur() + " tahun");
        elang.makan();
        elang.terbang();
        elang.berburu();
    }
}
