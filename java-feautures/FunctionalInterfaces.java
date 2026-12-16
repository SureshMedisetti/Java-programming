import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaces {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Gopi","Chandu","Gm","Suri");

        Predicate<String> predicate = s -> s.startsWith("G");

        for(String name : names){
            if(predicate.test(name)){
                System.out.println(name);
            }
        }

        Consumer<String> c = name -> System.out.println("Hello! "+name);
        c.accept("Suresh");

        Function<Integer,Integer> f = num -> num*num;
        System.out.println(f.apply(4));

        Supplier<String> s = () -> "My name is Suresh";
        System.out.println(s.get());
    }
}
