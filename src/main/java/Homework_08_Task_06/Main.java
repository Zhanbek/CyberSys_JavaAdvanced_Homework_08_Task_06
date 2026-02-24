package Homework_08_Task_06;

public class Main {

    public static void main(String[] args) {

        FirstResource firstResource = new FirstResource();
        SecondResource secondResource = new SecondResource();

        Thread t1 = new Thread(() -> firstResource.work(secondResource), "T1");
        Thread t2 = new Thread(() -> firstResource.work(secondResource), "T2");
        
        t1.start();
        t2.start();
    }
}