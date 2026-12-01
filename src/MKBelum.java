public final class MKBelum {
    private final MataKuliah mataKuliah;
    private final String alasan;

    public MKBelum(MataKuliah mataKuliah, String alasan) {
        this.mataKuliah = mataKuliah;
        this.alasan = alasan;
    }

    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public String getAlasan() {
        return alasan;
    }

    @Override
    public String toString() {
        return mataKuliah.getKode() + ": " + alasan;
    }
}
