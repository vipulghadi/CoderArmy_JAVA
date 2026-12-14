import java.util.function.Predicate;

public class Lecture37 {
    public static void main(String[] args) {
  MyInterface obj=new MyInterface() {
      @Override
      public void check(){
          System.out.println("Checking Brooooo");
      }
  };
        Predicate<Integer>filterPassed=(marks)->marks>=35;
        if(filterPassed.test(100)){
            System.out.println("PASSED");
        }
    }
}

@FunctionalInterface
interface MyInterface{
    void check();
}
