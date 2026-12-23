import java.nio.file.*;
import java.util.*;

public class MostAdaptable {

    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Path.of("roster.csv"));

        // Give each player an index
        List<String> players = new ArrayList<>();
        for (String line : lines) {
            String[] jersey = line.split(",");
            if (!players.contains(jersey[0])) players.add(jersey[0]);
            if (!players.contains(jersey[1])) players.add(jersey[1]);
        }

        // matrix with "distances" that represent friction values
        int n = players.size();
        double[][] friction = new double[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(friction[i], Double.POSITIVE_INFINITY);
            friction[i][i] = 0;
        }

        // Load the friction values
        for (String line : lines) {
            String[] p = line.split(",");
            int a = players.indexOf(p[0]); //uses the name in the friction value to find the index in players
            int b = players.indexOf(p[1]);
            double rawFriction = Double.parseDouble(p[2]);
            friction[a][b] = rawFriction;
            friction[b][a] = rawFriction;
        }

        // check each raw friction value player:player then check if the path is shorter through another
        // if it is lower than change the value for the friction from the rawFriction to the shorter
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    friction[i][j] = Math.min(friction[i][j], friction[i][k] + friction[k][j]);

        // add all the sums and return the player with the lowest total friction
        int mostAdaptable = 0;
        double leastTotalFriction = Double.POSITIVE_INFINITY;
        for (int i = 0; i < n; i++) {
            double totalFriction = Arrays.stream(friction[i]).sum();
            System.out.println(players.get(i) + ": " + totalFriction);
            if (totalFriction < leastTotalFriction) {
                leastTotalFriction = totalFriction;
                mostAdaptable = i;
            }
        }
        System.out.println("Most adaptable: " + players.get(mostAdaptable));
    }
}
