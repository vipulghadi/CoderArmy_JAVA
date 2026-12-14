public class Generics_27 {
    public static void main(String[] args) {
        //JAVA is types languaage

//        Object str="weepul";
//        String s=(String) str;

        Comment c1=new Comment("weepul");
        Comment c2=new Comment(100);
        Comment c3=new Comment(true);

        String c11=(String) c1.getComment();

        MyNumber<Integer> l=new MyNumber<>(111);
        System.out.println(l.getNum()+100000);

    }
}

class Comment{
    private Object comment;

    public Comment(Object comment) {
        this.comment = comment;
    }

    public Object getComment() {
        return comment;
    }

    public void setComment(Object comment) {
        this.comment = comment;
    }
}


class MyNumber<T>{
    private T num;
    MyNumber(T value){
        this.num=value;
    }

    public T getNum() {
        return num;
    }

    public void setNum(T num) {
        this.num = num;
    }
}