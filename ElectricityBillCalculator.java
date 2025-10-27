/**
 * 
 */
package org.ictkerala.casestudy;

import java.util.Scanner;

/*Program to calculate electricity bill based on the number of units consumed
 */
public class ElectricityBillCalculator {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int unit,total=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of units consumed");
		unit=sc.nextInt();
		if(unit<=100)
			total=unit*5;
		else if(unit<=200)
			total=100*5 +(unit-100)*7;
		else
			total=100*5+100*7+(unit-200)*10;
		
		total=total+100;
		System.out.println("Total Bill: "+total);
		
		
	}

}
