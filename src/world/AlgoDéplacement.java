package world;
import java.util.ArrayList;
import java.util.List;

public class  AlgoDéplacement {

    static int[][] a;


    public static void init(Map b){
        a = new int[b.getHeight()][b.getWidth()];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if(b.getCell(i,j).getType()==CellType.EMPTY){
                a[i][j]=0;}
                else{a[i][j]=1;}
            }
        }

    }

    public static boolean left(int i, int k) {
        return k > 0 && a[i][k - 1] == 0;
    }

    public static boolean right(int i, int k) {
        return k + 1 < a[i].length && a[i][k + 1] == 0;
    }

    public static boolean top(int i, int k) {
        return i + 1 < a.length && a[i + 1][k] == 0;
    }

    public static boolean bottom(int i, int k) {
        return i > 0 && a[i - 1][k] == 0;
    }


    public static List<int[]> cheminLePlusCourt(Map a,int posx, int posy, int posxgoal, int posygoal) {
        List<int[]> chemin = new ArrayList<>();
        chemin.add(new int[]{posx, posy}); 
        List<int[]> meilleurChemin = trouverChemin(a,posx, posy, posxgoal, posygoal, chemin);
        System.out.println("on y est2");
        return meilleurChemin != null ? meilleurChemin : new ArrayList<>(); 
    }
    public static List<int[]> getChemin(Map a,int posx, int posy, int posxgoal, int posygoal){
        return cheminLePlusCourt(a,posx, posy,posxgoal,posygoal);
    }

    public static List<int[]> trouverChemin(Map a,int posx, int posy, int posxgoal, int posygoal, List<int[]> chemin) {
        // Si on atteint la position cible, retourne le chemin
        if (posx == posxgoal && posy == posygoal) {
            return new ArrayList<>(chemin);
        }

        // Marquer la position actuelle comme visitée
        AlgoDéplacement.a[posx][posy] = 1;

        List<int[]> meilleurChemin = null;

        // Explorer chaque direction
        if (left(posx, posy)) {
            chemin.add(new int[]{posx, posy - 1});
            List<int[]> cheminPossible = trouverChemin(a,posx, posy - 1, posxgoal, posygoal, chemin);
            chemin.remove(chemin.size() - 1); // Retirer la position après l'exploration
            System.out.println("Exploration : (" + posx + ", " + posy + ")");

            meilleurChemin = comparerChemins(meilleurChemin, cheminPossible);
        }

        if (right(posx, posy)) {
            chemin.add(new int[]{posx, posy + 1});
            List<int[]> cheminPossible = trouverChemin(a,posx, posy + 1, posxgoal, posygoal, chemin);
            chemin.remove(chemin.size() - 1);
            System.out.println("Exploration : (" + posx + ", " + posy + ")");

            meilleurChemin = comparerChemins(meilleurChemin, cheminPossible);
        }

        if (top(posx, posy)) {
            chemin.add(new int[]{posx + 1, posy});
            List<int[]> cheminPossible = trouverChemin(a,posx + 1, posy, posxgoal, posygoal, chemin);
            chemin.remove(chemin.size() - 1);
            System.out.println("Exploration : (" + posx + ", " + posy + ")");

            meilleurChemin = comparerChemins(meilleurChemin, cheminPossible);
        }

        if (bottom(posx, posy)) {
            chemin.add(new int[]{posx - 1, posy});
            List<int[]> cheminPossible = trouverChemin(a,posx - 1, posy, posxgoal, posygoal, chemin);
            chemin.remove(chemin.size() - 1);
            System.out.println("Exploration : (" + posx + ", " + posy + ")");

            meilleurChemin = comparerChemins(meilleurChemin, cheminPossible);
        }
        if (!left(posx, posy) && !right(posx, posy) && !top(posx, posy) && !bottom(posx, posy)) {
            return null; // Aucun chemin possible depuis cette position
        }
        

        // Restaurer la position actuelle
        AlgoDéplacement.a[posx][posy] = 0;
        System.out.println("Exploration : (" + posx + ", " + posy + ")");

        return meilleurChemin;
    }

    public static List<int[]> comparerChemins(List<int[]> chemin1, List<int[]> chemin2) {
        if (chemin1 == null) return chemin2;
        if (chemin2 == null) return chemin1;
        return chemin1.size() <= chemin2.size() ? chemin1 : chemin2;
    }

    
}

