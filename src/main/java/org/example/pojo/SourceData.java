package org.example.pojo;

public class SourceData {
    private String username;
    double fromBank;
    double fromAomen;
    double fromStock;
    double fromSelf;
    double fromAsset;

    public SourceData(String username, double fromBank, double fromAomen, double fromStock, double fromSelf, double fromAsset) {

        this.username = username;
        this.fromBank = fromBank;
        this.fromAomen = fromAomen;
        this.fromStock = fromStock;
        this.fromSelf = fromSelf;
        this.fromAsset = fromAsset;
    }

    public SourceData() {}

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public double getFromBank() {
        return fromBank;
    }

    public void setFromBank(double fromBank) {
        this.fromBank = fromBank;
    }

    public double getFromAomen() {
        return fromAomen;
    }

    public void setFromAomen(double fromAomen) {
        this.fromAomen = fromAomen;
    }

    public double getFromStock() {
        return fromStock;
    }

    public void setFromStock(double fromStock) {
        this.fromStock = fromStock;
    }

    public double getFromSelf() {
        return fromSelf;
    }

    public void setFromSelf(double fromSelf) {
        this.fromSelf = fromSelf;
    }

    public double getFromAsset() {
        return fromAsset;
    }

    public void setFromAsset(double fromAsset) {
        this.fromAsset = fromAsset;
    }
}
