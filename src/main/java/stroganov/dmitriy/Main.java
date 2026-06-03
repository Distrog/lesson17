package stroganov.dmitriy;

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicLong;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите начальное значение: ");
        long initialValue = scanner.nextLong();

        AtomicLong value = new AtomicLong(initialValue);

        AtomicLong incrementCounter = new AtomicLong(0);
        AtomicLong decrementCounter = new AtomicLong(0);

        Runnable incrementRunnable = ()->{
            while(incrementCounter.get()<=2_500_000){
                value.getAndIncrement();
                incrementCounter.incrementAndGet();
            }
            return;
        };

        Runnable decrementRunnable = ()->{
            while(decrementCounter.get()<=3_200_000){
                value.getAndDecrement();
                decrementCounter.incrementAndGet();
            }
            return;
        };

        Thread thread1 = new Thread(incrementRunnable);
        Thread thread2 = new Thread(incrementRunnable);
        Thread thread3 = new Thread(incrementRunnable);

        Thread thread4 = new Thread(decrementRunnable);
        Thread thread5 = new Thread(decrementRunnable);
        Thread thread6 = new Thread(decrementRunnable);

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
        thread6.start();

        try{
            thread1.join();
            thread2.join();
            thread3.join();
            thread4.join();
            thread5.join();
            thread6.join();
        } catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println(value);

    }
}