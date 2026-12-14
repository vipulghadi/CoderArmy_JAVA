public class StringPart2_26 {
    public static void main(String[] args) {
//        MyString m= new MyString("weepul","ghadi");
//        String weepul= new String("weepul");
//        weepul.toCharArray();
          new print("weepul");



          //StringBiulder and StringBuffer
    }
}


class print{
  print(String str){
      System.out.println(str);
  }
}

class MyString{
    String value;
    MyString(){
        this.value="";
    }
    MyString(String value){
        this.value=value;
    }

    MyString(String s1, String s2){
        this.value=s1.concat(s2);
    }

    @Override
    public  String toString() {
     return (this.value);
    }
}