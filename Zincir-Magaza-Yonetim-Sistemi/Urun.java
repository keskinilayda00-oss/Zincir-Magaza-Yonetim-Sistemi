public class Urun {
    private int id;
    private String ad;
    private double fiyat;
    private int stok;

    public Urun(int id, String ad, double fiyat, int stok) {
        this.id = id;
        this.ad = ad;
        this.fiyat = fiyat;
        this.stok = stok;
    }
    public int getId() { return id; }
    public String getAd() { return ad; }
    public double getFiyat() { return fiyat; }
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
    @Override public String toString() { return ad; }
}