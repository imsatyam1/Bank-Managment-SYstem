package main.dao;

import main.model.AccountsModel;

public interface Accounts {

    public long OpenAccount(AccountsModel accountsModel);

    public long getAccountNum(int userId);

    public double getBalance(long accountId);

    public double CloseAccount(long accountNum);
}
