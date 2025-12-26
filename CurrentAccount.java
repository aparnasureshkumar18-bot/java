package BankAccountSystem;

public class CurrentAccount extends AccountFunctionlitise implements CurrentAccountContract,AccountFunctionlitiseContract {
    public String enableOverdraft(){
        return "Overdraft Enable";
    }
}
