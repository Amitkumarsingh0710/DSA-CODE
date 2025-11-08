package  MULTI_THREADING;

//import java.util.*;

public class ThreadCreation extends Thread{
    private final char targetChar;

    public ThreadCreation() {
        this.targetChar = '\0';
    }

    public ThreadCreation(char targetChar){
          this.targetChar = targetChar;
    }

    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName() +" started:\n");
        for(int i=0;i<=100;i++){
           System.out.printf("%d--%c ",i ,this.targetChar);
        }
        System.out.println("Task completion"+ this.targetChar +"\n");
        System.out.printf("Thread Name which is now dead: %s\n",Thread.currentThread().getName());
    }
}
