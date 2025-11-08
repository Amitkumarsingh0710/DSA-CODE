package  SYNCHRONIZATION;

class Synchronization implements  Runnable{
    private final Counter counter;

    Synchronization(Counter counter){
        this.counter = counter;
    }

    @Override
    public void run(){
        for(int i=0;i<1000;i++){
            counter.incrementCount();
        }
       
    }
}
