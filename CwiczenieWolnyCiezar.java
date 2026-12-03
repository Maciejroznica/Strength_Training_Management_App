public class CwiczenieWolnyCiezar extends Cwiczenie {
    protected String typCiezaru;
    public CwiczenieWolnyCiezar(String nazwa, String opis, String targetMiesni,int poziomTrudnosci, int zalecaneSerie, int zalecanePowtorzenia, float ciezar, String typCiezaru) {
        super(nazwa,opis,targetMiesni,poziomTrudnosci,zalecaneSerie,zalecanePowtorzenia,ciezar);
        this.typCiezaru = typCiezaru;
    }

    public String getTypCiezaru() {
        return typCiezaru;
    }

    public void setTypCiezaru(String typCiezaru) {
        this.typCiezaru = typCiezaru;
    }

    @Override
    public String zwrocSzczegoly() {
        return typCiezaru;
    }
}
