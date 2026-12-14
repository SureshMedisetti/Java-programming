package oops;

import java.util.ArrayList;
import java.util.List;

class Product{
    private int id;
    private String name;
    private double price;
    private int availableStock;
    public Product(int id, String name, double price, int availableStock){
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (availableStock < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.id=id;
        this.name=name;
        this.price=price;
        this.availableStock=availableStock;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public int getAvailableStock(){
        return availableStock;
    }
    public void reduceStock(int quantity){
        if(quantity > availableStock){
            throw new InsufficientStockException(name,quantity,availableStock);
        }
        availableStock -= quantity;
    }
    @Override
    public String toString(){
        return String.format("Product[id=%d, name=%s, price=%.2f, stock=%d]",id,name,price,availableStock);
    }
}
class CartItem{
    private final Product product;
    private int quantity;

    public CartItem(Product product,int quantity){
        this.product=product;
        this.quantity=quantity;
    }
    public Product getProduct(){
        return product;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }
    public double getSubtotal(){
        return product.getPrice()*quantity;
    }
    @Override
    public String toString(){
        return String.format("%-12s x %-3d @ %9.2f = %10.2f",product.getName(), quantity, product.getPrice(), getSubtotal());
    }
}
class ShoppingCart{
    private static final double DISCOUNT_TIER_1_MIN =1000;
    private static final double DISCOUNT_TIER_2_MIN =5000;
    private static final double DISCOUNT_TIER_1_RATE =0.05;
    private static final double DISCOUNT_TIER_2_RATE =0.10;
    private static final double TAX_RATE = 0.18;

    private final List<CartItem> items = new ArrayList<>();
    public void addItem(Product product, int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("quantity must be at least 1");
        }
        CartItem existing = findItem(product.getId());
        int alreadyInCart = (existing == null)?0:existing.getQuantity();
        int newTotal = alreadyInCart + quantity;

        if(newTotal > product.getAvailableStock()){
            throw new InsufficientStockException(product.getName(), newTotal, product.getAvailableStock());
        }
        if(existing == null){
            items.add(new CartItem(product, quantity));
        }else{
            existing.setQuantity(newTotal);
        }
    }
    public boolean removeItem(int productId){
        CartItem item = findItem(productId);
        if(item == null){
            return false;
        }
        items.remove(item);
        return true;
    }
    public void updateItem(int productId, int newQuantity){
        CartItem item = findItem(productId);
        if(item == null){
            throw new IllegalArgumentException("Product "+productId+" is not in the cart");
        }
        if(newQuantity < 0){
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if(newQuantity == 0){
            items.remove(item);
            return;
        }
        if(newQuantity > item.getProduct().getAvailableStock()){
            throw new InsufficientStockException(item.getProduct().getName(), newQuantity, item.getProduct().getAvailableStock());
        }
        item.setQuantity(newQuantity);
    }
    public double calculateSubtotal(){
        double subtotal = 0;
        for(CartItem item : items){
            subtotal += item.getSubtotal();
        }
        return subtotal;
    }
    public double calculateDiscount(){
        double subtotal = calculateSubtotal();
        if(subtotal >= DISCOUNT_TIER_2_MIN){
            return subtotal*DISCOUNT_TIER_2_RATE;
        }
        if(subtotal >= DISCOUNT_TIER_1_MIN){
            return subtotal*DISCOUNT_TIER_1_RATE;
        }
        return 0;
    }
    public double calculateTax(){
        return (calculateSubtotal()-calculateDiscount())*TAX_RATE;
    }
    public double calculateFinalAmount(){
        return calculateSubtotal() - calculateDiscount() + calculateTax();
    }
    public boolean isEmpty(){
        return items.isEmpty();
    }
    public List<CartItem> getItems(){
        return new ArrayList<>(items);
    }
    public void checkout(){
        if(items.isEmpty()){
            throw new IllegalStateException("Cart is empty");
        }
        for(CartItem item : items){
            if(item.getQuantity()>item.getProduct().getAvailableStock()){
                throw new InsufficientStockException(item.getProduct().getName(), item.getQuantity(), item.getProduct().getAvailableStock());
            }
        }
        for(CartItem item:items){
            item.getProduct().reduceStock(item.getQuantity());
        }
        items.clear();
    }
    public CartItem findItem(int productId){
        for (CartItem item : items){
            if(item.getProduct().getId() == productId){
                return item;
            }
        }
        return null;
    }
    public void printBill(){
        System.out.println("----------------------CART--------------------");
        if(items.isEmpty()){
            System.out.println("Cart is empty");
        }
        for(CartItem item:items){
            System.out.println(item);
        }
        System.out.println("----------------------------------------------");
        System.out.printf("%-30s %10.2f%n", "Subtotal:", calculateSubtotal());
        System.out.printf("%-30s %10.2f%n", "Discount:", 0.0 - calculateDiscount());
        System.out.printf("%-30s %10.2f%n", "Tax (18%):", calculateTax());
        System.out.printf("%-30s %10.2f%n", "Final payable amount:", calculateFinalAmount());
        System.out.println("----------------------------------------------");
    }
}
class Customer{
    private int id;
    private String name;
    private final ShoppingCart cart = new ShoppingCart();

    public Customer(int id, String name){
        this.id=id;
        this.name=name;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public ShoppingCart getCart(){
        return cart;
    }
    @Override
    public String toString() {
        return "Customer[id=" + id + ", name=" + name + "]";
    }
}
class InsufficientStockException extends RuntimeException{
    public InsufficientStockException(String productName, int requested, int available){
        super("Requested " + requested + "X" + productName +" in cart, but only " + available + " available in stock");
    }
}
public class CartSystem {
    public static void main(String[] args) {
          Product laptop = new Product(1, "Laptop", 45000, 3);
        Product mouse = new Product(2, "Mouse", 500, 10);
        Product keyboard = new Product(3, "Keyboard", 1200, 5);

        Customer customer = new Customer(101, "John");
        ShoppingCart cart = customer.getCart();
        System.out.println("Shopping for: " + customer + "\n");

        cart.addItem(laptop, 1);
        cart.addItem(mouse, 2);
        cart.addItem(keyboard, 1);
        System.out.println("After adding items:");
        cart.printBill();

        System.out.println("\nTrying to add 3 more laptops (1 already in cart, stock is 3):");
        try {
            cart.addItem(laptop, 3);
        } catch (InsufficientStockException e) {
            System.out.println("Rejected -> " + e.getMessage());
        }

        System.out.println("\nUpdating mouse quantity to 4:");
        cart.updateItem(2, 4);
        cart.printBill();

        System.out.println("\nUpdating mouse quantity to 50:");
        try {
            cart.updateItem(2, 50);
        } catch (InsufficientStockException e) {
            System.out.println("Rejected -> " + e.getMessage());
        }

        System.out.println("\nRemoving keyboard:");
        cart.removeItem(3);
        cart.printBill();

        ShoppingCart small = new Customer(102, "Ravi").getCart();
        small.addItem(mouse, 1);
        System.out.println("\nSmall cart (below discount threshold):");
        small.printBill();

        System.out.println("\nCheckout for " + customer.getName() + "...");
        cart.checkout();
        System.out.println("Cart empty after checkout? " + cart.isEmpty());
        System.out.println(laptop);
        System.out.println(mouse);
    }
}
