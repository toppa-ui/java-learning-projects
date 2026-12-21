public class Vehicle {
  protected String brand="Toyota";

  public void honk(){
      System.out.println("Beep");
  }

  static class Truck extends Vehicle{
      private int loadCapacity=5000;
  }


  public static  void main(String[] args) {
      Vehicle t1=new Vehicle();
      Truck t2=new Truck();
      t1.honk();
      System.out.println(t2.brand);
      System.out.println( t2.loadCapacity);
  }
}
