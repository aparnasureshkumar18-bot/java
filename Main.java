package BankAccountSystem;

public class Main {
    public static void main(String[] args){
        AccountFunctionlitiseContract user1=new User();
        AccountFunctionlitiseContract user2=new User();
        CurrentAccountContract current=new CurrentAccount();
        SavingAccountContract savings = new SavingsAccount();
        user1.setName("User1:SAVINGS");
        user1.setAccountType("Savings");
        if (user1.getAccountType()=="Savings"){
            user1.setDepositAmount(10000);
            savings.setName(user1.getName());
            System.out.println(savings.getName());
            System.out.println("Deposited:"+savings.deposit(user1.getDepositAmount()));
            System.out.println("Balance:"+savings.getBalance(user1.getDepositAmount()));
            System.out.println(savings.createFixedDeposit());
        }
        user2.setName("User2:CURRENT");
        user2.setAccountType("Current");
        if (user2.getAccountType()=="Current"){
            user2.setDepositAmount(50000);
            current.setName(user2.getName());
            System.out.println(current.getName());
            System.out.println("Deposited:"+current.deposit(user2.getDepositAmount()));
            System.out.println("Balance:"+current.getBalance(user2.getDepositAmount()));
            System.out.println(current.enableOverdraft());
        }
    }
}
