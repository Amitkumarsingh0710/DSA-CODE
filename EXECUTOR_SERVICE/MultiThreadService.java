package EXECUTOR_SERVICE;

import java.util.concurrent.Callable;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;

public class MultiThreadService implements  Callable<Integer>{
    //private final String name;
    private final int val;

    public MultiThreadService(int val){
        this.val = val;
        //this.calFactorial(val);
    }
    
    @Override
    public Integer call() throws InterruptedException{
        Thread.sleep(5000);

        int fact = 1;
        for(int i=1;i<=this.val;i++){
            fact*=i;
        }
        return fact;
    }
}
