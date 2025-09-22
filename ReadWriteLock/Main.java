/*package ReadWriteLock;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class StampedLockOptimistic.Main {
    public static void main(String args[]){
        ReadWriteLock lock = new ReentrantReadWriteLock();
        StampedLockOptimistic.SharedResource resource = new StampedLockOptimistic.SharedResource();

        Thread t1 = new Thread(()->{
            resource.producer(lock);
        });

        Thread t2 = new Thread(()->{
            resource.producer(lock);
        });

        StampedLockOptimistic.SharedResource resource1 = new StampedLockOptimistic.SharedResource();
        Thread t3 = new Thread(()->{
            resource1.consume(lock);
        });

        t1.start();
        t2.start();
        t3.start();
    }
}*/
