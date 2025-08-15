package com.qa;

import java.util.Arrays;

public class Account implements Comparable<Account> {
    private String[] cardTypes;
    private String sortcode;
    private String accountNumber;
    private String password;

    public Account(String[] cardTypes, String sortcode, String accountNumber, String password) {
        this.cardTypes = cardTypes;
        this.sortcode = sortcode;
        this.accountNumber = accountNumber;
        this.password = password;
    }

    public String[] getCardTypes() {
        return cardTypes;
    }

    public void setCardTypes(String[] cardTypes) {
        this.cardTypes = cardTypes;
    }

    public String getSortcode() {
        return sortcode;
    }

    public void setSortcode(String sortcode) {
        this.sortcode = sortcode;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Account{" +
                "cardTypes=" + Arrays.toString(cardTypes) +
                ", sortcode='" + sortcode + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", password='" + password + '\'' +
                '}';
    }

    @Override
    public int compareTo(Account acc1){
        if(Arrays.asList(this.cardTypes).contains(acc1.cardTypes[0]))
        {
            return 0;
        }
        else{
            return -1;
        }
    }
}
