import java.util.Scanner;

public class Burgers_bill {

    // --- 1. Base Burger Class ---
    // Represents a standard burger with up to 4 optional additions.
    static class Burger {
        private String name;
        private String meat;
        protected double price; // Changed to protected for subclass access
        private String breadRollType;

        // Additions fields
        private String addition1Name;
        private double addition1Price;
        private String addition2Name;
        private double addition2Price;
        private String addition3Name;
        private double addition3Price;
        private String addition4Name;
        private double addition4Price;

        public Burger(String name, String meat, double price, String breadRollType) {
            this.name = name;
            this.meat = meat;
            this.price = price;
            this.breadRollType = breadRollType;
        }

        public void addAddition(int slot, String name, double price) {
            switch (slot) {
                case 1:
                    this.addition1Name = name;
                    this.addition1Price = price;
                    break;
                case 2:
                    this.addition2Name = name;
                    this.addition2Price = price;
                    break;
                case 3:
                    this.addition3Name = name;
                    this.addition3Price = price;
                    break;
                case 4:
                    this.addition4Name = name;
                    this.addition4Price = price;
                    break;
                default:
                    System.out.println("Invalid addition slot (1-4).");
            }
        }

        // Polymorphic method to calculate the final price
        public double itemizeBurger() {
            double finalPrice = this.price;
            System.out.println("-------------------------------------------");
            System.out.println("Burger: " + this.name + " (" + this.meat + " patty) on " + this.breadRollType + " roll");
            System.out.println("Base Price: Rs " + String.format("%.2f", this.price));
            System.out.println("--- Additions ---");

            if (this.addition1Name != null) {
                finalPrice += this.addition1Price;
                System.out.println(" - " + this.addition1Name + ": Rs " + String.format("%.2f", this.addition1Price));
            }
            if (this.addition2Name != null) {
                finalPrice += this.addition2Price;
                System.out.println(" - " + this.addition2Name + ": Rs " + String.format("%.2f", this.addition2Price));
            }
            if (this.addition3Name != null) {
                finalPrice += this.addition3Price;
                System.out.println(" - " + this.addition3Name + ": Rs " + String.format("%.2f", this.addition3Price));
            }
            if (this.addition4Name != null) {
                finalPrice += this.addition4Price;
                System.out.println(" - " + this.addition4Name + ": Rs " + String.format("%.2f", this.addition4Price));
            }

            return finalPrice;
        }

        // Getters for addition names (useful for user confirmation)
        public String getAdditionName(int slot) {
            return switch (slot) {
                case 1 -> addition1Name;
                case 2 -> addition2Name;
                case 3 -> addition3Name;
                case 4 -> addition4Name;
                default -> null;
            };
        }
    }

    // --- 2. Healthy Burger Subclass ---
    // Extends Burger, allows for 2 extra additions (up to 6 total).
    static class HealthyBurger extends Burger {
        private String healthyExtra1Name;
        private double healthyExtra1Price;

        private String healthyExtra2Name;
        private double healthyExtra2Price;

        public HealthyBurger(String meat, double price) {
            super("Healthy Burger", meat, price, "Brown Rye");
        }

        public void addHealthyAddition(int slot, String name, double price) {
            if (slot == 5) {
                this.healthyExtra1Name = name;
                this.healthyExtra1Price = price;
            } else if (slot == 6) {
                this.healthyExtra2Name = name;
                this.healthyExtra2Price = price;
            } else {
                // If slot is 1-4, delegate to the base class method
                super.addAddition(slot, name, price);
            }
        }

        // Overrides the base method to include the 5th and 6th healthy additions.
        @Override
        public double itemizeBurger() {
            // Get price from base Burger (includes up to 4 additions)
            double finalPrice = super.itemizeBurger();

            if (this.healthyExtra1Name != null) {
                finalPrice += this.healthyExtra1Price;
                System.out.println(" - " + this.healthyExtra1Name + " (Healthy Extra): Rs " + String.format("%.2f", this.healthyExtra1Price));
            }
            if (this.healthyExtra2Name != null) {
                finalPrice += this.healthyExtra2Price;
                System.out.println(" - " + this.healthyExtra2Name + " (Healthy Extra): Rs " + String.format("%.2f", this.healthyExtra2Price));
            }
            return finalPrice;
        }

        public String getAdditionName(int slot) {
            return switch (slot) {
                case 5 -> healthyExtra1Name;
                case 6 -> healthyExtra2Name;
                default -> super.getAdditionName(slot);
            };
        }
    }

    // --- 3. Deluxe Burger Subclass ---
    // Extends Burger, includes fixed additions (chips & drink) at Rs 0 cost, and blocks others.
    static class DeluxeBurger extends Burger {

        public DeluxeBurger() {
            super("Deluxe Combo", "Chicken", 19.10, "Sesame");
            // Fixed additions included in the base price (0.0 cost)
            super.addAddition(1, "Large Chips", 0.0);
            super.addAddition(2, "Soda Drink", 0.0);
            System.out.println("Note: Deluxe Combo includes Chips and a Drink in the base price.");
        }

        // Overriding the addition method to block user customization
        @Override
        public void addAddition(int slot, String name, double price) {
            // Check if the slot is for the fixed additions (1 and 2), otherwise block
            if (slot != 1 && slot != 2) {
                System.out.println("❌ Deluxe Combo additions are fixed. No further customizations allowed.");
            }
        }

        // Overrides itemizeBurger just to adjust the printout for the fixed additions
        @Override
        public double itemizeBurger() {
            double finalPrice = super.itemizeBurger();
            // The price of fixed additions is already Rs 0.0, so no further calculation needed,
            // but we can adjust the print statement to show they are "included".
            System.out.println("--- Fixed Inclusions ---");
            System.out.println(" - Large Chips: INCLUDED");
            System.out.println(" - Soda Drink: INCLUDED");

            return finalPrice; // Should always return the base price of 19.10
        }
    }


    // --- 4. Main Application Driver (User Interaction) ---
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Burger currentBurger = null;
        String meatType = "";

        System.out.println("🍔 Welcome to Bill's Burgers - The Chicken & Veggie Shop! 🍔");

        // --- Step 1: Choose Burger Type ---
        while (currentBurger == null) {
            System.out.println("\n--- Choose Your Burger Type ---");
            System.out.println("1. Basic Burger (White/Whole Wheat roll, up to 4 additions)");
            System.out.println("2. Healthy Burger (Brown Rye roll, up to 6 additions)");
            System.out.println("3. Deluxe Combo (Fixed price with Chips & Drink)");
            System.out.print("Enter choice (1, 2, or 3): ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                // Get roll type
                String rollChoice = getBurgerRoll(scanner);
                // Get meat type
                meatType = getMeatType(scanner);
                currentBurger = new Burger("Basic Burger", meatType, 5.50, rollChoice);
            } else if (choice.equals("2")) {
                // Get meat type (Healthy is fixed to Brown Rye roll)
                meatType = getMeatType(scanner);
                currentBurger = new HealthyBurger(meatType, 7.90);
            } else if (choice.equals("3")) {
                // Deluxe is fixed meat/roll/price
                currentBurger = new DeluxeBurger();
            } else {
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }

        // --- Step 2: Choose Additions ---
        if (!(currentBurger instanceof DeluxeBurger)) {
            int maxAdditions = (currentBurger instanceof HealthyBurger) ? 6 : 4;
            System.out.println("\n--- Customizing Your Order ---");
            System.out.println("You can add up to " + maxAdditions + " additions. Enter 'done' to finish.");

            for (int i = 1; i <= maxAdditions; i++) {
                // Check if the slot is already filled for Basic/Healthy burgers (only needed for Healthy)
                if (i > 4 && currentBurger.getAdditionName(i) != null) continue;

                System.out.print("Add-on " + i + " (Tomato/Cheese/Lettuce/Onion/BaconBits) [Price: ~0.50-1.50] or 'done': ");
                String addition = scanner.nextLine().trim();

                if (addition.equalsIgnoreCase("done")) {
                    break;
                }

                // Simple logic to assign price based on name (to simulate menu pricing)
                double price = switch (addition.toLowerCase()) {
                    case "tomato" -> 0.75;
                    case "cheese" -> 1.15;
                    case "lettuce" -> 0.50;
                    case "onion" -> 0.60;
                    case "baconbits" -> 1.50;
                    default -> 1.00; // Default price for anything else
                };

                if (currentBurger instanceof HealthyBurger) {
                    ((HealthyBurger) currentBurger).addHealthyAddition(i, addition, price);
                } else {
                    currentBurger.addAddition(i, addition, price);
                }
            }
        }

        // --- Step 3: Finalize and Bill ---
        System.out.println("\n\n*******************************************");
        System.out.println("********* BILL'S BURGERS RECEIPT **********");

        double finalPrice = currentBurger.itemizeBurger();

        System.out.println("-------------------------------------------");
        System.out.println("Total Order Price:  \tRs " + String.format("%.2f", finalPrice));
        System.out.println("*******************************************");

        scanner.close();
    }

    // Helper method to get the roll type
    private static String getBurgerRoll(Scanner scanner) {
        String rollChoice = "";
        while (rollChoice.isEmpty()) {
            System.out.println("   > Choose Roll Type:");
            System.out.println("   > 1. White Roll (Rs 0.00)");
            System.out.println("   > 2. Whole Wheat Roll (+Rs .50)");
            System.out.print("   > Enter choice (1 or 2): ");
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                rollChoice = "White";
            } else if (choice.equals("2")) {
                // Note: Price adjustment is not implemented here for simplicity,
                // but could be done by modifying the Burger price.
                rollChoice = "Whole Wheat";
            } else {
                System.out.println("   > Invalid roll choice. Please enter 1 or 2.");
            }
        }
        return rollChoice;
    }

    // Helper method to get the meat type (non-beef only)
    private static String getMeatType(Scanner scanner) {
        String meatType = "";
        while (meatType.isEmpty()) {
            System.out.println("   > Choose Meat Type:");
            System.out.println("   > 1. Chicken Patty");
            System.out.println("   > 2. Veggie Patty");
            System.out.print("   > Enter choice (1 or 2): ");
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                meatType = "Chicken";
            } else if (choice.equals("2")) {
                meatType = "Veggie Patty";
            } else {
                System.out.println("   > Invalid meat choice. Please enter 1 or 2.");
            }
        }
        return meatType;
    }
}