import java.io.Serializable;

public abstract class Cwiczenie implements Serializable {
    protected String nazwa;
    protected int poziomTrudnosci;
    protected String opis;

    protected String targetMiesni;
    protected int zalecaneSerie;
    protected int zalecanePowtorzenia;
    protected float ciezar;
    public abstract String zwrocSzczegoly();
    public abstract float obliczTonaz();

    public Cwiczenie(String nazwa, String opis, String targetMiesni,int poziomTrudnosci, int zalecaneSerie, int zalecanePowtorzenia, float ciezar ){
        this.nazwa = nazwa;
        this.opis = opis;
        this.targetMiesni = targetMiesni;
        this.poziomTrudnosci = poziomTrudnosci;
        this.zalecaneSerie = zalecaneSerie;
        this.zalecanePowtorzenia = zalecanePowtorzenia;
        this.ciezar = ciezar;
    }


    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public int getPoziomTrudnosci() {
        return poziomTrudnosci;
    }

    public void setPoziomTrudnosci(int poziomTrudnosci) {
        this.poziomTrudnosci = poziomTrudnosci;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public String getTargetMiesni() {
        return targetMiesni;
    }

    public void setTargetMiesni(String targetMiesni) {
        this.targetMiesni = targetMiesni;
    }

    public int getZalecaneSerie() {
        return zalecaneSerie;
    }

    public void setZalecaneSerie(int zalecaneSerie) {
        this.zalecaneSerie = zalecaneSerie;
    }

    public int getZalecanePowtorzenia() {
        return zalecanePowtorzenia;
    }

    public void setZalecanePowtorzenia(int zalecanePowtorzenia) {
        this.zalecanePowtorzenia = zalecanePowtorzenia;
    }

    public float getCiezar() {
        return ciezar;
    }

    public void setCiezar(float ciezar) {
        this.ciezar = ciezar;
    }

}
