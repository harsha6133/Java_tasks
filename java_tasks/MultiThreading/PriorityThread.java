class mythread extends Thread{
    public void run(){
        System.out.println(Thread.currentThread().getName()+"-"+Thread.currentThread().getPriority());
    }
}
public class PriorityThread {
    public static void main(String[] args) {
        mythread t1=new mythread();
        mythread t2=new mythread();
        mythread t3=new mythread();

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();
        t3.start();


        
    }
    
}
