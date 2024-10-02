package com.example.kassasystem;

// Observer interface
public interface TotalSumObserver {
    // This method is called whenever the observable (TotalSumSubject) notifies its observers
    void updateTotalSum(double totalSum);
}