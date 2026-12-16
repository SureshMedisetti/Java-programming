sealed class Vehicle permits Bike,Car,Bus
{
}
final class Bike extends Vehicle{
}
non-sealed class Car extends Vehicle{
}
sealed class Bus extends Vehicle permits Truck{
}
final class Truck extends Bus{
    
}
// final class Boat extends Vehicle{
// } gives error
public class Sealed {
    public static void main(String[] args) {
        
    }
}
