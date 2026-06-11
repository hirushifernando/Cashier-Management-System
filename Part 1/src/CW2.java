import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.util.Arrays;
import java.util.Scanner;

public class CW2 {
    // Make the burger stock for 50 burgers
    public static int burgerStock = 50;
    public static String[] cashier1 = {"X", "X"};
    public static String[] cashier2 = {"X", "X", "X"};
    public static String[] cashier3 = {"X", "X", "X", "X", "X"};

    public static String[] customerName =new String[10];

    public static void main(String[] args) {
        // Create three arrays to contain the three cashiers

        // User input and available actions
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("****************************************************************");
            System.out.println("////////////////////Foodies Fave Food center////////////////////");
            System.out.println("****************************************************************");



            System.out.println("|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
            System.out.println("|                         * MENU *                              |");
            System.out.println("|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|*|100 or VFQ: View all queues.                                ||");
            System.out.println("|*|101 or VEQ: View all empty queues.                          ||");
            System.out.println("|*|102 or ACQ: Add customer to a queue.                        ||");
            System.out.println("|*|103 or RCQ: Remove a customer from a queue.                 ||");
            System.out.println("|*|104 or PCQ: Remove a served customer.                       ||");
            System.out.println("|*|105 or VCS: View customers sorted in alphabetical order.    ||");
            System.out.println("|*|106 or SPD: Store program data into a file.                 ||");
            System.out.println("|*|107 or LPD: Load program data from a file.                  ||");
            System.out.println("|*|108 or STK: View remaining burger stock.                    ||");
            System.out.println("|*|109 or AFS: Add burgers to stock.                           ||");
            System.out.println("|*|999 or EXT: Exit the program.                               ||");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
            System.out.println("");
            System.out.println("Please enter what you want to do:");

            String userInput = scanner.nextLine();

            switch (userInput.toUpperCase()) {
                case "100":
                case "VFQ":
                    viewAllQueues();
                    break;
                case "101":
                case "VEQ":
                    viewEmptyQueues();
                    break;
                case "102":
                case "ACQ":
                    addCustomerToQueue();
                    break;
                case "103":
                case "RCQ":
                    removeCustomerFromQueue();
                    break;
                case "104":
                case "PCQ":
                    removeServedCustomer();
                    break;
                case "105":
                case "VCS":
                    viewCustomersSorted();
                    break;
                case "106":
                case "SPD":
                    storeProgramData();
                    break;
                case "107":
                case "LPD":
                    loadProgramData();
                    break;
                case "108":
                case "STK":
                    viewRemainingBurgerStock();
                    break;
                case "109":
                case "AFS":
                    addBurgersToStock();
                    break;
                case "999":
                case "EXT":
                    System.out.println("Exiting the program...");
                    return;
                default:
                    System.out.println("Invalid action.");
            }
        }
    }



    // Method to view all queues
    public static void viewAllQueues() {
        System.out.println("*****************");
        System.out.println("*   Cashiers    *");
        System.out.println("*****************");
        System.out.println("Cashier 1: ");
        for (int i=0; i< cashier1.length;i++) {
            if (cashier1[i].equals("X")) {
                System.out.println("X");
            } else {
                System.out.println("O");
            }
        }System.out.println();


        System.out.println("Cashier 2: ");
        for (int i=0; i<cashier2.length;i++) {
            if (cashier2[i].equals("X")) {
                System.out.println("X");
            } else {
                System.out.println("O");
            }
        }System.out.println();

        System.out.println("Cashier 3: ");
        for (int i=0; i< cashier3.length;i++) {
            if (cashier3[i].equals("X")) {
                System.out.println("X");
            } else {
                System.out.println("O");
            }
        }
        System.out.println();
    }

    // Method to view empty queues
    public static void viewEmptyQueues() {
        System.out.println("*****************");
        System.out.println("*   Empty Queues   *");
        System.out.println("*****************");
        if (isQueueEmpty(cashier1)) {
            System.out.println("Cashier 1 is empty.");
        }
        if (isQueueEmpty(cashier2)) {
            System.out.println("Cashier 2 is empty.");
        }
        if (isQueueEmpty(cashier3)) {
            System.out.println("Cashier 3 is empty.");
        }
    }

    // Method to check if a queue is empty
    public static boolean isQueueEmpty(String[] queue) {
        for (String item : queue) {
            if (!item.equals("X")) {
                return false;
            }
        }
        return true;
    }

    // Method to add a customer to a queue
    public static void addCustomerToQueue(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the cashier number (1, 2, or 3):");
        int cashierNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter the customer name:");
        String customer_Name = scanner.nextLine();
        for (int i=0;i<customerName.length;i++){
            if (customerName[i]==null){
                customerName[i]=customer_Name.toLowerCase();
                break;
            }
        }

        switch (cashierNumber) {
            case 1:
                addToQueue(cashier1);

                break;
            case 2:
                addToQueue(cashier2);

                break;
            case 3:
                addToQueue(cashier3);

                break;
            default:
                System.out.println("Invalid cashier number.");

        }

    }


    // Method to add a customer to a specific cashier

    public static void addToQueue(String[] queue) {
        for (int i = 0; i < queue.length; i++) {
            if (queue[i].equals("X")) {
                System.out.println("Customer added to the queue.");
                queue[i]="O";
                burgerStock -= 5;
                if (burgerStock <= 10) {
                    System.out.println("Only 10 or fewer burgers left.");
                }
                break;
            }else{System.out.println("Queue is full. Customer cannot be added.");}
        }

    }

    // Method to remove a customer from a queue
    public static void removeCustomerFromQueue() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the cashier number (1, 2, or 3):");
        int cashierNumber = scanner.nextInt();
        scanner.nextLine();

        switch (cashierNumber) {
            case 1:
                removeFromQueue(cashier1);
                break;
            case 2:
                removeFromQueue(cashier2);
                break;
            case 3:
                removeFromQueue(cashier3);
                break;
            default:
                System.out.println("Invalid cashier number.");
        }
    }

    // Method to remove a customer from a specific queue
    public static void removeFromQueue(String[] queue) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the customer name:");
        String customerName = scanner.nextLine();

        boolean customerFound = false; // Declare the variable here

        for (int i = 0; i < queue.length; i++) {
            if (!queue[i].equals(customerName)) {
                queue[i] = "X";
                customerFound = true;
                break;
            }
        }
        if (customerFound) {
            System.out.println("Customer removed from the queue.");
        } else {
            System.out.println("Customer not found in the queue.");
        }

    }

    // Method to remove a served customer from a queue
    public static void removeServedCustomer() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the cashier number (1, 2, or 3):");
        int cashierNumber = scanner.nextInt();
        scanner.nextLine();

        switch (cashierNumber) {
            case 1:
                removeServedFromQueue(cashier1);
                break;
            case 2:
                removeServedFromQueue(cashier2);
                break;
            case 3:
                removeServedFromQueue(cashier3);
                break;
            default:
                System.out.println("Invalid cashier number.");
        }
    }

    // Method to remove a served customer from a specific queue
    public static void removeServedFromQueue(String[] queue) {
        for (int i = queue.length - 1; i >= 0; i--) {
            if (!queue[i].equals("X")) {
                queue[i] = "X";
                System.out.println("Served customer removed from the queue.");
                break;
            }
        }

    }

    // Method to view customers sorted in alphabetical order
    public static void viewCustomersSorted() {


        System.out.println("*********************");
        System.out.println("* Sorted Customers *");
        System.out.println("*********************");
        System.out.println(Arrays.toString(customerName));
    }

    // Method to sort the customers in a queue alphabetically
    public static void sortQueue(String[] queue) {
        for (int i = 0; i < queue.length - 1; i++) {
            for (int j = i + 1; j < queue.length; j++) {
                if (queue[i].compareToIgnoreCase(queue[j]) > 0) {
                    String temp = queue[i];
                    queue[i] = queue[j];
                    queue[j] = temp;
                }
            }
        }
    }

    // Method to view remaining burger stock
    public static void viewRemainingBurgerStock() {
        System.out.println("Remaining burger stock: " + burgerStock);

    }

    // Method to add burgers to stock
    public static void addBurgersToStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of burgers to add:");
        int burgersToAdd = scanner.nextInt();


        burgerStock += burgersToAdd;
        System.out.println(burgersToAdd + " burgers added to stock. Remaining Burger Stock: " + burgerStock);
    }



    // Method to store program data into a file
    public static void storeProgramData() {
        try {
            // Open the file for writing
            FileWriter fileWriter = new FileWriter("C:\\Users\\User\\IdeaProjects\\20222197    W1985551\\Part 1\\Program Text File\\program_data.txt");

            // Write the data for each cashier queue and remaining burger stock to the file
            fileWriter.write(burgerStock+"\n");
            fileWriter.write(Arrays.toString(cashier1));
            fileWriter.write(Arrays.toString(cashier2));
            fileWriter.write(Arrays.toString(cashier3));
            fileWriter.write(Arrays.toString(customerName));
            fileWriter.close();
            System.out.println("Program data stored successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while storing program data.");
            e.printStackTrace();
        }
    }
    // Method to load program data from a file
    public static void loadProgramData() {
        try {
            // Open the file for reading
            File file = new File("C:\\Users\\User\\IdeaProjects\\20222197    W1985551\\Part 1\\Program Text File\\program_data.txt");
            Scanner scanner = new Scanner(file);

            // Initialize the arrays and burger stock
            String[] cashier1 = {"X", "X"};
            String[] cashier2 = {"X", "X", "X"};
            String[] cashier3 = {"X", "X", "X", "X", "X"};


            // Read the data from the file and update the arrays and burger stock
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.startsWith("Cashier 1: ")) {
                    cashier1 = line.substring(12).split(" ");
                } else if (line.startsWith("Cashier 2: ")) {
                    cashier2 = line.substring(12).split(" ");
                } else if (line.startsWith("Cashier 3: ")) {
                    cashier3 = line.substring(12).split(" ");
                } else if (line.startsWith("Remaining burger stock: ")) {
                    burgerStock = Integer.parseInt(line.substring(24));
                }
            }


            // Print the updated data
            viewAllQueues();
            System.out.println("Remaining burger stock: " + burgerStock);
        } catch (IOException e) {
            System.out.println("An error occurred while loading program data.");
            e.printStackTrace();

        }
    }


}