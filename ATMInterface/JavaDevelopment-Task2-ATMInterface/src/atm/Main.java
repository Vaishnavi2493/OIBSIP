package atm;

public class Main 
{
	public static void main(String args[])
	{
		Bank bank=new Bank();
		
		Account acc1=new Account("0001","6542",8974);
		Account acc2=new Account("0002","6547",8529);
		
		bank.addAccount(acc1);
		bank.addAccount(acc2);
		
		ATM atm=new ATM(bank);
		atm.start();
	}

}
