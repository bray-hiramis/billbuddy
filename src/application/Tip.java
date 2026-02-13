package application;


public class Tip {
	
	public double person;
	
	public Tip(int nPeople) {
		this.person = nPeople;
	}
	
	public double calcTip(double bill, double percent) {
		double tip = bill * percent;
		return tip;
	}
	
	public double calcBillAndTip(double bill, double tip) {
		double totalBillAndTip;
		totalBillAndTip = bill + tip;
		return totalBillAndTip;
	}
		
	public double calcPerPerson(double totalBillAndTip, Double tip) {
		
		double totalBill = calcBillAndTip(totalBillAndTip, tip) / this.person;
		return totalBill;
	}
	
	
}