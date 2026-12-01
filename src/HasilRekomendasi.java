public final class HasilRekomendasi {
    private final LinkedList<MataKuliah> bisaDiambil;
    private final LinkedList<MKBelum> belumBisaDiambil;
    private final int totalSks;

    public HasilRekomendasi(LinkedList<MataKuliah> bisaDiambil,
            LinkedList<MKBelum> belumBisaDiambil, int totalSks) {
        this.bisaDiambil = bisaDiambil;
        this.belumBisaDiambil = belumBisaDiambil;
        this.totalSks = totalSks;
    }

    public LinkedList<MataKuliah> getBisaDiambil() {
        return bisaDiambil;
    }

    public LinkedList<MKBelum> getBelumBisaDiambil() {
        return belumBisaDiambil;
    }

    public int getTotalSks() {
        return totalSks;
    }
}
