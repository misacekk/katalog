public class Vydavatel {
    private String nazev;
    private int rokVydani;
    public Vydavatel(String nazev, int rokVydani) {
        this.nazev = nazev;
        this.rokVydani = rokVydani;
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public int getRokVydani() {
        return rokVydani;
    }

    public void setRokVydani(int rokVydani) {
        this.rokVydani = rokVydani;
    }
}