public class MultilayerPerceptron {

    static double sigmoid(double x) {

        return 1 /
                (1 + Math.exp(-x));
    }

    public static void main(String[] args) {

        double input = 0.5;

        double weight = 0.8;

        double output =
                sigmoid(input *
                        weight);

        System.out.println(
                "Output = " +
                        output);
    }
}