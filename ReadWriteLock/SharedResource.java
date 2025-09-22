/*package ReadWriteLock;

import java.util.concurrent.locks.ReadWriteLock;

public class StampedLockOptimistic.SharedResource {

    boolean isAvailable = false;

    public void producer(ReadWriteLock lock){
        try{
            lock.readLock().lock();
            System.out.println("Read Lock acquired by: " + Thread.currentThread().getName());
            Thread.sleep(5000);
        }catch (Exception exception){

        }
        finally {
            lock.readLock().unlock();
            System.out.println("Read Lock released by: " + Thread.currentThread().getName());
        }
    }

    public void consume(ReadWriteLock lock){
        try{
            lock.writeLock().lock();
            System.out.println("Write Lock acquired by: " + Thread.currentThread().getName());
            isAvailable = true;
            Thread.sleep(5000);
        }catch (Exception exception){

        }
        finally {
            lock.writeLock().unlock();
            System.out.println("Write Lock released by: " + Thread.currentThread().getName());
            isAvailable = false;
        }
    }

}*/