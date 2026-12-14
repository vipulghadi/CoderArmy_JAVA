import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lecture36 {
    public static void main(String[] args) {
    Vendor v1=new Vendor("weepul",200);
    Vendor v2=new Vendor("kaleen",10);
    Vendor v3=new Vendor("munna",199);

    List<Vendor> list=new ArrayList<>();
    list.add(v1);
    list.add(v2);
    list.add(v3);

    Collections.sort(list);
        System.out.println(list);
    }
}

class Vendor implements Comparable<Vendor>{
    String name;
    int marks;

    Vendor(String name,int marks){
        this.name=name;
        this.marks=marks;
    }

    @Override
    public int compareTo(Vendor other) {
        return Integer.compare(this.marks,other.marks);
    }
}