public class StaticFinal_15 {
    public static void main(String[] args) {
//        Student s1=new Student("vipul");
//        Student s2=new Student("Ram");
//        final double PI_VALUE =3.14f;

        Child c=new Child();
        Integer a=null;

    }
}

class Student{
    static String collegeName;
    String name;

    Student(String name){
        System.out.println(Student.collegeName);
         this.name=name;
    }
    static {
        System.out.println("init static block");
        collegeName="KV";

    }
}

class Parent{
    static String name;

    static {
        System.out.println("parent static");
        name="kaleen";
    }

}
class Child extends Parent{
    static String child;
    static {
        System.out.println("child static");
        child="munna";
    }
}