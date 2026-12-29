class Counter{
private int count=0;
public synchronized void increment(){
count++;
}
public int getCount(){
return count;
}
}
class MyThread extends Thread{
MyThread(String n){
super(n);
}
@Override
public void run(){
try{
for(int i=1;i<=3;i++){
System.out.println(getName()+" : "+i);
Thread.sleep(500);
}
}catch(InterruptedException e){
System.out.println(e.getMessage());
}
}
}
class MyTask implements Runnable{
@Override
public void run(){
System.out.println("Runnable Thread: "+Thread.currentThread().getName());
}
}
public class Main3{
public static void main(String[] args)throws InterruptedException{
MyThread t1=new MyThread("Thread-1");
MyThread t2=new MyThread("Thread-2");
t1.setPriority(Thread.MAX_PRIORITY);
t2.setPriority(Thread.MIN_PRIORITY);
t1.start();
t2.start();
t1.join();
t2.join();
Thread t3=new Thread(new MyTask(),"Thread-3");
t3.start();
t3.join();
Counter c=new Counter();
Runnable task=()->{
for(int i=0;i<1000;i++){
c.increment();
}
};
Thread t4=new Thread(task);
Thread t5=new Thread(task);
t4.start();
t5.start();
t4.join();
t5.join();
System.out.println("Count: "+c.getCount());
System.out.println("Thread-1 Alive: "+t1.isAlive());
}
}