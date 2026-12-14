import java.util.*;

public class Quiz_L30_38 {
    public static void main(String[] args) {
//        List<Integer> l1=new ArrayList<>();
//        l1.add(12);
//        l1.add(13);
//        l1.add(14);
//
//
//ListIterator<Integer>it=l1.listIterator(2);
//        System.out.println(it.hasPrevious());
//while (it.hasPrevious()) {
//    System.out.println("fuck");
//            System.out.println(it.previous());

//        HashMap<StudentX,String>map=new HashMap<>();
//        StudentX s1=new StudentX("weepul",1);
//        StudentX s2=new StudentX("kaleen",1);
//
//        map.put(s1,"good student");
//        map.put(s2,"bad boy");
//
//        System.out.println(map.get(s1));
//        System.out.println(map.get(s2));
String name="wqrf23523534543rgfdhgfdgfdfg";
countCharFreq(name);




    }

    public static void countCharFreq(String s){
        HashMap<Character,Integer> freq=new HashMap<>();

        for (char c:s.toCharArray()){
               freq.put(c, freq.getOrDefault(c,0)+1);
        }
        System.out.println(freq);

    }

}


class StudentX{
    String name;
    int id;

    StudentX(String name, int id){
        this.name=name;
        this.id=id;
    }

    @Override
    public boolean equals(Object other) {
        StudentX s = (StudentX) other;

        return this.id==s.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}