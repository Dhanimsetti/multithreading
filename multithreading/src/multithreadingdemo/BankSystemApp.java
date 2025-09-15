package multithreadingdemo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankSystemApp {
    public static void main(String[] args){
        ExecutorService executor=Executors.newFixedThreadPool(3);
        executor.execute(new BankTask("Fraud Detection",Thread.MAX_PRIORITY));
        executor.execute(new BankTask("Transaction Validation",Thread.MAX_PRIORITY));
        executor.execute(new BankTask("Balance Update",Thread.NORM_PRIORITY));
        executor.execute(new BankTask("Account Notification",Thread.NORM_PRIORITY));
        executor.execute(new BankTask("Logging",Thread.MIN_PRIORITY));
        executor.execute(new BankTask("Report Generation",Thread.MIN_PRIORITY));
        executor.execute(new BankTask("Analytics",Thread.MIN_PRIORITY));
        executor.shutdown();
    }
}
