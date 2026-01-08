package com.Expense_tracker;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

public class Expense_Manger {

    private ArrayList<Expense> expenses;
    private PriorityQueue<Expense> maxPQ;
    private PriorityQueue<Expense> minPQ;

    public Expense_Manger() {
        expenses = new ArrayList<>();

        maxPQ = new PriorityQueue<>(
                (a, b) -> Double.compare(b.getAmount(), a.getAmount())
        );

        minPQ = new PriorityQueue<>(
                Comparator.comparingDouble(Expense::getAmount)
        );
    }

    // 1. Add expense
    public void addExpense(Expense e) {
        expenses.add(e);
        maxPQ.add(e);
        minPQ.add(e);
    }

    // 2. View all expenses
    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        for (Expense e : expenses)
            System.out.println(e);
    }

   
 // 3. View by category
    public void viewByCategory(String category) {
		boolean cond=true;
		if(expenses.isEmpty()) {
			System.err.println("Collection is empty..");
			return;
		}
		else {
			for(Expense i: expenses) {
				if(category.equalsIgnoreCase(i.getCategory())) {
					System.out.println(i);
					cond=false;
				}
			}
		}
		if(cond)
			System.out.println("No categories matched..");
	}
    /*public void viewByCategory(String category) {
        boolean found = false;

        if (category == null || category.isEmpty()) {
            System.out.println("Category cannot be empty!");
            return;
        }

        for (Expense e : expenses) {
            // Use equalsIgnoreCase to match categories case-insensitively
            if (e.getCategory() != null && e.getCategory().equalsIgnoreCase(category)) {
                System.out.println("ID: " + e.getId() +
                                   ", Amount: " + e.getAmount() +
                                   ", Category: " + e.getCategory() +
                                   ", Date: " + e.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                                   ", Note: " + e.getNote());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses found for category: " + category);
        }
    }*/
    // 4. View by month + year
    public void viewByMonth(int month, int year) {
        double total = 0;
        int count = 0;
        Expense highest = null;
        Expense lowest = null;

        for (Expense e : expenses) {
            if (e.getDate().getMonthValue() == month && e.getDate().getYear() == year) {
                System.out.println(e);

                total += e.getAmount();
                count++;

                if (highest == null || e.getAmount() > highest.getAmount())
                    highest = e;

                if (lowest == null || e.getAmount() < lowest.getAmount())
                    lowest = e;
            }
        }

        if (count == 0) {
            System.out.println("No expenses found for this month.");
            return;
        }

        System.out.println("\n--- Monthly Summary ---");
        System.out.println("Total spent: " + total);
        System.out.println("Number of expenses: " + count);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
    }

    // 5. Get total expense
    public double getTotalExpense() {
        double sum = 0;
        for (Expense e : expenses)
            sum += e.getAmount();
        return sum;
    }

    // 6. Highest expense
    public Expense getHighestExpense() {
        return maxPQ.peek();
    }

    // 7. Lowest expense
    public Expense getLowestExpense() {
        return minPQ.peek();
    }

}
