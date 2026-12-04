package trideni;

public class Vypis {
    static void main() {
        Auto[] garaz = {
                new Auto("Skoda", 121, 6.1),
                new Auto("Volkswagen", 197, 12.5),
                new Auto("Ford", 78, 4.9),
                new Auto("Porsche", 211, 10.3),
                new Auto("Ferrari", 208, 9.8),
                new Auto("Hiundai", 160, 17.1),
                new Auto("Volvo", 151, 4.4),

        };
        System.out.println("Pred");
        vypisAuto(garaz);

        for (int i = 0; i < garaz.length - 1; i++) {
            int nejmensi = najdinejmensi(garaz, i);
            prohod(garaz, i, nejmensi);
        }
        System.out.println("Po:");
        vypisAuto(garaz);
            }



    private static void vypisAuto(Auto[] garaz) {
        for (Auto jednoAuto : garaz) {
            System.out.println(jednoAuto);
        }
    }
    private static void prohod (Auto[]garaz,int x, int y){
        Auto tmp;
        tmp = garaz[x];
        garaz[x] = garaz[y];
        garaz[y] = tmp;

    }
    private static int najdinejmensi(Auto[] garaz, int i){
        int nejmensi =i;
        for(int j=i; j< garaz.length;j++){
            if(garaz[j].rychlost<garaz[nejmensi].rychlost){
                nejmensi = j;
            }
        }
        return nejmensi;
    }
}
