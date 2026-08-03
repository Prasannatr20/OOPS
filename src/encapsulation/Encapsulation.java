package encapsulation;

public class Encapsulation
{
	private int accountBalance;
	void setBalance(int accountBalance)
	{
		if(accountBalance>0) this.accountBalance=accountBalance;
		else System.out.println("Enter a valid amount");
	}
	void withdraw(int withdraw)
	{
		if(withdraw<=accountBalance) this.accountBalance-=withdraw;
		else System.out.println("Insufficient amount");
	}
	void getBalance()
	{
		System.out.println(accountBalance);
	}
}
