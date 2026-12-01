public final class Rekomendasi {
    private static final byte SEDANG_DITELUSURI = 1;
    private static final byte SELESAI_DITELUSURI = 2;

    public static HasilRekomendasi hitung(Graf graf, DataMahasiswa mahasiswa) {
        String semester = mahasiswa.getSemesterBerikutnya();
        if (!"ganjil".equalsIgnoreCase(semester) && !"genap".equalsIgnoreCase(semester)) {
            throw new IllegalArgumentException("Semester berikutnya harus ganjil atau genap");
        }

        int jumlahMK = graf.jumlahMK();
        boolean[] lulus = new boolean[jumlahMK];
        // Status lulus mengikuti profil aktif walaupun graf dipakai ulang.
        LinkedList<String> kodeLulus = mahasiswa.getKodeLulus();
        for (int i = 0; i < kodeLulus.size(); i++) {
            int indeks = graf.cariIndeks(kodeLulus.get(i));
            if (indeks >= 0) {
                lulus[indeks] = true;
            }
        }

        LinkedList<MataKuliah> bisaDiambil = new LinkedList<>();
        LinkedList<MKBelum> belumBisaDiambil = new LinkedList<>();
        int totalSks = 0;
        for (int i = 0; i < jumlahMK; i++) {
            MataKuliah mk = graf.getMK(i);
            if (lulus[i] || !mk.ditawarkanDi(semester)) {
                continue;
            }

            LinkedList<String> prasyaratBelumLulus = new LinkedList<>();
            telusuriPrasyarat(graf, i, lulus, new byte[jumlahMK], prasyaratBelumLulus);
            if (mk.getKode().equals("SKR")) {
                int sisaWajib = hitungSisaWajib(lulus, i);
                if (sisaWajib > 0) {
                    belumBisaDiambil.add(new MKBelum(mk, "belum lulus " + sisaWajib + " MK wajib lainnya"));
                    continue;
                }
            }
            if (!prasyaratBelumLulus.isEmpty()) {
                belumBisaDiambil.add(new MKBelum(mk, "belum lulus " + prasyaratBelumLulus));
                continue;
            }

            bisaDiambil.add(mk);
            totalSks += mk.getSks();
        }
        return new HasilRekomendasi(bisaDiambil, belumBisaDiambil, totalSks);
    }

    private static void telusuriPrasyarat(Graf graf, int indeks, boolean[] lulus,
            byte[] status, LinkedList<String> belumLulus) {
        status[indeks] = SEDANG_DITELUSURI;
        for (NodeAdj node = graf.getPrasyarat(indeks); node != null; node = node.getNext()) {
            int prasyarat = node.getIndex();
            if (status[prasyarat] == SEDANG_DITELUSURI) {
                throw new IllegalArgumentException("Siklus prasyarat pada MK " + graf.getMK(prasyarat).getKode());
            }
            if (status[prasyarat] == SELESAI_DITELUSURI) {
                continue;
            }

            telusuriPrasyarat(graf, prasyarat, lulus, status, belumLulus);
            if (!lulus[prasyarat]) {
                belumLulus.add(graf.getMK(prasyarat).getKode());
            }
        }
        status[indeks] = SELESAI_DITELUSURI;
    }

    private static int hitungSisaWajib(boolean[] lulus, int skripsi) {
        int sisaWajib = 0;
        for (int i = 0; i < lulus.length; i++) {
            if (i != skripsi && !lulus[i]) {
                sisaWajib++;
            }
        }
        return sisaWajib;
    }
}
