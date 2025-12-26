package BankAccountSystem;

public interface AccountFunctionlitiseContract {
    public int getDepositAmount();
    public int getWithDrawAmount();
    public String getAccountType();
    public int getAccountNumber();
    public String getName();
    public int getBalance(int depositAmount);
    public void setDepositAmount(int deposit);
    public void setWithDrawAmount(int withdraw);
    public void setAccountType(String type);
    public void setAccountNumber(int an);
    public void setName(String name);
    public void setBalance(int balance);
    public int deposit(int amount);
    public void withdraw(int amount);
}
