/**
 * 
 */
package org.ictkerala.casestudy;

import java.util.Scanner;

/**
 * 
 */
public class DiscountCalculator {

	/*Program that takes purchase amount as input and calculates final price
	 */
	public static void main(String[] args) {
		double amount = 0.0,discount=0.0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter amount");
		amount=sc.nextDouble();
		if(amount>5000)
			discount=0.2*amount;
		else if(amount>2000)
			discount=0.1 *amount;
		else
			discount=0;
		amount=amount-discount;
		System.out.println("Final Price: " + String.format("%.2f", amount));
		
		

	}

}
