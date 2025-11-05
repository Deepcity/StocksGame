package org.example.pojo;

public class Account {
    private String accountid;
    private String password;

    public String getAccountid() {
        return accountid;
    }

    public void setAccountid(String accountid) {
        this.accountid = accountid;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Account(String accountid, String password) {
        this.accountid = accountid;
        this.password = password;
    }
}
