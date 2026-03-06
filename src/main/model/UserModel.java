package main.model;

import main.exception.InvalidPINException;

public class UserModel
{
    private int Id;
    private String Name;
    private String Email;
    private long Phone;
    private int PIN;

    public int getId()
    {
        return this.Id;
    }
    public void setId(int Id)
    {
        this.Id = Id;
    }

    public String getName()
    {
        return this.Name;
    }

    public void setName(String name)
    {
        this.Name = name;
    }

    public String getEmail()
    {
        return this.Email;
    }

    public void setEmail(String email)
    {
        this.Email = email;
    }

    public long getPhone()
    {
        return this.Phone;
    }

    public void setPhone(long phone)
    {
        this.Phone = phone;
    }

    public int getPIN()
    {
        return this.PIN;
    }

    public void setPIN(int PIN)
    {
        int length = String.valueOf(PIN).length();

        if (length != 4)
            throw new  InvalidPINException("PIN should be of 4 digit");

        this.PIN = PIN;
    }
}
