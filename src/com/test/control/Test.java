package com.test.control;

public class Test {

	public static void main(String[] args) {

		char grade = 'C';
		switch (grade) {
		case 'A': {
			System.out.println("Excelent...");
			break;
		}
		case 'B': {
			System.out.println("Wel done...");
			break;
		}
		case 'C': {
			System.out.println("You passed1...");
			break;
		}
		default:
			System.out.println("You passed...");
		}


	

	}

}
