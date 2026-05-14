public class Kniha {
    private int isbn;
    private String nazev;
    private Autor autor;
    private Vydavatel vydavatel;
    private String[] zanry;

    public Kniha(int isbn, String nazev, Autor autor, Vydavatel vydavatel,  String[] zanry) {
        this.isbn = isbn;
        this.nazev = nazev;
        this.autor = autor;
        this.vydavatel = vydavatel;
        this.zanry = zanry;
    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Vydavatel getVydavatel() {
        return vydavatel;
    }

    public void setVydavatel(Vydavatel vydavatel) {
        this.vydavatel = vydavatel;
    }

    public String[] getZanry() {
        return zanry;
    }

    public void setZanry(String[] zanry) {
        this.zanry = zanry;
    }
}