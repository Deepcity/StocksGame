package org.example.pojo;
public class GameData {
    private String username;
    private Double balance;
    private Double remainBank;
    private AssetData asset;
    private SourceData souce;
    private SettingData setting;


    public SettingData getSetting() {
        return setting;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public GameData() {
    }

    public GameData(String username, Double balance, Double remainBank, AssetData asset, SourceData souce,SettingData setting) {
        this.username = username;
        this.balance = balance;
        this.remainBank = remainBank;
        this.asset = asset;
        this.souce = souce;
        this.setting = setting;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public void setRemainBank(Double remainBank) {
        this.remainBank = remainBank;
    }

    public void setAsset(AssetData asset) {
        this.asset = asset;
    }

    public void setSouce(SourceData souce) {
        this.souce = souce;
    }

    public void setSetting(SettingData setting) {
        this.setting = setting;
    }
}