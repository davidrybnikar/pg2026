
public class Zamestnanec extends clovek{
    private int plat;

    public Zamestnanec(String jmeno, String prijmeni, int vek, int plat) {
        super(jmeno, prijmeni, vek);
        this.plat = plat;
    }

    @Override
    public String toString() {
        return "Zamestnanec{" +
                "plat=" + plat +
                '}';
    }
}
