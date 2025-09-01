import java.util.*;
class Thread1 extends Thread{
    public void Run(){
        for(int i=0;i<5;i++){
            System.out.println(i);
            try{
                Thread.sleep(5000);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}
class MyRunnable implements Runnable{
    public void Run(){
        for(int i=0;i<5;i++){
            System.out.println(i);
        }
        try{
            Thread.sleep(5000);
        }
        catch(InterruptedException e){
            System.out.println(e);
        }
    }
}
class Threadexample{
    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        t1.start();
        MyRunnable r = new MyRunnable();
        Thread t2 = new Thread(r);
        t2.start();
    }
}
