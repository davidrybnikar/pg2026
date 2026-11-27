 void main(String[] args) {
        clovek[] lide = {
                new clovek("David", "Ryba",61),
                new clovek("Zerik", "Humr",76),
                new clovek("Marty", "Ryba",50),
                new clovek("Nazar", "Pitsur",26),
                new clovek("David", "Ryba",100),
                new clovek("Zerik", "Humr",99),
                new clovek("Marty", "Ryba",17),
                new clovek("Nazar", "Pitsur",2),

        };
     System.out.println("Pred");
     for (int i = 0; i < lide.length; i++)
         System.out.println(lide[i]);

     for (int j = 0; j < lide.length-1; j++) {
     for (int i = 0; i < lide.length -1; i++) {
         if (lide[i].vek > lide[i + 1].vek) {
             prohod(lide, i, i + 1);
         }
     }
     }
     System.out.println("Po");
        for (int i = 0; i < lide.length; i++) {
            System.out.println(lide[i]);
        }
    }
    private static void prohod(clovek[] lide, int x, int y){
    clovek tmp;
    tmp = lide[x];
    lide[x]=lide[y];
    lide[y]= tmp;
    }

