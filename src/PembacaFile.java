import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PembacaFile {

    public static Graf bacaMataKuliah(String path) throws IOException {
        Graf graf = new Graf(100);
        BufferedReader br = new BufferedReader(new FileReader(path));
        String baris = br.readLine();
        int nomorBaris = 1;
        while ((baris = br.readLine()) != null) {
            nomorBaris++;
            baris = baris.trim();
            if (baris.isEmpty()) continue;
            String[] kolom = baris.split(";");
            if (kolom.length < 5) {
                System.out.println("Peringatan: baris " + nomorBaris + " matakuliah tidak lengkap");
                continue;
            }
            try {
                String kode = kolom[0].trim();
                String nama = kolom[1].trim();
                int sks = Integer.parseInt(kolom[2].trim());
                int semester = Integer.parseInt(kolom[3].trim());
                String ganjilGenap = kolom[4].trim();
                graf.tambahMK(new MataKuliah(kode, nama, sks, semester, ganjilGenap));
            } catch (NumberFormatException e) {
                System.out.println("Peringatan: sks/semester baris " + nomorBaris + " bukan angka");
            }
        }
        br.close();
        return graf;
    }

    public static void bacaPrasyarat(String path, Graf graf) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path));
        String baris = br.readLine();
        while ((baris = br.readLine()) != null) {
            baris = baris.trim();
            if (baris.isEmpty()) continue;
            String[] kolom = baris.split(";");
            if (kolom.length < 2) continue;
            graf.tambahPrasyarat(kolom[0].trim(), kolom[1].trim());
        }
        br.close();
    }

    public static DataMahasiswa bacaMahasiswa(String path, Graf graf) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path));
        String semester = "";
        LinkedList<String> lulus = new LinkedList<>();
        String baris;
        while ((baris = br.readLine()) != null) {
            baris = baris.trim();
            if (baris.isEmpty() || !baris.contains("=")) 
                continue;
            String[] bagian = baris.split("=", 2);
            String kunci = bagian[0].trim();
            String nilai = bagian[1].trim();
            if (kunci.equalsIgnoreCase("semester_berikutnya")) {
                semester = nilai.toLowerCase();
            } else if (kunci.equalsIgnoreCase("lulus") && !nilai.isEmpty()) {
                for (String kode : nilai.split(",")) {
                    kode = kode.trim();
                    if (kode.isEmpty()) continue;
                    int idx = graf.cariIndeks(kode);
                    if (idx == -1) {
                        System.out.println("Peringatan: kode lulus " + kode + " tidak dikenal");
                    } else {
                        graf.getMK(idx).setLulus(true);
                        lulus.add(kode);
                    }
                }
            }
        }
        br.close();
        if (!semester.equals("ganjil") && !semester.equals("genap")) {
            System.out.println("Peringatan: semester_berikutnya tidak valid (" + semester + ")");
        }
        return new DataMahasiswa(semester, lulus);
    }
}
