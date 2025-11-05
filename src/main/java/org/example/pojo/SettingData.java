package org.example.pojo;

public class SettingData{
    private String username;
    private Double gaojinRate;
    private Double rate;
    private Double initF;

    public SettingData(String username, Double g, Double r, Double i) {
        this.username = username;
        gaojinRate = g;
        rate=r;
        initF=i;
    }

    public SettingData() {}

    public void setGaojinRate(Double gaojinRate) {
        gaojinRate = gaojinRate;
    }

    public void setRate(Double rate) {
        rate = rate;
    }

    public void setInitF(Double initF) {
        initF = initF;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public Double getGaojinRate() {
        return gaojinRate;
    }

    public Double getRate() {
        return rate;
    }

    public Double getInitF() {
        return initF;
    }
}
