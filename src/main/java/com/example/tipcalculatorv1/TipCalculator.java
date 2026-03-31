package com.example.tipcalculatorv1;

public class TipCalculator {

    private double amount;
    private double tipAmount;

    public TipCalculator() {}

    public double calculateTip(double tipPercent, double amount) {
        this.amount = amount;
        this.tipAmount = this.amount * (tipPercent / 100.0);
        return this.tipAmount;
    }
}