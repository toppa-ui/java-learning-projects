abstract class Shape {
    public abstract double area();

    public void describe() {
        System.out.println(" i am a shape ");
    }


    static class Square extends Shape {
        public double area() {
           return 4*4;
        }

        int side = 4;
    }

    static class Circle extends Shape {
        public double area() {
          return Math.PI*2*2;
        }

    }

    public static void main(String[] args) {
        Shape s1 = new Square();
        Shape s2 = new Circle();

        s1.describe();
        System.out.println(s1.area());
        s2.describe();
        System.out.println(s2.area());
       
    }

}