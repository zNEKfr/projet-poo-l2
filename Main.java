public class Main {
    public static void main(String[] args) {
        int[][] map = {
            {0, 1, 0, 0},
            {0, 1, 0, 1},
            {0, 0, 0, 1},
            {1, 1, 0, 0}
        };

        AlgoDéplacement algo = new AlgoDéplacement(map);
        List<int[]> chemin = algo.cheminLePlusCourt(0, 0, 3, 3);

        if (chemin.isEmpty()) {
            System.out.println("Aucun chemin trouvé !");
        } else {
            System.out.println("Chemin le plus court :");
            for (int[] position : chemin) {
                System.out.println("(" + position[0] + ", " + position[1] + ")");
            }
        }
    }
}
