package Homework_08_Task_06;

class FirstResource {

    public void work(SecondResource secondResource) {
        synchronized (this) {
            System.out.println();
            System.out.println("Потік " + Thread.currentThread().getName() +
                    " захопив ресурс класу FirstResource");

            synchronized (secondResource) {
                System.out.println("Потік " + Thread.currentThread().getName() +
                       " захопив ресурс класу SecondResource");

                System.out.println("Виконується безпечна робота!");
            }
        }
    }
}