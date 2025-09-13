package com.wipro.eb.bean;

public class EBConsumerBean {
    private String consumerNumber;
    private String name;
    private int unitsConsumed;
    private double totalAmount;

    // ✅ No-arg constructor
    public EBConsumerBean() {}

    // ✅ Constructor with arguments
    public EBConsumerBean(String consumerNumber, String name, int unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.name = name;
        this.unitsConsumed = unitsConsumed;
    }
    // Getters & Setters

    public String getConsumerNumber() { return consumerNumber; }
    public void setConsumerNumber(String consumerNumber) { this.consumerNumber = consumerNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getUnitsConsumed() { return unitsConsumed; }
    public void setUnitsConsumed(int unitsConsumed) { this.unitsConsumed = unitsConsumed; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}
