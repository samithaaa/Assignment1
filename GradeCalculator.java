/**
 * 
 */
package org.ictkerala.casestudy;

import java.util.Scanner;

/*A program that takes three subjects marks as input and based on their average displays the grade
 */
public class GradeCalculator {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
	int a,b,c;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter marks for three subjects:");
	a=sc.nextInt();
	b=sc.nextInt();
	c=sc.nextInt();
	double avg= (a+b+c)/3;
	char grade;
	if(avg>=90)
		grade='A';
	else if(avg>=80)
		grade='B';
	else if(avg>=70)
		grade='C';
	else if(avg>=60)
		grade='D';
	else
		grade='F';
	System.out.println("Grade: "+grade);
	
	
	}

}
