public class HashTable {
    private class NodeHash {
        String kunci;
        int nilai;
        NodeHash next;

        NodeHash(String kunci, int nilai) {
            this.kunci = kunci;
            this.nilai = nilai;
        }
    }

    private NodeHash[] bucket;
    private int ukuran;
    private int jumlah;

    public HashTable(int ukuran) {
        this.ukuran = ukuran;
        this.bucket = new NodeHash[ukuran];
        this.jumlah = 0;
    }

    private int hash(String kunci) {
        int h = 0;
        for (int i = 0; i < kunci.length(); i++) {
            h = (h * 31 + kunci.charAt(i)) % ukuran;
        }
        return h;
    }

    public void put(String kunci, int nilai) {
        int idx = hash(kunci);
        NodeHash cur = bucket[idx];
        while (cur != null) {
            if (cur.kunci.equals(kunci)) {
                cur.nilai = nilai;
                return;
            }
            cur = cur.next;
        }
        NodeHash baru = new NodeHash(kunci, nilai);
        baru.next = bucket[idx];
        bucket[idx] = baru;
        jumlah++;
    }

    public int get(String kunci) {
        NodeHash cur = bucket[hash(kunci)];
        while (cur != null) {
            if (cur.kunci.equals(kunci)) 
                return cur.nilai;
            cur = cur.next;
        }
        return -1;
    }

    public boolean containsKey(String kunci) {
        return get(kunci) != -1;
    }

    public int size() { 
        return jumlah; 
    }
}
