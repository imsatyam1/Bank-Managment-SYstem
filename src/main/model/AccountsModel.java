package main.model;

import main.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.concurrent.ThreadLocalRandom;

public class AccountsModel
{
    private int Id;
    private long AccountNum;
    private double Balance;
    private String Account_Type;
    private int c;

    public int getId()
    {
        return this.Id;
    }

    public void setId(int Id)
    {
        this.Id = Id;
    }

    public long getAccountNum()
    {
        return this.AccountNum;
    }

    public void  setAccountNum()
    {
        long number;

        do {
            number = generateAccountNum();
        }while (isAccExist(number));

        this.AccountNum = number;
    }

    public double getBalance()
    {
        return this.Balance;
    }

    public void  setBalance(int balance)
    {
        if(balance < 0) throw new RuntimeException("Please deposit more then 0 ruppees.");

        if(balance > 100000) throw new RuntimeException("Maximum deposit limit is 100000 at one time.");

        this.Balance += balance;
    }

    public String getAccType()
    {
        return this.Account_Type;
    }

    public void setAccType(String AccountType)
    {
        this.Account_Type = AccountType;
    }

    public int getUserId()
    {
        return this.UserId;
    }

    public void setUserId(int UserId)
    {
        this.UserId = UserId;
    }

    private long generateAccountNum()
    {
        return ThreadLocalRandom.current().nextLong(10000000000L, 100000000000L);
    }

    private boolean isAccExist(long AccNum)
    {
        String query = "SELECT 1 FROM ACCOUNT WHERE ACC_NUM = ?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query))
        {
            stmt.setLong(1, AccNum);

            ResultSet rs = stmt.executeQuery();

            return rs.next();
        }
        catch (Exception ex)
        {
            throw new RuntimeException("Error checking account number", ex);
        }
    }
}
