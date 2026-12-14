// Sube.java
public class Sube {
    private int id;
    private String ad;
    private String konum;

    public Sube(int id, String ad, String konum) {
        this.id = id;
        this.ad = ad;
        this.konum = konum;
    }
    public int getId() { return id; }
    public String getAd() { return ad; }
    public String getKonum() { return konum; }
    @Override public String toString() { return ad; } 
}