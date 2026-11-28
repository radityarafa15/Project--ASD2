public class TestStrukturData {
    public static void main(String[] args) throws Exception {
        String folder = args.length > 0 ? args[0] : "data/";

        Graf graf = PembacaFile.bacaMataKuliah(folder + "matakuliah.csv");
        PembacaFile.bacaPrasyarat(folder + "prasyarat.csv", graf);
        System.out.println("Jumlah MK    : " + graf.jumlahMK());
        System.out.println("Jumlah edge  : " + graf.jumlahEdge());

        String[] cek = {"KI", "KALJ", "PAW", "DAA", "RPL"};
        for (String kode : cek) {
            int idx = graf.cariIndeks(kode);
            System.out.println("Prasyarat " + kode + " : [" + graf.daftarPrasyarat(idx) + "]");
        }
        System.out.println("Cari XYZ     : " + graf.cariIndeks("XYZ"));

        for (int i = 1; i <= 3; i++) {
            Graf g = PembacaFile.bacaMataKuliah(folder + "matakuliah.csv");
            PembacaFile.bacaPrasyarat(folder + "prasyarat.csv", g);
            DataMahasiswa m = PembacaFile.bacaMahasiswa(folder + "mhs_0" + i + ".txt", g);
            System.out.println("mhs_0" + i + "       : semester " + m.getSemesterBerikutnya()
                    + ", lulus " + m.getKodeLulus().size() + " MK");
        }
    }
}
