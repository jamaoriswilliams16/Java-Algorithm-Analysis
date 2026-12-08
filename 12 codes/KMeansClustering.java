import java.util.Random;

public class KMeansClustering {

    public static void main(String[] args) {

        Random rand =
                new Random();

        double[][] points =
                new double[10][2];

        for (int i = 0; i < 10; i++) {

            points[i][0] =
                    rand.nextInt(100);

            points[i][1] =
                    rand.nextInt(100);
        }

        System.out.println(
                "Generated 10 points");

        for (double[] p : points)

            System.out.println(
                    p[0] + " , " + p[1]);
    }
}