public class Thread_49 {
    public static void main(String[] args) throws  InterruptedException{
//        System.out.println("main thread started");
//        DownloadThread t1=new DownloadThread();
//        t1.start();
//        t1.join();
//        System.out.println("main Thread is getting completed");

        Thread exportThread = new DataExporter();
        exportThread.start();

        Thread.sleep(2200);
        System.out.println("User clicked Cancel!");
        exportThread.interrupt();



    }
}

class MyThready extends Thread{
    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                    Thread.currentThread().getName() + " : " + i
            );

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }

    }
}

class DownloadThread extends  Thread{
    @Override
    public void run() {
        try{
            System.out.println("Downloaing Panchayat");
            Thread.sleep(5000);
        }
        catch (Exception e){

        }
        System.out.println("Panchayat Downloaded");
    }
}


class DataExporter extends  Thread{
    @Override
    public void run() {
       for(int record=0;record<=1000;record++){
           if(Thread.currentThread().isInterrupted()){
               System.out.println("cancellation request generated");
               return;
           }
           try {
               // 2. Simulate exporting a record (also catches interrupt during sleep/wait)
               System.out.println("Exporting record " + record);
               Thread.sleep(500);
           } catch (InterruptedException e) {
               // Restore interrupt status and exit cleanly
               Thread.currentThread().interrupt();
               System.out.println("Export interrupted during sleep at record " + record + ". Cleaning up...");
               return;
           }

       }
        System.out.println("Export completed!");
    }
}



