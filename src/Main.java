
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        boolean running = true;

        // Income arrays
        double[] incomes = new double[100];
        String[] incomeSources = new String[100];
        int incomeCount = 0;

        // Expense arrays
        double[] expenses = new double[100];
        String[] expenseCategories = new String[100];
        int expenseCount = 0;

        // Category totals
        double foodTotal = 0;
        double rentTotal = 0;
        double travelTotal = 0;
        double shoppingTotal = 0;
        double educationTotal = 0;
        double otherTotal = 0;

        // Budget variables
        double monthlyBudget = 0;
        boolean budgetSet = false;

        while (running) {

            System.out.println();
            System.out.println("========== FINTRACK ==========");
            System.out.println("Personal Finance Management System");
            System.out.println();

            System.out.println("1. Add Income");
            System.out.println("2. View All Income");
            System.out.println("3. Add Expense");
            System.out.println("4. View All Expenses");
            System.out.println("5. View Financial Summary");
            System.out.println("6. Category-wise Analysis");
            System.out.println("7. Set Monthly Budget");
            System.out.println("8. Check Budget Status");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            // MAIN MENU INPUT VALIDATION
            if (input.hasNextInt()) {

                int choice = input.nextInt();

                switch (choice) {

                    // CASE 1: ADD INCOME
                    case 1: {

                        System.out.print("Enter Income Source: ");
                        String source = input.next();

                        System.out.print("Enter Income Amount: ");

                        if (input.hasNextDouble()) {

                            double amount = input.nextDouble();

                            if (amount > 0) {

                                if (incomeCount < incomes.length) {

                                    incomeSources[incomeCount] = source;
                                    incomes[incomeCount] = amount;

                                    incomeCount++;

                                    System.out.println("Income added successfully!");

                                } else {

                                    System.out.println("Income storage is full!");
                                }

                            } else {

                                System.out.println("Invalid amount! Enter an amount greater than zero.");
                            }

                        } else {

                            System.out.println("Invalid input! Please enter a numeric amount.");
                            input.next();
                        }

                        break;
                    }

                    // CASE 2: VIEW ALL INCOME
                    case 2: {

                        if (incomeCount == 0) {

                            System.out.println("No income records found.");

                        } else {

                            double totalIncome = 0;

                            System.out.println("========== ALL INCOME ==========");

                            for (int i = 0; i < incomeCount; i++) {

                                System.out.println((i + 1) + ". "
                                        + incomeSources[i] + " - ₹" + incomes[i]);

                                totalIncome = totalIncome + incomes[i];
                            }

                            System.out.println("Total Income: ₹" + totalIncome);
                        }

                        break;
                    }

                    // CASE 3: ADD EXPENSE
                    case 3: {

                        boolean addMore = true;

                        while (addMore) {

                            System.out.println();
                            System.out.println("========== ADD EXPENSE ==========");
                            System.out.println("1. Food");
                            System.out.println("2. Rent");
                            System.out.println("3. Travel");
                            System.out.println("4. Shopping");
                            System.out.println("5. Education");
                            System.out.println("6. Other");

                            System.out.print("Enter category choice: ");

                            // CATEGORY INPUT VALIDATION
                            if (input.hasNextInt()) {

                                int categoryChoice = input.nextInt();

                                String category = "";

                                switch (categoryChoice) {

                                    case 1:
                                        category = "Food";
                                        break;

                                    case 2:
                                        category = "Rent";
                                        break;

                                    case 3:
                                        category = "Travel";
                                        break;

                                    case 4:
                                        category = "Shopping";
                                        break;

                                    case 5:
                                        category = "Education";
                                        break;

                                    case 6:
                                        category = "Other";
                                        break;

                                    default:
                                        System.out.println("Invalid category!");
                                        continue;
                                }

                                System.out.print("Enter expense amount: ");

                                // EXPENSE AMOUNT VALIDATION
                                if (input.hasNextDouble()) {

                                    double expenseAmount = input.nextDouble();

                                    if (expenseAmount > 0) {

                                        if (expenseCount < expenses.length) {

                                            expenseCategories[expenseCount] = category;
                                            expenses[expenseCount] = expenseAmount;

                                            expenseCount++;

                                            System.out.println("Expense added successfully!");

                                        } else {

                                            System.out.println("Expense storage is full!");
                                            addMore = false;
                                            continue;
                                        }

                                    } else {

                                        System.out.println("Invalid amount!");
                                        continue;
                                    }

                                } else {

                                    System.out.println("Invalid input! Enter a numeric amount.");
                                    input.next();
                                    continue;
                                }

                            } else {

                                System.out.println("Invalid category input! Enter a number.");
                                input.next();
                                continue;
                            }

                            // YES / NO VALIDATION
                            while (true) {

                                System.out.print("Do you want to add another expense? (yes/no): ");

                                String choice1 = input.next();

                                if (choice1.equalsIgnoreCase("yes")) {

                                    break;

                                } else if (choice1.equalsIgnoreCase("no")) {

                                    addMore = false;
                                    break;

                                } else {

                                    System.out.println("Please enter yes or no.");
                                }
                            }
                        }

                        System.out.println("Returning to Main Menu.");

                        break;
                    }

                    // CASE 4: VIEW ALL EXPENSES
                    case 4: {

                        if (expenseCount == 0) {

                            System.out.println("No expense records found.");

                        } else {

                            double totalExpenses = 0;

                            System.out.println("========== ALL EXPENSES ==========");

                            for (int i = 0; i < expenseCount; i++) {

                                System.out.println((i + 1) + ". "
                                        + expenseCategories[i] + " - ₹" + expenses[i]);

                                totalExpenses = totalExpenses + expenses[i];
                            }

                            System.out.println("Total Expenses: ₹" + totalExpenses);
                        }

                        break;
                    }

                    // CASE 5: FINANCIAL SUMMARY
                    case 5: {

                        double totalIncome = 0;
                        double totalExpenses = 0;

                        for (int i = 0; i < incomeCount; i++) {
                            totalIncome = totalIncome + incomes[i];
                        }

                        for (int i = 0; i < expenseCount; i++) {
                            totalExpenses = totalExpenses + expenses[i];
                        }

                        double balance = totalIncome - totalExpenses;

                        System.out.println("========== FINANCIAL SUMMARY ==========");
                        System.out.println("Total Income: ₹" + totalIncome);
                        System.out.println("Total Expenses: ₹" + totalExpenses);
                        System.out.println("Remaining Balance: ₹" + balance);

                        break;
                    }

                    // CASE 6: CATEGORY-WISE ANALYSIS
                    case 6: {

                        System.out.println("========== CATEGORY-WISE ANALYSIS ==========");

                        if (expenseCount == 0) {

                            System.out.println("No expense records found.");

                        } else {

                            // Reset previous totals
                            foodTotal = 0;
                            rentTotal = 0;
                            travelTotal = 0;
                            shoppingTotal = 0;
                            educationTotal = 0;
                            otherTotal = 0;

                            for (int i = 0; i < expenseCount; i++) {

                                if (expenseCategories[i].equals("Food")) {
                                    foodTotal = foodTotal + expenses[i];
                                }
                                else if (expenseCategories[i].equals("Rent")) {
                                    rentTotal = rentTotal + expenses[i];
                                }
                                else if (expenseCategories[i].equals("Travel")) {
                                    travelTotal = travelTotal + expenses[i];
                                }
                                else if (expenseCategories[i].equals("Shopping")) {
                                    shoppingTotal = shoppingTotal + expenses[i];
                                }
                                else if (expenseCategories[i].equals("Education")) {
                                    educationTotal = educationTotal + expenses[i];
                                }
                                else if (expenseCategories[i].equals("Other")) {
                                    otherTotal = otherTotal + expenses[i];
                                }
                            }

                            System.out.println("Food: ₹" + foodTotal);
                            System.out.println("Rent: ₹" + rentTotal);
                            System.out.println("Travel: ₹" + travelTotal);
                            System.out.println("Shopping: ₹" + shoppingTotal);
                            System.out.println("Education: ₹" + educationTotal);
                            System.out.println("Other: ₹" + otherTotal);
                        }

                        break;
                    }

                    // CASE 7: SET MONTHLY BUDGET
                    case 7: {

                        System.out.print("Enter your monthly budget: ");

                        if (input.hasNextDouble()) {

                            double budget = input.nextDouble();

                            if (budget > 0) {

                                monthlyBudget = budget;
                                budgetSet = true;

                                System.out.println("Monthly budget set successfully!");

                            } else {

                                System.out.println("Invalid budget! Enter an amount greater than zero.");
                            }

                        } else {

                            System.out.println("Invalid input! Enter a numeric budget.");
                            input.next();
                        }

                        break;
                    }

                    // CASE 8: CHECK BUDGET STATUS
                    case 8: {

                        if (!budgetSet) {

                            System.out.println("Please set your monthly budget first!");

                        } else {

                            double totalExpenses = 0;

                            for (int i = 0; i < expenseCount; i++) {
                                totalExpenses = totalExpenses + expenses[i];
                            }

                            System.out.println("========== BUDGET STATUS ==========");
                            System.out.println("Monthly Budget: ₹" + monthlyBudget);
                            System.out.println("Total Expenses: ₹" + totalExpenses);

                            if (totalExpenses < monthlyBudget) {

                                double remainingBudget = monthlyBudget - totalExpenses;

                                System.out.println("Remaining Budget: ₹" + remainingBudget);
                                System.out.println("Status: You are within your budget!");

                            } else if (totalExpenses == monthlyBudget) {

                                System.out.println("Remaining Budget: ₹0");
                                System.out.println("Status: You have reached your budget limit!");

                            } else {

                                double exceededAmount = totalExpenses - monthlyBudget;

                                System.out.println("Budget Exceeded: ₹" + exceededAmount);
                                System.out.println("Warning: You have exceeded your budget!");
                            }
                        }

                        break;
                    }

                    // CASE 9: EXIT
                    case 9: {

                        System.out.println("Thank you for using FinTrack!");

                        running = false;

                        break;
                    }

                    default:

                        System.out.println("Invalid menu choice! Select between 1 and 9.");
                }

            } else {

                System.out.println("Invalid input! Please enter a number.");
                input.next();
            }
        }

        input.close();
    }
}
