public class Graf {
    private MataKuliah[] mk;
    private NodeAdj[] prasyaratDari;
    private HashTable indeks;
    private int jumlah;
    private int jumlahEdge;

    public Graf(int kapasitas) {
        mk = new MataKuliah[kapasitas];
        prasyaratDari = new NodeAdj[kapasitas];
        indeks = new HashTable(53);
        jumlah = 0;
        jumlahEdge = 0;
    }

    public boolean tambahMK(MataKuliah m) {
        if (indeks.containsKey(m.getKode())) {
            System.out.println("Peringatan: kode " + m.getKode() + " duplikat, dilewati");
            return false;
        }
        if (jumlah == mk.length) {
            System.out.println("Peringatan: kapasitas graf penuh");
            return false;
        }
        mk[jumlah] = m;
        indeks.put(m.getKode(), jumlah);
        jumlah++;
        return true;
    }

    public boolean tambahPrasyarat(String kodePrasyarat, String kodeMK) {
        int asal = cariIndeks(kodePrasyarat);
        int tujuan = cariIndeks(kodeMK);
        if (asal == -1 || tujuan == -1) {
            System.out.println("Peringatan: prasyarat " + kodePrasyarat + " -> " + kodeMK
                    + " tidak valid, dilewati");
            return false;
        }
        NodeAdj baru = new NodeAdj(asal);
        baru.next = prasyaratDari[tujuan];
        prasyaratDari[tujuan] = baru;
        jumlahEdge++;
        return true;
    }

    public int cariIndeks(String kode) {
        return indeks.get(kode);
    }

    public NodeAdj getPrasyarat(int idx) {
        return prasyaratDari[idx];
    }

    public MataKuliah getMK(int idx) {
        return mk[idx];
    }

    public int jumlahMK() { 
        return jumlah; 
    }
    public int jumlahEdge() { 
        return jumlahEdge; 
    }

    public LinkedList<String> daftarPrasyarat(int idx) {
        LinkedList<String> hasil = new LinkedList<>();
        NodeAdj cur = prasyaratDari[idx];
        while (cur != null) {
            hasil.add(mk[cur.index].getKode());
            cur = cur.next;
        }
        return hasil;
    }
}
