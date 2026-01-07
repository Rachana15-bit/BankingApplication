package com.jts.bank;

public class Customer {
    public String getAccNo;
    private String acctNo;

    private String name;

    private String acctType;

    private long balance;

    public String getGetAccNo() {
        return getAccNo;
    }

    public void setGetAccNo(String getAccNo) {
        this.getAccNo = getAccNo;
    }

    public String getAcctNo() {
        return acctNo;
    }

    public void setAcctNo(String acctNo) {
        this.acctNo = acctNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAcctType() {
        return acctType;
    }

    public void setAcctType(String acctType) {
        this.acctType = acctType;
    }

    public long getBalance() {
        return balance;
    }

    public void setBalance(long balance) {
        this.balance = balance;
    }
}



