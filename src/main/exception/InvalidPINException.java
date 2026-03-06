package main.exception;

public class InvalidPINException extends RuntimeException{

    public InvalidPINException(String message)
    {
        super(message);
    }
}
