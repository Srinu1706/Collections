package Assignments;
//class thred extends Thread{
//
//}
public class Multi01 {
    public static void main(String[] args)  {
        Thread t1=new Thread(()->{
            for (int i =0;i<=10;i++) {
                System.out.println("Thread -1 " + i);

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        }
        );
        Thread t2=new Thread(()->{
            for (int i =11;i<=20;i++) {
                System.out.println("Thread -2 " + i);

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        } ,"Rondo Thread"
        );

       t2.start();
       try {
           t2.join();
       }
       catch (InterruptedException e){
           e.printStackTrace();
       }
       t1.start();

        System.out.println(Thread.currentThread().getName());
    }
}
