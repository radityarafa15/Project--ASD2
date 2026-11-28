public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String ganjilGenap;
    private boolean lulus;

    public MataKuliah(String kode, String nama, int sks, int semester, String ganjilGenap) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.ganjilGenap = ganjilGenap;
        this.lulus = false;
    }

    public String getKode() { 
        return kode; 
    }
    public String getNama() { 
        return nama; 
    }
    public int getSks() { 
        return sks; 
    }
    public int getSemester() { 
        return semester; 
    }
    public String getGanjilGenap() { 
        return ganjilGenap; 
    }
    public boolean isLulus() { 
        return lulus; 
    }
    public void setLulus(boolean lulus) { 
        this.lulus = lulus; }

    public boolean ditawarkanDi(String semesterBerikutnya) {
        return ganjilGenap.equalsIgnoreCase("Keduanya") || ganjilGenap.equalsIgnoreCase(semesterBerikutnya);
    }

    @Override
    public String toString() {
        return kode + " - " + nama + " (" + sks + " SKS)";
    }
}
