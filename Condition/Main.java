package Condition;

public class Main {
    public static void main(String args[]){
        SharedResource sharedResource1 = new SharedResource();
        Thread t1 = new Thread(()->{
            for(int i=0;i<2;i++){
                sharedResource1.producer();
            }
        });

        SharedResource sharedResource2 = new SharedResource();
        Thread t2 = new Thread(()->{
            for(int i=0;i<2;i++){
                sharedResource1.consume();
            }
        });

        t1.start();
        t2.start();
    }
}
