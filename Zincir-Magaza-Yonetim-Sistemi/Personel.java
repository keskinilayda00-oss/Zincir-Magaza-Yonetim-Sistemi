public class Personel {
    private int id;
    private String adSoyad;
    private String gorev;
    private Sube sube;

    public Personel(int id, String adSoyad, String gorev, Sube sube) {
        this.id = id;
        this.adSoyad = adSoyad;
        this.gorev = gorev;
        this.sube = sube;
    }

    public int getId() { return id; }
    public String getAdSoyad() { return adSoyad; }
    public String getGorev() { return gorev; }
    public Sube getSube() { return sube; }
}
