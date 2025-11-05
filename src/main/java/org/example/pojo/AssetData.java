package org.example.pojo;

public class AssetData {
    private String username;
    boolean university;
    boolean house;
    boolean car;
    boolean finalTar;
    boolean firms;
    boolean debuff;
    boolean organization;

    public AssetData(String username, boolean university, boolean house, boolean car, boolean finalTar, boolean firms, boolean debuff, boolean organization) {
        this.username = username;
        this.university = university;
        this.house = house;
        this.car = car;
        this.finalTar = finalTar;
        this.firms = firms;
        this.debuff = debuff;
        this.organization = organization;
    }

    public AssetData() {}

    public void setUsername(String username) {
        this.username = username;
    }

    public void setUniversity(boolean university) {
        this.university = university;
    }

    public void setHouse(boolean house) {
        this.house = house;
    }

    public void setCar(boolean car) {
        this.car = car;
    }

    public void setFinalTar(boolean finalTar) {
        this.finalTar = finalTar;
    }

    public void setFirms(boolean firms) {
        this.firms = firms;
    }

    public void setDebuff(boolean debuff) {
        this.debuff = debuff;
    }

    public void setOrganization(boolean organization) {
        this.organization = organization;
    }

    public String getUsername() {
        return username;
    }

    public boolean getUniversity() {
        return university;
    }

    public boolean getHouse() {
        return house;
    }

    public boolean getCar() {
        return car;
    }

    public boolean getFinalTar() {
        return finalTar;
    }

    public boolean getFirms() {
        return firms;
    }

    public boolean getDebuff() {
        return debuff;
    }

    public boolean getOrganization() {
        return organization;
    }
}
