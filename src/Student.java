public class Student {
    private static String name;
    private static int age;

    public Student(String name,int age) {
        this.name = name;
        this.age = age;
    }
        public static String getName(){
            return name;
        }
        public void setName(){
        this.name=name;
    }
    public static int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age=age;
    }


public static void main(String[] args){
        Student s1=new Student("Thandi", 20);
    s1.setAge(21);
        System.out.print("your name is : "+ s1.getName() + " age : "+ s1.getAge() );





}



}
