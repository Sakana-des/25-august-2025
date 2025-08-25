public class SavingsAccount {
    public double balance;
    public double interestRate;
    public String name;


        public double calcinterest(){
            double interest = balance * (interestRate / 100);
            return interest;
        }

        public void deposit(int x){
            balance += x;
        }

        public void displayCustomer(){
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Rate: " + interestRate + "%");
         }
         public static void main(String[] args) {
           SavingAccount account1 = new SavingAccount();
              account1.name = "Alice";
              account1.balance = 150000;
              account1.interestRate = 1.5;

            SavingAccount account2 = new SavingAccount();
              account2.name = "Lintang";
              account2.balance = 999999;
              account2.interestRate = 1.5;

            SavingAccount account3 = new SavingAccount();
              account3.name = " Mygirl";
              account3.balance = 1000000;


         }
}
