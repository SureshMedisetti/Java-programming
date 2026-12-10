import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,3,6,8,3,2,5,9);

        Stream<Integer> sortedValues = nums.stream()
                                            .filter(n -> n%2 == 0)
                                            .sorted();
        sortedValues.forEach(n -> System.out.println(n));
    }
}
