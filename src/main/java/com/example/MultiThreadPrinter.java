package com.example;

public class MultiThreadPrinter {
    private static final int MAX_NUMBER = 10;
    private static final Object lock = new Object();
    private static int currentNumber = 1;

    /**
     * Внутренний класс для потока печати четных чисел.
     */
    static class EvenPrinterThread extends Thread {
        @Override
        public void run() {
            while (currentNumber <= MAX_NUMBER) {
                synchronized (lock) {
                    // Ожидание, пока не придет очередь четных чисел
                    while (currentNumber <= MAX_NUMBER && currentNumber % 2 != 0) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    // Печать четного числа
                    if (currentNumber <= MAX_NUMBER) {
                        System.out.println("Четное: " + currentNumber);
                        currentNumber++;
                        lock.notifyAll();
                    }
                }
            }
        }
    }

    /**
     * Внутренний класс для потока печати нечетных чисел.
     */
    static class OddPrinterThread extends Thread {
        @Override
        public void run() {
            while (currentNumber <= MAX_NUMBER) {
                synchronized (lock) {
                    // Ожидание, пока не придет очередь нечетных чисел
                    while (currentNumber <= MAX_NUMBER && currentNumber % 2 == 0) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    // Печать нечетного числа
                    if (currentNumber <= MAX_NUMBER) {
                        System.out.println("Нечетное: " + currentNumber);
                        currentNumber++;
                        lock.notifyAll();
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        EvenPrinterThread evenThread = new EvenPrinterThread();
        OddPrinterThread oddThread = new OddPrinterThread();

        evenThread.start();
        oddThread.start();

        try {
            evenThread.join();
            oddThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
