public class Rental{
	

	private String studentName;
	private String equipmentName;
	private int rentalDays;
	private double dailyRate;

	Rental(String studentName,String equipmentName,int rentalDays,double dailyRate){
	this.studentName=studentName;
	this.equipmentName=equipmentName;
	this.rentalDays=rentalDays;
	this.dailyRate=dailyRate;

	
	}

	public double calculateSubtotal(int rentalDays, double dailyRate){

		double subtotal = rentalDays * dailyRate;
		return subtotal;

	}
	public double calculateDiscount(int rentalDays, double subtotal){
		if (rentalDays > 5)
		{	
		   double dis = subtotal - (subtotal%15);
			return dis;			
			}
		else 
			return 0;
		}
	public double calculateTotal(double subtotal , double dis){
		double total;
		if (rentalDays<5){
		return total = subtotal;}
		else 
		return total = subtotal - dis;
	
	}

	//public String toString(double total){
	//	System.out.printf(total%String%;)
	//	}








}
