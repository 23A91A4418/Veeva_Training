package Oops;
class Vehicle{
    Vehicle(String brand){
        System.out.println("Brand:"+brand);
    }
}
class ConstructorChaining extends Vehicle{
    ConstructorChaining(String brand){
        this(brand, 4);
    }
    ConstructorChaining(String brand,int door){
        super(brand);
        System.out.println("Doors:"+door);
    }
    public static void main(String[] args){
         ConstructorChaining c=new ConstructorChaining("Toyota");

    }
}
