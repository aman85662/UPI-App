public class User {
    private String name ;
    private String upiID;
    private BankAccount bankAccount;

    public User(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
        this.name = name ;
        this.upiID = upiID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUpiID() {
        return upiID;
    }

    public void setUpiID(String upiID) {
        this.upiID = upiID;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }
    public void checkBalance(){
        System.out.println(name +"Balance Rs.:" + bankAccount.getBalance());
    }
}
