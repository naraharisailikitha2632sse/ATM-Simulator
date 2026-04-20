package atm;

public class Transaction {
	String type;
	double amount;

	Transaction(String type,double amount){
		this.type = type;
		this.amount = amount;
		
	}
	
	void display(){
		System.out.println(type +" :"+amount);
	}

}