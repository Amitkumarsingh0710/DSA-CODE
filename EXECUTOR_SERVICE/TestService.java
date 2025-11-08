package EXECUTOR_SERVICE;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class TestService {
    public static void main(String[] args) throws ExecutionException , InterruptedException,TimeoutException{

        //ONLY CREATED THE THREAD POOL OF 2 THREADS-------->
        ExecutorService service = Executors.newFixedThreadPool(2);

        //CREATION OF THE TASK----------->
        MultiThreadService task1 = new MultiThreadService(5);
        MultiThreadService task2 = new MultiThreadService(8);
        MultiThreadService task3 = new MultiThreadService(4);

        //SUBMISSIKON OF THE TAS AND WAITING FOR RESULT TO COME
        Future<Integer> res1 = service.submit(task1);
        Future<Integer> res2 = service.submit(task2);
        Future<Integer> res3 = service.submit(task3);


         //service.shutdown();

        //  if(!service.awaitTermination(7000, TimeUnit.MILLISECONDS)){
        //     System.out.println("Now no more service will be provided for multi-tasking ");
        //     service.shutdownNow();
        // }


       
        // try {
        //     System.out.println("Result 1 is: \n"+res1.get(5000, TimeUnit.MILLISECONDS));
        // } catch (Exception e) {
        //      System.out.println("Now no more service will be provided for multi-tasking "+ e.getMessage());
        // }

        // try {
        //     //System.out.println("Result 2 is: \n"+res2.get(4000, TimeUnit.MILLISECONDS));
        // } catch (Exception e) {
        //      System.out.println("Now no more service will be provided for multi-tasking "+ e.getMessage());
        // }

        // try {
        //     System.out.println("Result 3 is: \n"+res3.get(5000, TimeUnit.MILLISECONDS));
        // } catch (Exception e) {
        //      System.out.println("Now no more service will be provided for multi-tasking "+ e.getMessage());
        // }
        

         //PRINTING THE RESULTS------->
         System.out.println("Result 2 is: \n"+res2.get(4000, TimeUnit.MILLISECONDS));
         System.out.println("Result 2 is: \n"+res2.get(4000, TimeUnit.MILLISECONDS));
         System.out.println("Result 3 is: \n"+res3.get(5000, TimeUnit.MILLISECONDS));

        service.shutdown();

        // if(!service.awaitTermination(7000, TimeUnit.MILLISECONDS)){
        //     System.out.println("Now no more service will be provided for multi-tasking ");
        //     service.shutdownNow();
        // }
    }
}
