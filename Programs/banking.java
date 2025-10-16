package Com.Rev.Programs;

import java.util.Scanner;

public class banking {
	String name;
	Long accno;
	String bankName;
	double balance;

	public banking(String name, Long accno, String bankName, double balance) {
		super();
		this.name = name;
		this.accno = accno;
		this.bankName = bankName;
		this.balance = balance;
	}
	
	private static  banking creatingAccount() {
		banking b=new banking("sridhar",123321l,"canara",5000);
		System.out.println("Account Created Sucessfully");	
		return b;
	}
	private static void deposit(banking b,double amount) {
		b.balance=b.balance+amount;
		System.out.println("amount added Sucessful");
		System.out.println("Current balance is" + b.balance);	
	}
	private static void withdraw(banking b,double withramount) {
		
		if(b.balance>500 && b.balance-withramount>500)
		{
		b.balance=b.balance-withramount;
		System.out.println("amount Withdraw Sucessful");
		System.out.println("Current balance is" + b.balance);	}
		else
		{
			System.out.println("Insufficient balance");
		}
		
	}
	private static void ministatument(banking br) {
		System.out.println("         Mani Statument");
		System.out.println("------------------------------");
		System.out.println("name "+ br.name);
		System.out.println("Accountnumber "+ br.accno);
		System.out.println("Bank Nme "+ br.bankName);
		System.out.println("The total balance oresent "+br.balance);
		System.out.println("------------------------------");
	}

	public static void main(String[] args) {
		Scanner ip=new Scanner(System.in);
		banking br=null;
	   System.out.println("press 0 to create bank account");
	   System.out.println("press 1 to deposit");
       System.out.println("press 2 to withdraw");
       System.out.println("press 3 to check Balance");
       int n=ip.nextInt();
       switch(n)
       {
       case 0:
    	   System.out.println("Creating Bank Account");
    	  br= creatingAccount();
    	  break;
          
       case 1:
    	   if(br==null)
    	   {
    		   br=creatingAccount();
    	   }
       System.out.println("Going to deposit enter the amount");
       double am=ip.nextDouble();
	   deposit(br,am);
	   break;
       case 2:
    	   if(br==null)
    	   {
    		   br=creatingAccount();
    	   }
           System.out.println("Going to Withdraw");
           System.out.println("Enter the amount");
           double wa=ip.nextDouble();
    	   withdraw(br,wa);
    	 break;
       case 3:
    	   if(br==null)
    	   {
    		   br=creatingAccount();
    	   }
    	   System.out.println("Going to check mini statement");
    	   ministatument(br);
    	  break;
    	  default:
    		  System.out.println("Invalid Choice");
    	  
       }
       

	}

	
	}
	

	


	


