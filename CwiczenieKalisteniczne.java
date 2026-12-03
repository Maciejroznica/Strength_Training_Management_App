public class CwiczenieKalisteniczne extends Cwiczenie {
    protected boolean zObciazaniem;

    public CwiczenieKalisteniczne(String nazwa, String opis, String targetMiesni,int poziomTrudnosci, int zalecaneSerie, int zalecanePowtorzenia, boolean zObciazaniem, float ciezar) {
        super(nazwa,opis,targetMiesni,poziomTrudnosci,zalecaneSerie,zalecanePowtorzenia,ciezar);
        this.zObciazaniem = zObciazaniem;

    }

    public CwiczenieKalisteniczne(String nazwa, String opis, String targetMiesni,int poziomTrudnosci, int zalecaneSerie, int zalecanePowtorzenia) {
        super(nazwa,opis,targetMiesni,poziomTrudnosci,zalecaneSerie,zalecanePowtorzenia,0);
        this.zObciazaniem = false;

    }

    public boolean iszObciazaniem() {
        return zObciazaniem;
    }

    public void setzObciazaniem(boolean zObciazaniem) {
        this.zObciazaniem = zObciazaniem;
    }

    @Override
    public String zwrocSzczegoly() {
        StringBuilder output = new StringBuilder();
        if(zObciazaniem) {
            output.append("Z obciążeniem ");
            output.append(ciezar);
        }
        else {
            output.append("Bez obciązenia");
        }

        return output.toString();
    }
}
