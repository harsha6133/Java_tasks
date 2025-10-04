class Display{
    public synchronized void wish(String name){
        for(int i=0;i<5;i++){
            System.out.print("good morning ");
            // try{
            //     // Thread.sleep(3000);
            // }
            // catch(InterruptedException e){}
            System.out.println(name);
        }
    }

}
class mythread extends Thread{
    Display d;
    String name;
    public mythread(Display d,String name){
        this.d=d;
        this.name=name;
    }

    public void run(){
        d.wish(name);
    }
}
public class SynchronizedEx {
    public static void main(String[] args) {
        
        Display d1=new Display();

        mythread t1=new mythread(d1,"Harsha");
        mythread t2=new mythread(d1, "Vardhan");

        t1.start();
        t2.start();
    }
    
}
