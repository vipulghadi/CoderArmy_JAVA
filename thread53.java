import java.util.concurrent.locks.ReentrantLock;

public class thread53 {
    public static void main(String[] args) throws InterruptedException {
        ReentralDemo demo=new ReentralDemo();
        Thread t1=new Thread(()->{
            demo.method1();
        });
        Thread t2=new Thread(()->{
            demo.method1();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

    }
}

class ReentralDemo{
    ReentrantLock lock=new ReentrantLock();

    void method1(){
        lock.lock();
        try{
            System.out.println("IN method 1");
            method2();

        }
        catch (Exception e){

        }
        finally {
            lock.unlock();
        }
    }

    void method2(){
        lock.lock();
        try{
            System.out.println("IN method 2");
        }
        catch (Exception e){

        }
        finally {
            lock.unlock();
        }
    }

}
