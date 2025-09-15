package multithreadingdemo;
public class BankTask implements Runnable {
    private String taskName;
    private int priority;

    public BankTask(String taskName,int priority){
        this.taskName=taskName;
        this.priority=priority;
    }

    @Override
    public void run(){
        Thread.currentThread().setPriority(priority);
        System.out.println("Executing Task:"+taskName+"| Priority:"+priority+"| Thread:"+Thread.currentThread().getName());
        try{
            Thread.sleep(1000);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}

