import java.nio.file.Path;
import java.nio.file.Paths;

public class TestLogikaRekomendasi {
    public static void main(String[] args) throws Exception {
        Path folder = Paths.get(args.length == 0 ? "data" : args[0]);
        Graf graf = PembacaFile.bacaMataKuliah(folder.resolve("matakuliah.csv").toString());
        PembacaFile.bacaPrasyarat(folder.resolve("prasyarat.csv").toString(), graf);

        cekHasil(Rekomendasi.hitung(graf, PembacaFile.bacaMahasiswa(folder.resolve("mhs_03.txt").toString(), graf)),
                22, "PAPB, JN, KG, JST, SI, MPPI, BIND, PKL", "SKR: belum lulus 8 MK wajib lainnya");
        cekHasil(Rekomendasi.hitung(graf, PembacaFile.bacaMahasiswa(folder.resolve("mhs_01.txt").toString(), graf)),
                30, "BD, PLAN, SO, MD, AL, EP, BING, PANC, KWU, KWN, CAP",
                "PAW: belum lulus SO, IMK", "DAA: belum lulus PLAN, ASD", "KI: belum lulus SO, JK",
                "KALJ: belum lulus AL, KA", "SKR: belum lulus 29 MK wajib lainnya");
        cekHasil(Rekomendasi.hitung(graf, PembacaFile.bacaMahasiswa(folder.resolve("mhs_02.txt").toString(), graf)),
                12, "PAPB, MPPI, BIND, PKL", "JK: belum lulus SO", "IMK: belum lulus SO",
                "JN: belum lulus SO, JK", "KG: belum lulus SO, IMK", "JST: belum lulus KALJ",
                "SI: belum lulus KALJ", "SKR: belum lulus 16 MK wajib lainnya");

        LinkedList<String> semuaSelainSkripsi = new LinkedList<>();
        for (int i = 0; i < graf.jumlahMK(); i++) {
            String kode = graf.getMK(i).getKode();
            if (!kode.equals("SKR")) {
                semuaSelainSkripsi.add(kode);
            }
        }
        cekHasil(Rekomendasi.hitung(graf, new DataMahasiswa("genap", semuaSelainSkripsi)), 6, "SKR");
        cekHasil(Rekomendasi.hitung(graf, new DataMahasiswa("ganjil", semuaSelainSkripsi)), 6, "SKR");
        cekDitolak(graf, new DataMahasiswa("", semuaSelainSkripsi), "Semester");

        Graf grafKecil = new Graf(4);
        for (String kode : new String[] {"A", "B", "C", "D"}) {
            grafKecil.tambahMK(new MataKuliah(kode, kode, 2, 1, kode.equals("D") ? "Genap" : "Ganjil"));
        }
        grafKecil.tambahPrasyarat("A", "B");
        grafKecil.tambahPrasyarat("A", "C");
        grafKecil.tambahPrasyarat("B", "D");
        grafKecil.tambahPrasyarat("C", "D");
        DataMahasiswa mahasiswa = new DataMahasiswa("genap", new LinkedList<>());
        cekHasil(Rekomendasi.hitung(grafKecil, mahasiswa), 0, "", "D: belum lulus A, C, B");
        grafKecil.tambahPrasyarat("D", "A");
        cekDitolak(grafKecil, mahasiswa, "Siklus");

        System.out.println("Semua uji logika rekomendasi lulus.");
    }

    private static void cekHasil(HasilRekomendasi hasil, int sks, String kode, String... alasanTertahan) {
        LinkedList<String> kodeBisaDiambil = new LinkedList<>();
        for (int i = 0; i < hasil.getBisaDiambil().size(); i++) {
            kodeBisaDiambil.add(hasil.getBisaDiambil().get(i).getKode());
        }
        if (!kode.equals(kodeBisaDiambil.toString()) || hasil.getTotalSks() != sks) {
            throw new AssertionError("Rekomendasi keliru: " + kodeBisaDiambil + " / " + hasil.getTotalSks() + " SKS");
        }

        LinkedList<MKBelum> tertahan = hasil.getBelumBisaDiambil();
        if (tertahan.size() != alasanTertahan.length) {
            throw new AssertionError("Jumlah MK tertahan keliru: " + tertahan.size());
        }
        for (int i = 0; i < alasanTertahan.length; i++) {
            if (!alasanTertahan[i].equals(tertahan.get(i).toString())) {
                throw new AssertionError("Alasan keliru: " + tertahan.get(i));
            }
        }
    }

    private static void cekDitolak(Graf graf, DataMahasiswa mahasiswa, String pesan) {
        try {
            Rekomendasi.hitung(graf, mahasiswa);
        } catch (IllegalArgumentException e) {
            if (e.getMessage().startsWith(pesan)) {
                return;
            }
            throw e;
        }
        throw new AssertionError("Input seharusnya ditolak: " + pesan);
    }
}
