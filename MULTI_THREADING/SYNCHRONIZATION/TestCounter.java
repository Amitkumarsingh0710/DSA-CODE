package  SYNCHRONIZATION;

class TestCounter {
    public static void main(String[] args) throws InterruptedException{
        Counter c1 = new Counter();
        //Counter c2 = new Counter();

        Synchronization s1 = new Synchronization(c1);
        Synchronization s2 = new Synchronization(c1);
        Synchronization s3 = new Synchronization(c1);
        Synchronization s4 = new Synchronization(c1);

        Thread t1 = new Thread(s1);
        Thread t2 = new Thread(s2);
        Thread t3 = new Thread(s3);
        Thread t4 = new Thread(s4);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
    
        

        System.out.println("The value of count is: "+ c1.getCount());
    }
}
