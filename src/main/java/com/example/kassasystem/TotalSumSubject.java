package com.example.kassasystem;

import java.util.ArrayList;
import java.util.List;

public class TotalSumSubject {
    private final List<TotalSumObserver> observers = new ArrayList<>();
    private double totalSum = 0.0;

    public void addObserver(TotalSumObserver observer) {
        if (observer != null) {
            observers.add(observer);
            System.out.println("Observer added: " + observer);
        } else {
            System.out.println("Cannot add null observer");
        }
    }

    public void removeObserver(TotalSumObserver observer) {
        if (observers.remove(observer)) {
            System.out.println("Observer removed: " + observer);
        } else {
            System.out.println("Observer not found: " + observer);
        }
    }

    public void setTotalSum(double totalSum) {
        this.totalSum = totalSum;
        notifyObservers();
    }

    public double getTotalSum() {
        return totalSum;
    }

    public void notifyObservers() {
        for (TotalSumObserver observer : observers) {
            System.out.println("Notifying observer: " + observer);
            observer.updateTotalSum(totalSum);
        }
    }
}
