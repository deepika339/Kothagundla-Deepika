import java.util.LinkedHashMap;
import java.util.Map;

public class Problem4 {
    public static void main(String[] args) {

        int[] numbers = {1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30};

        Map<Integer, Integer> result = new LinkedHashMap<>();

        for (int i = 1; i <= 9; i++) {
            int total = 0;

            for (int num : numbers) {
                if (num % i == 0) {
                    total++;
                }
            }
            result.put(i, total);
        }

        System.out.println(result);
    }
}
