package StampedLockOptimistic;

import java.util.concurrent.locks.StampedLock;

public class SharedResource {

    int a=10;
    StampedLock lock = new StampedLock();

    public void producer(){
        long stamp = lock.tryOptimisticRead();
        try{
           System.out.println("Taken Optimistic Lock");
            a=11;
           Thread.sleep(6000);
           if(lock.validate(stamp)){
               System.out.println("Updated a value successfully");
           }else{
               System.out.println("Rollback");
               a=10;
           }
        }catch (Exception e){
        }
    }

    public void consume(){
        long stamp = lock.writeLock();
        System.out.println("Write Lock acquired by: "+ Thread.currentThread().getName());
        try{
            System.out.println("Performing Work");
            a=9;
        }
        finally {
            lock.unlockWrite(stamp);
            System.out.println("Write Locks released by: "+ Thread.currentThread().getName());
        }
    }



}