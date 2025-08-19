public class AccountTest {
    public static void main(String[] args) {
           
SavingsAccount sa0001 = new SavingsAccount();
sa0001.balance = 7000;
sa0001.name = "Haki";
sa0001.interestRate = 0.07;
sa0001.displayCustomer();
System.out.println(""); 

SavingsAccount sa0002 = new SavingsAccount();
sa0002.balance = 2000;
sa0002.name = "Banu";
sa0002.interestRate = 0.05;
sa0002.displayCustomer();
System.out.println(""); 

SavingsAccount sa0003= new SavingsAccount();
sa0003.balance = 3000;
sa0003.name = "zaki";
sa0003.interestRate = 0.03;
sa0003.displayCustomer();
System.out.println(""); 

    }

    
}
