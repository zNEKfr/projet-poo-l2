import java.util.ArrayList;
import java.util.List;

public class AlgoDéplacement {

    int[][] a;

    public AlgoDéplacement(int[][] a) {
        this.a = new int[a.length][a.length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                this.a[i][j] = a[i][j];
            }
        }
    }

    public boolean left(int i, int k) {
        return k > 0 && a[i][k - 1] == 0;
    }

    public boolean right(int i, int k) {
        return k + 1 < a[i].length && a[i][k + 1] == 0;
    }

    public boolean top(int i, int k) {
        return i + 1 < a.length && a[i + 1][k] == 0;
    }

    public boolean bottom(int i, int k) {
        return i > 0 && a[i - 1][k] == 0;
    }

    public List<int[]> cheminLePlusCourt(int posx, int posy, int posxgoal, int posygoal) {
        List<int[]> chemin = new ArrayList<>();
        chemin.add(new int[]{posx, posy}); 
        List<int[]> meilleurChemin = trouverChemin(posx, posy, posxgoal, posygoal, chemin);
        return meilleurChemin != null ? meilleurChemin : new ArrayList<>(); 
    }

    private List<int[]> trouverChemin(int posx, int posy, int posxgoal, int posygoal, List<int[]> chemin) {
        // Si on atteint la position cible, retourne le chemin
        if (posx == posxgoal && posy == posygoal) {
            return new ArrayList<>(chemin);
        }

        // Marquer la position actuelle comme visitée
        a[posx][posy] = 1;

        List<int[]> meilleurChemin = null;

        // Explorer chaque direction
        if (left(posx, posy)) {
            chemin.add(new int[]{posx, posy - 1});
            List<int[]> cheminPossible = trouverChemin(posx, posy - 1, posxgoal, posygoal, chemin);
            chemin.remove(chemin.size() - 1); // Retirer la position après l'exploration

            meilleurChemin = comparerChemins(meilleurChemin, cheminPossible);
        }

        if (right(posx, posy)) {
            chemin.add(new int[]{posx, posy + 1});
            List<int[]> cheminPossible = trouverChemin(posx, posy + 1, posxgoal, posygoal, chemin);
            chemin.remove(chemin.size() - 1);

            meilleurChemin = comparerChemins(meilleurChemin, cheminPossible);
        }

        if (top(posx, posy)) {
            chemin.add(new int[]{posx + 1, posy});
            List<int[]> cheminPossible = trouverChemin(posx + 1, posy, posxgoal, posygoal, chemin);
            chemin.remove(chemin.size() - 1);

            meilleurChemin = comparerChemins(meilleurChemin, cheminPossible);
        }

        if (bottom(posx, posy)) {
            chemin.add(new int[]{posx - 1, posy});
            List<int[]> cheminPossible = trouverChemin(posx - 1, posy, posxgoal, posygoal, chemin);
            chemin.remove(chemin.size() - 1);

            meilleurChemin = comparerChemins(meilleurChemin, cheminPossible);
        }

        // Restaurer la position actuelle
        a[posx][posy] = 0;

        return meilleurChemin;
    }

    private List<int[]> comparerChemins(List<int[]> chemin1, List<int[]> chemin2) {
        if (chemin1 == null) return chemin2;
        if (chemin2 == null) return chemin1;
        return chemin1.size() <= chemin2.size() ? chemin1 : chemin2;
    }

    
}
