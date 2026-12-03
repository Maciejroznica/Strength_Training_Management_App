public class CwiczenieMaszyna extends Cwiczenie {
    private boolean czyIzolowane;
    private int ustawienieSiedzenia;

    public CwiczenieMaszyna(String nazwa, String opis, String targetMiesni,int poziomTrudnosci, int zalecaneSerie, int zalecanePowtorzenia, float ciezar, boolean czyIzolowane, int ustawienieSiedzenia ) {
        super(nazwa,opis,targetMiesni,poziomTrudnosci,zalecaneSerie,zalecanePowtorzenia,ciezar);
        this.czyIzolowane = czyIzolowane;
        this.ustawienieSiedzenia = ustawienieSiedzenia;
    }

    @Override public String zwrocSzczegoly() {
        StringBuilder output = new StringBuilder();
        if(czyIzolowane) {
            output.append("Izolowane");
        }
        else {
            output.append("Bez izolacji");
        }
        output.append(" ");
        output.append(ustawienieSiedzenia);
        String result = output.toString();
        return result;
    }

}
