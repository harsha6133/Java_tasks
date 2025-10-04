class mythread extends Thread{
    int limit=10;
    int number=1;
    boolean isEvenTurn = false;
    public synchronized void printOdd(){
        while(number<limit){
            while(isEvenTurn){
                try{
                    wait();
                }
                catch(InterruptedException e){}
            }
            System.out.println("Odd Thread : "+number);
            number++;
            isEvenTurn=true;
            notify();
        }
    }
    public synchronized void printEven(){
        while(number<limit){
            while(!isEvenTurn){
                try{
                    wait();
                }
                catch(InterruptedException e){}
            }
            System.out.println("Even Thread : "+number);
            number++;
            isEvenTurn=false;
            notify();
        }
    }
}
public class OddEven {
    public static void main(String[] args) {
        mythread m=new mythread();
        Thread t1=new Thread(new Runnable() {
            public void run(){
                m.printOdd();
            }
        });
        Thread t2=new Thread(new Runnable() {
            public void run(){
                m.printEven();
            }
        });

        t1.start();
        t2.start();
    }
    
}
