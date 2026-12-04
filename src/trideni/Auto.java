package trideni;

public class Auto {
    String jmeno;
    int rychlost;
    double spotreba;

    public Auto(String jmeno, int rychlost, double spotreba) {
        this.jmeno = jmeno;
        this.rychlost = rychlost;
        this.spotreba = spotreba;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "jmeno='" + jmeno + '\'' +
                ", rychlost=" + rychlost +
                ", spotreba=" + spotreba +
                '}';
    }
}
