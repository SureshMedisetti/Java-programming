import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Transaction{
    int id;
    int price;
    String type;
    
    public Transaction(int id, int price, String type) {
        this.id = id;
        this.price = price;
        this.type = type;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
}

public class StreamExample {
    public static void main(String[] args) {
        List<Transaction> transactions = Arrays.asList(
            new Transaction(6,100,"Grocery"),
            new Transaction(3,60,"Grocery"),
            new Transaction(2,200,"Electronics"),
            new Transaction(4,140,"Electronics"),
            new Transaction(7,70,"Grocery"),
            new Transaction(8,700,"Fashion"),
            new Transaction(1,20,"Grocery")
        );
        
        List<Integer> ids = transactions.stream()
                                        .filter(t -> t.getType().equals("Grocery"))
                                        .sorted(Comparator.comparing(Transaction::getPrice))
                                        .map(Transaction::getId)
                                        .collect(Collectors.toList());
        System.out.println(ids);
    }    
}
