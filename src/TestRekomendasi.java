import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintStream;
import java.io.StringReader;

public class TestRekomendasi {
    public static void main(String[] args) throws Exception {
        File folder = new File(args.length > 0 ? args[0] : "data");
        String[] dasar = {new File(folder, "matakuliah.csv").getPath(),
                new File(folder, "prasyarat.csv").getPath(), ""};
        String[] semester = {"genap", "ganjil", "ganjil"};
        int[] jumlahLulus = {7, 20, 28};
        int[] sks = {30, 12, 22};
        String[] kodeBisa = {
            "BD, PLAN, SO, MD, AL, EP, BING, PANC, KWU, KWN, CAP",
            "PAPB, MPPI, BIND, PKL",
            "PAPB, JN, KG, JST, SI, MPPI, BIND, PKL"
        };
        String[][] alasan = {
            {"PAW: belum lulus SO, IMK", "DAA: belum lulus PLAN, ASD", "KI: belum lulus SO, JK",
                "KALJ: belum lulus AL, KA", "SKR: belum lulus 29 MK wajib lainnya"},
            {"JK: belum lulus SO", "IMK: belum lulus SO", "JN: belum lulus SO, JK",
                "KG: belum lulus SO, IMK", "JST: belum lulus KALJ", "SI: belum lulus KALJ",
                "SKR: belum lulus 16 MK wajib lainnya"},
            {"SKR: belum lulus 8 MK wajib lainnya"}
        };
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ByteArrayOutputStream error = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(output);
        PrintStream err = new PrintStream(error);
        BufferedReader inputKosong = new BufferedReader(new StringReader(""));

        for (int i = 0; i < 3; i++) {
            dasar[2] = new File(folder, "mhs_0" + (i + 1) + ".txt").getPath();
            output.reset();
            int status = Main.jalankan(dasar, inputKosong, out, err);
            cek(status == 0 && error.size() == 0, "Input mhs_0" + (i + 1));
            String hasil = output.toString();
            cek(hasil.contains("Jumlah MK: 37, jumlah relasi: 19"), "Jumlah data");
            cek(hasil.contains("MK lulus: " + jumlahLulus[i]), "Jumlah MK lulus");
            cek(hasil.contains("Semester berikutnya: " + semester[i]), "Semester mahasiswa");
            cekHasil(hasil, sks[i], kodeBisa[i], alasan[i]);
        }

        String interaktif = dasar[0] + "\n" + dasar[1] + "\n" + dasar[2] + "\n";
        output.reset();
        cek(Main.jalankan(new String[0], new BufferedReader(new StringReader(interaktif)),
                out, err) == 0, "Input interaktif dengan path pilihan");
        cek(error.size() == 0, "Input interaktif tanpa kesalahan");
        cekHasil(output.toString(), sks[2], kodeBisa[2], alasan[2]);

        output.reset();
        cek(Main.jalankan(new String[0], new BufferedReader(new StringReader("\n\n\n")),
                out, err) == 0, "Enter memakai path bawaan");
        cek(output.toString().contains("MK lulus: 7"), "Mahasiswa bawaan mhs_01");
        cek(error.size() == 0, "Path bawaan tanpa kesalahan");
        cekHasil(output.toString(), sks[0], kodeBisa[0], alasan[0]);

        output.reset();
        cek(Main.jalankan(new String[] {"satu"}, inputKosong, out, err) == 1,
                "Jumlah argumen salah ditolak");
        cek(error.toString().contains("Pemakaian:"), "Petunjuk argumen salah");
        error.reset();
        String[] hilang = {new File(folder, "file-tidak-ada-dito.csv").getPath(), dasar[1], dasar[2]};
        cek(Main.jalankan(hilang, inputKosong, out, err) == 1,
                "File hilang ditolak");
        cek(error.toString().contains("Gagal membaca file/input:"), "Pesan file hilang");

        File sementara = File.createTempFile("asd2-dito-", ".txt");
        try {
            tulisFile(sementara, "semester_berikutnya=salah\nlulus=\n");
            error.reset();
            String[] invalid = {dasar[0], dasar[1], sementara.getPath()};
            cek(Main.jalankan(invalid, inputKosong, out, err) == 1,
                    "Semester tidak valid ditolak");
            cek(error.toString().contains("semester_berikutnya harus"), "Pesan semester invalid");
            tulisFile(sementara, "Kode;Nama;sks;semester;ganjil/genap\n");
            error.reset();
            String[] kosong = {sementara.getPath(), sementara.getPath(), dasar[2]};
            cek(Main.jalankan(kosong, inputKosong, out, err) == 1,
                    "Graf kosong ditolak");
            cek(error.toString().contains("tidak ada mata kuliah"), "Pesan graf kosong");

            tulisFile(sementara, "prasyarat;matakuliah\nAPS;PAPB\nPAPB;APS\n");
            output.reset();
            error.reset();
            String[] siklus = {dasar[0], sementara.getPath(), dasar[2]};
            cek(Main.jalankan(siklus, inputKosong, out, err) == 1, "Siklus ditolak oleh Main");
            cek(error.toString().contains("Gagal menghitung rekomendasi: Siklus"), "Pesan siklus");
            cek(!output.toString().contains("Daftar MK"), "Tidak mencetak hasil ketika algoritma gagal");
        } finally {
            if (!sementara.delete()) {
                throw new IllegalStateException("Gagal menghapus file tes: " + sementara.getPath());
            }
        }

        ujiSkripsiDanDaftarKosong(dasar[0], dasar[1]);
        System.out.println("Semua uji integrasi rekomendasi lulus.");
    }

    private static void ujiSkripsiDanDaftarKosong(String fileMK, String filePrasyarat) throws Exception {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(output);
        Graf graf = PembacaFile.bacaMataKuliah(fileMK);
        PembacaFile.bacaPrasyarat(filePrasyarat, graf);
        LinkedList<String> lulus = new LinkedList<>();
        for (int i = 0; i < graf.jumlahMK(); i++) {
            String kode = graf.getMK(i).getKode();
            if (!kode.equals("SKR")) {
                lulus.add(kode);
            }
        }
        HasilRekomendasi hasil = Rekomendasi.hitung(graf, new DataMahasiswa("genap", lulus));
        Main.tampilkanHasil("genap", hasil, out);
        cekHasil(output.toString(), 6, "SKR", "Tidak ada.");

        lulus.add("SKR");
        hasil = Rekomendasi.hitung(graf, new DataMahasiswa("ganjil", lulus));
        output.reset();
        Main.tampilkanHasil("ganjil", hasil, out);
        cekHasil(output.toString(), 0, "", "Tidak ada.");
        cek(output.toString().split("Tidak ada\\.", -1).length == 3, "Kedua daftar kosong dijelaskan");
    }

    private static void cekHasil(String output, int sks, String kode, String... alasan) {
        LinkedList<String> kodeTercetak = new LinkedList<>();
        for (String baris : output.split("\\r?\\n")) {
            baris = baris.trim();
            if (baris.matches("\\d+\\..*")) {
                kodeTercetak.add(baris.split("\\s+")[1]);
            }
        }
        cek(kodeTercetak.toString().equals(kode), "Daftar MK yang dicetak: " + kodeTercetak);
        cek(output.contains("Total: " + sks + " SKS"), "Total SKS hasil asli");
        String judul = "Daftar MK yang belum bisa diambil semester depan:";
        int posisi = output.indexOf(judul);
        cek(posisi >= 0, "Judul daftar MK tertahan");
        String alasanTercetak = output.substring(posisi + judul.length()).trim().replace("\r", "");
        cek(alasanTercetak.equals(String.join("\n", alasan)), "Alasan MK tertahan: " + alasanTercetak);
    }

    private static void tulisFile(File file, String isi) throws Exception {
        try (FileWriter penulis = new FileWriter(file)) {
            penulis.write(isi);
        }
    }

    private static void cek(boolean kondisi, String pesan) {
        if (!kondisi) {
            throw new AssertionError(pesan);
        }
    }
}
