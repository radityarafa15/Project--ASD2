public class DataMahasiswa {
    private String semesterBerikutnya;
    private LinkedList<String> kodeLulus;

    public DataMahasiswa(String semesterBerikutnya, LinkedList<String> kodeLulus) {
        this.semesterBerikutnya = semesterBerikutnya;
        this.kodeLulus = kodeLulus;
    }

    public String getSemesterBerikutnya() { 
        return semesterBerikutnya; 
    }
    public LinkedList<String> getKodeLulus() { 
        return kodeLulus; 
    }
}
