package com.question;

public class Practice {

//    1. Write a method to print your name (no return, no parameters).

	public void myName() {
		System.out.println("My name is Sangharsh Sule");

	}

//    2. Write a method to print the sum of two numbers (no return, with parameters).

	public void sum(int a, int b) {
		System.out.println("Sum of " + a + " and " + b + " = " + (a + b));

	}
//    3. Write a method that returns your age (return type, no parameters).

	public void myAge() {
		int age = 21;
		System.out.println("My age is " + age);
	}
//    4. Write a method that returns the square of a number (return type, with parameters).

	public void mySquare(int num) {
		System.out.println("The Square of " + num + " is " + (num * num));
	}
//    5. Write a method to print the first 10 natural numbers.

	public void myNum() {

		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
		}

	}

//    6. Write a method to check whether a number is even or odd.
	public void num(int num) {
		if (num % 2 == 0) {
			System.out.println(num + " This is Even Number");
		} else {
			System.out.println(num + " This is Odd Number");
		}

	}

//    7. Write a method to calculate the factorial of a given number.
	// Method without return type
	public void factorial(int n) {
		int fact = 1;

		for (int i = 1; i <= n; i++) {
			fact = fact * i;
		}

		System.out.println("Factorial of " + n + " is: " + fact);
	}

//    8. Write a method to check if a number is prime or not.

	public void prime(int n) {
		int count = 0;

		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				count++;
			}
		}

		if (count == 2) {
			System.out.println(n + " is Prime");
		} else {
			System.out.println(n + " is Not Prime");
		}
	}

//    9. Write a method to return the largest of three numbers.
	
	public void findLargest(int a, int b, int c) {
		int largest;

        if(a >= b && a >= c){
            largest = a;
        } else if(b >= a && b >= c){
            largest = b;
        } else {
            largest = c;
        }

        System.out.println("Largest Number is: " + largest);
	}

//    10. Write a method to count the number of digits in a number.

	public void count(int n) {
	        int count = 0;
	        int num = n;

	        if(n == 0){
	            count = 1;
	        } else {
	            while(n != 0){
	                n = n / 10;
	                count++;
	            }
	        }

	        System.out.println("Number of digits in " + num + " = " + count);
	    }
	

}
