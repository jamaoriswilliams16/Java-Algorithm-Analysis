import java.util.Random;

public class PerformanceDriver {

    public static void main(String[] args) {

        int[] sizes = {
                100,
                1000,
                10000,
                100000,
                1000000
        };

        for (int size : sizes) {

            int[] arr =
                    new Random()
                            .ints(size, 1, 1000)
                            .toArray();

            long start =
                    System.nanoTime();

            MergeSort.sort(
                    arr,
                    0,
                    arr.length - 1);

            long end =
                    System.nanoTime();

            System.out.printf(
                    "Size %d: %.3f ms%n",
                    size,
                    (end - start)
                            / 1000000.0);
        }
    }
}