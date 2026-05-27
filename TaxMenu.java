import java.util.Scanner;

public class TaxMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Taxpayer.governmentName = "Federal";
        Taxpayer.basicExemptionLimit = 50000.0;

        System.out.print("Enter number of taxpayers to register: ");
        int count = scanner.nextInt();
        scanner.nextLine();

        Taxpayer[] database = new Taxpayer[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nEntering details for Taxpayer " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Annual Income: ");
            double income = scanner.nextDouble();
            System.out.print("Tax Rate (%): ");
            double rate = scanner.nextDouble();
            scanner.nextLine();
            
            database[i] = new Taxpayer(name, income, rate);
        }

        boolean running = true;

        while (running) {
            System.out.println("\n--- Tax Calculator Menu ---");
            System.out.println("1. Calculate Tax for a Taxpayer");
            System.out.println("2. Calculate Tax with Rebate");
            System.out.println("3. Compare Taxes");
            System.out.println("4. Search Taxpayer");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter taxpayer name to calculate tax: ");
                    String calcName = scanner.nextLine();
                    Taxpayer calcTarget = Taxpayer.searchTaxpayer(database, calcName);
                    if (calcTarget != null) {
                        System.out.println(calcTarget.taxpayerName + "'s Tax: " + calcTarget.calculateTax());
                    } else {
                        System.out.println("Taxpayer not found.");
                    }
                    break;
                case 2:
                    System.out.print("Enter taxpayer name for rebate: ");
                    String rebateName = scanner.nextLine();
                    Taxpayer rebateTarget = Taxpayer.searchTaxpayer(database, rebateName);
                    if (rebateTarget != null) {
                        System.out.print("Enter rebate amount: ");
                        double rebate = scanner.nextDouble();
                        System.out.println(rebateTarget.taxpayerName + "'s Tax after rebate: " + rebateTarget.calculateTax(rebate));
                    } else {
                        System.out.println("Taxpayer not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter first taxpayer name: ");
                    String name1 = scanner.nextLine();
                    System.out.print("Enter second taxpayer name: ");
                    String name2 = scanner.nextLine();
                    Taxpayer t1 = Taxpayer.searchTaxpayer(database, name1);
                    Taxpayer t2 = Taxpayer.searchTaxpayer(database, name2);
                    
                    if (t1 != null && t2 != null) {
                        String higher = t1.compareTax(t2);
                        System.out.println("Higher tax payer: " + higher);
                    } else {
                        System.out.println("One or both taxpayers not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter taxpayer name to search: ");
                    String searchName = scanner.nextLine();
                    Taxpayer found = Taxpayer.searchTaxpayer(database, searchName);
                    if (found != null) {
                        System.out.println("Found: " + found.taxpayerName + ", Income: " + found.annualIncome + ", Tax Rate: " + found.taxRate + "%");
                    } else {
                        System.out.println("Taxpayer not found.");
                    }
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}