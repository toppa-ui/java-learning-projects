public class Car {
    static String model;
    static int year;
    public Car(String model, int year){
        this.model= model;
        this.year= year;
    }

    public static void display(){
        System.out.println(model+year);
    }
    public static void main(String[] args){
        Car c1= new Car("Toyta", 2027);
        c1.display();

    }
}