import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class Main {
    public static void main(String[] args) {
        int status = jalankan(args, new BufferedReader(new InputStreamReader(System.in)),
                System.out, System.err);
        if (status != 0) {
            System.exit(status);
        }
    }

    static int jalankan(String[] args, BufferedReader input, PrintStream out, PrintStream err) {
        if (args.length != 0 && args.length != 3) {
            err.println("Pemakaian: java -cp out Main [matakuliah.csv prasyarat.csv mhs_xx.txt]");
            return 1;
        }
        try {
            String[] path = args;
            if (args.length == 0) {
                String[] bawaan = {"data/matakuliah.csv", "data/prasyarat.csv", "data/mhs_01.txt"};
                String[] label = {"File mata kuliah", "File prasyarat", "File mahasiswa"};
                path = new String[3];
                for (int i = 0; i < path.length; i++) {
                    out.print(label[i] + " [" + bawaan[i] + "]: ");
                    out.flush();
                    String baris = input.readLine();
                    path[i] = baris == null || baris.trim().isEmpty() ? bawaan[i] : baris.trim();
                }
            }

            Graf graf = PembacaFile.bacaMataKuliah(path[0]);
            if (graf.jumlahMK() == 0) {
                err.println("Gagal: tidak ada mata kuliah yang berhasil dibaca.");
                return 1;
            }
            PembacaFile.bacaPrasyarat(path[1], graf);
            DataMahasiswa mahasiswa = PembacaFile.bacaMahasiswa(path[2], graf);
            String semester = mahasiswa.getSemesterBerikutnya();
            if (!semester.equals("ganjil") && !semester.equals("genap")) {
                err.println("Gagal: semester_berikutnya harus ganjil atau genap.");
                return 1;
            }
            HasilRekomendasi hasil = Rekomendasi.hitung(graf, mahasiswa);
            out.println("\nData input berhasil dibaca.");
            out.println("Jumlah MK: " + graf.jumlahMK() + ", jumlah relasi: " + graf.jumlahEdge());
            out.println("MK lulus: " + mahasiswa.getKodeLulus().size());
            tampilkanHasil(semester, hasil, out);
            return 0;
        } catch (IOException e) {
            err.println("Gagal membaca file/input: " + e.getMessage());
            return 1;
        } catch (IllegalArgumentException e) {
            err.println("Gagal menghitung rekomendasi: " + e.getMessage());
            return 1;
        }
    }

    static void tampilkanHasil(String semester, HasilRekomendasi hasil, PrintStream out) {
        LinkedList<MataKuliah> bisa = hasil.getBisaDiambil();
        LinkedList<MKBelum> belum = hasil.getBelumBisaDiambil();
        out.println("Semester berikutnya: " + semester);
        out.println("\nDaftar MK yang bisa diambil:");
        if (bisa.isEmpty()) {
            out.println("Tidak ada.");
        }
        for (int i = 0; i < bisa.size(); i++) {
            MataKuliah mk = bisa.get(i);
            out.printf("%2d. %-5s %-43s %d SKS%n", i + 1, mk.getKode(), mk.getNama(), mk.getSks());
        }
        out.println("Total: " + hasil.getTotalSks() + " SKS");
        out.println("\nDaftar MK yang belum bisa diambil semester depan:");
        if (belum.isEmpty()) {
            out.println("Tidak ada.");
        }
        for (int i = 0; i < belum.size(); i++) {
            out.println(belum.get(i));
        }
    }
}
