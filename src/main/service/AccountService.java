package main.service;

import main.dao.Accounts;
import main.model.AccountsModel;
import main.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountService implements Accounts
{
    private static final String isaccount_exist_query = "SELECT * FROM ACCOUNT WHERE UserId = ?";
    private static final String account_open_query = "INSERT INTO ACCOUNT(Acc_Num, UserId, Balance, Account_Type) VALUES (?,?,?,?)";
    private static final String get_accountNum_query = "SELECT Acc_Num FROM ACCOUNT WHERE UserId = ?";
    private static final String get_balance_query = "SELECT Balance FROM ACCOUNT WHERE Acc_Num = ?";
    private static final String isaccountNum_exist_query = "SELECT * FROM ACCOUNT WHERE Acc_Num = ?";
    private static final String delete_account_query = "DELETE FROM ACCOUNT WHERE Acc_Num = ?";

    public long OpenAccount(AccountsModel accountsModel)
    {
        try(Connection conn = DBConnection.getConnection())
        {
            conn.setAutoCommit(false);

            try(PreparedStatement  checkStmt= conn.prepareStatement(isaccount_exist_query);
                PreparedStatement insertStmt = conn.prepareStatement(account_open_query))
            {
                checkStmt.setInt(1, accountsModel.getUserId());

                try(ResultSet rs = checkStmt.executeQuery())
                {
                    if (rs.next())
                    {
                        throw new IllegalStateException("Account already exists for user : " + accountsModel.getUserId());
                    }
                }

                insertStmt.setLong(1, accountsModel.getAccountNum());
                insertStmt.setInt(2, accountsModel.getUserId());
                insertStmt.setDouble(3, accountsModel.getBalance());
                insertStmt.setString(4, accountsModel.getAccType());

                int rows = insertStmt.executeUpdate();

                if(rows != 1)
                {
                    throw new SQLException("Failed to insert data");
                }

                conn.commit();
                return accountsModel.getAccountNum();
            }
            catch (Exception ex)
            {
                conn.rollback();
                throw new RuntimeException(ex);
            }
        }
        catch (Exception ex)
        {
            throw new RuntimeException("Error opening account!",ex);
        }
    }

    public long getAccountNum(int userId)
    {
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(get_accountNum_query))
        {
            stmt.setInt(1, userId);

            ResultSet rs = stmt.executeQuery();

            if (rs.next())
            {
                return rs.getLong("Acc_Num");
            }

            return 0;
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public double getBalance(long accountId)
    {
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(get_balance_query))
        {
            stmt.setLong(1, accountId);

            ResultSet rs = stmt.executeQuery();

            if (rs.next())
            {
                return rs.getDouble("Balance");
            }
            return 0;
        }
        catch (Exception ex)
        {
            throw new RuntimeException("Error in retriving account balance", ex);
        }
    }

    public double CloseAccount(long accountNum)
    {
        try(Connection conn = DBConnection.getConnection())
        {
            conn.setAutoCommit(false);

            try(PreparedStatement  checkStmt= conn.prepareStatement(isaccountNum_exist_query);
                PreparedStatement deleteStmt = conn.prepareStatement(delete_account_query))
            {
                checkStmt.setLong(1, accountNum);
                double balance;

                try(ResultSet rs = checkStmt.executeQuery())
                {
                    if (rs.next())
                    {
                        balance = rs.getDouble("Balance");
                    }
                    else
                    {
                        throw new IllegalStateException("Account doesn't exists with this account number : " + accountNum);
                    }
                }

                if(balance > 0)
                {
                    throw new IllegalStateException("Cannot close account with the remaning balace : "+ balance);
                }

                deleteStmt.setLong(1, accountNum);

                int affectedRows = deleteStmt.executeUpdate();

                if(affectedRows == 0)
                {
                    throw new IllegalStateException("Deletion failed!");
                }

                conn.commit();
                return balance;
            }
            catch (Exception ex)
            {
                conn.rollback();
                throw new RuntimeException(ex);
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
