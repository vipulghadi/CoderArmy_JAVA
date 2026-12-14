

public class Thread_51 {
    public static void main(String[] args) throws InterruptedException {

//        BankAccount account=new BankAccount();
//        Thread t1=new Thread(()->{
//            account.deposite(10000);
//        });
//        Thread t2=new Thread(()->{
//            account.withdraw(30000);
//        });
//
//        t1.start();
//        t2.start();
//
//        t1.join();
//        t2.join();
//
//        System.out.println(account.balance);
//
//        ShareBuffer share=new ShareBuffer();
//        Thread producer=new Thread(()->{
//            try{
//                for(int i=1;i<=5;i++){
//                    share.produce(i);
//                }
//            }
//            catch (InterruptedException e){
//
//            }
//
//
//        });
//
//        Thread consumer=new Thread(()->{
//            try{
//            share.consume();}
//            catch (InterruptedException e){
//
//            }
//        });
//
//        producer.start();
//        consumer.start();
//        producer.join();
//        consumer.join();

        SBIBank sbi=new SBIBank();
        SBIAccount weepulAcc=new SBIAccount("Weepul",1000);
        SBIAccount akashAcc=new SBIAccount("Akash",1000);

        Thread t1=new Thread(()->{
            sbi.trasferMoney(weepulAcc,akashAcc,500);
            sbi.trasferMoney(weepulAcc,akashAcc,500);
        });

        Thread t2=new Thread(()->{
            sbi.trasferMoney(akashAcc,weepulAcc,500);
            sbi.trasferMoney(akashAcc,weepulAcc,500);
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();





}
}

 class Counter{
    public int counter=0;

    synchronized  void increament(){
        counter++;
    }
    void getCoount(){
        System.out.println(counter);
    }
 }




 class BankAccount{
    int balance=10000;

     synchronized  void deposite(int money){
        this.balance+=money;
    }
    synchronized  void withdraw(int money){
        if(this.balance>=money){
            System.out.println("withdrawing money");
            this.balance-=money;
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
 }

 class ShareBuffer{
    int data=0;
    boolean isPresent=false;

    synchronized  void produce(int value) throws InterruptedException{
         while(isPresent){
             wait();
         }
        System.out.println("Adding data:"+value);
         this.data=value;
         this.isPresent=true;
         notify();
    }
    synchronized void consume() throws InterruptedException{
        for(int i=1;i<=5;i++){
            while (!isPresent){
                wait();
            }
            System.out.println("consuming data:"+this.data);
            this.isPresent=false;
            notify();
        }
        }

 }

 class SBIAccount{
    String name;
    long balance;

    SBIAccount(String name,long balance){
        System.out.println("In SBI Account");
        this.name=name;
        this.balance=balance;
        System.out.println("Account created for:"+name);
    }
 }
 class SBIBank{

     void trasferMoney(SBIAccount from,SBIAccount to,long amount){
        if(from.balance<amount){
            System.out.println("Insufficient balance to transfer");
        }
        else{
            synchronized (from){
                synchronized (to){
                    from.balance-=amount;
                    System.out.println("Deducating amount "+amount+" from "+from.name);
                    to.balance+=amount;
                    System.out.println("Adding money"+amount+" to"+to.name);
                }
            }
        }
    }
 }