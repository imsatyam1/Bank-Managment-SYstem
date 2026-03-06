package main.dao;

public interface Transactions {

    double withdrawAmount(int accountId, long amount);

    void depositAmount(int accountId, long amount);
}
