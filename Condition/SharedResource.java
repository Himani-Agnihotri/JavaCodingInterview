package Condition;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {

    boolean isAvailable = false;
    ReentrantLock lock = new ReentrantLock();
    Condition condition = lock.newCondition();

    public void producer(){
        try{
            lock.lock();
            System.out.println(" Producer Lock acquired by: " + Thread.currentThread().getName());
            if(isAvailable){
                System.out.println("Producer thread is waiting:");
                condition.await();
            }
            isAvailable=true;
            condition.signal();
        }catch (Exception ex){

        }finally {
            lock.unlock();
            System.out.println(" Producer Lock released by: " + Thread.currentThread().getName());
        }
    }

    public void consume(){
        try{
            Thread.sleep(5000);
            lock.lock();
            System.out.println(" Consume Lock acquired by: " + Thread.currentThread().getName());
            condition.await();
            if(!isAvailable){
                System.out.println(" Consume thread is waiting: " + Thread.currentThread().getName());
                condition.await();
            }
            isAvailable=false;
            condition.signal();
        }catch (Exception ex){

        }finally {
            lock.unlock();
            System.out.println(" Producer Lock released by: " + Thread.currentThread().getName());
        }
    }



}