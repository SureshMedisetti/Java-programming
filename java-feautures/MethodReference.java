import java.util.Arrays;
import java.util.List;

public class MethodReference {

    void print(String s){
        System.out.println(s);
    }
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Suresh","Ramesh","Mahesh","Rajesh","Kamesh");
        MethodReference mr = new MethodReference();
        names.stream()
            .forEach(mr::print);

    }
}
