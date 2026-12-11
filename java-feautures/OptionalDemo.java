import java.util.List;
import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        List<String> names = List.of("Ramu", "Raju", "Karthik", "Balu");
        Optional<String> result = names.stream()
            .filter(n -> n.contains("x"))
            .findFirst();
        System.out.println(result.orElse("Not Found"));
    }
}
