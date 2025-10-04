
class mythread extends Thread{
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("Child Thread : "+Thread.currentThread().getName());
        }
    }
}
public class ThreadEx {
    public static void main(String[] args) {
        Runnable r=new mythread();
        mythread t1=new mythread();
        Thread t2=new Thread(r);
        t1.start();
        t2.start();
        System.out.println(Thread.activeCount());
        for(int i=0;i<10;i++){
            System.out.println("Main Thread : "+Thread.currentThread().getName());
        }
        
    }
    
}
