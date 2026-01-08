package com.Expense_tracker;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MainClass {
public static void main(String[] args) {
	 
	        Scanner sc = new Scanner(System.in);
	        Expense_Manger manager = new Expense_Manger();
	        
	        while (true) {
	            System.out.println("\n===== Expense Manager Menu =====");
	            System.out.println("1. Add Expense");
	            System.out.println("2. View All Expenses");
	            System.out.println("3. View by Category");
	            System.out.println("4. View by Month");
	            System.out.println("5. Get Total Expense");
	            System.out.println("6. Highest Expense");
	            System.out.println("7. Lowest Expense");
	            System.out.println("8. Exit");
	            System.out.print("Enter choice: ");

	            int choice = sc.nextInt();
	            sc.nextLine(); 

	            switch (choice) {
	            case 1:
	                System.out.print("Enter Id: ");
	                int id = sc.nextInt();
	                sc.nextLine(); 

	                System.out.print("Enter amount: ");
	                double amount = sc.nextDouble();
	                sc.nextLine();

	                System.out.print("Enter category: ");
	                String category = sc.nextLine();
	               
                       
	                System.out.print("Enter note: ");
	                String note = sc.nextLine();
	               

	                // Use today's date
	                DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	                LocalDate localDate=LocalDate.now();
	                String date =localDate.format(format) ; // today
	                System.out.println("Date set to today: " +date);

	                // Create Expense object
	                Expense e = new Expense(amount, date, note);
	                e.setCategory(category); 

	                // Add to manager
	                manager.addExpense(e);
	                System.out.println("Expense added successfully.");
	                break;

	                case 2:
	                    manager.viewAllExpenses();
	                    break;

	                case 3:
	                    System.out.print("Enter category: ");
	                    String cat = sc.nextLine();
	                    manager.viewByCategory(cat);
	                    break;

	                case 4:
	                    System.out.print("Enter month (1-12): ");
	                    int month = sc.nextInt();
	                    System.out.print("Enter year: ");
	                    int year = sc.nextInt();
	                    manager.viewByMonth(month, year);
	                    break;

	                case 5:
	                    System.out.println("Total expense: " + manager.getTotalExpense());
	                    break;

	                case 6:
	                    System.out.println("Highest: " + manager.getHighestExpense());
	                    break;

	                case 7:
	                    System.out.println("Lowest: " + manager.getLowestExpense());
	                    break;

	                case 8:
	                    System.out.println("Exiting... Goodbye!");
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid choice! Try again.");
	            }
	        }
	    
	
}
}
