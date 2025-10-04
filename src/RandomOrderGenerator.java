import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

    public class RandomOrderGenerator {

        public static int[] getRandomOrder(int outputLength) {
            List<Integer> range = new ArrayList<>();
            for (int i = 1; i <= outputLength; i++) {
                range.add(i);
            }
            Collections.shuffle(range);
            int[] outputArray = new int[outputLength];
            for (int i = 0; i < outputLength; i++) {
                outputArray[i] = range.get(i);
            }
            return outputArray;
        }

        // 只是示例，可以删掉
        public static void main(String[] args) {
            int[] randomOrder = RandomOrderGenerator.getRandomOrder(10);
            for (int i : randomOrder) {
                System.out.print(i + " ");
            }
        }
    }

}
