public class Threads_48 {
    public static void main(String[] args) {

//        MyThread t1=new MyThread();
//        t1.run();
//        MyThread2 t2Obj=new MyThread2();
//        Thread t2=new Thread(t2Obj);
//        t2.start();
        Thread t3=new Thread(()->{
            System.out.println("i am t3");
            System.out.println(Thread.currentThread().getId());
        });
        t3.start();

    }
}

class MyThread extends Thread{
    @Override
    public  void run(){
        System.out.println("from thread 1");
    }
}

class MyThread2 implements  Runnable{
    @Override
    public void run(){
        System.out.println("from thread2 ");
    }
}
