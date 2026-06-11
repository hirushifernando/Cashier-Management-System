import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;


public class Queue {

    static Customer[][] queues = new Customer[3][]; // Array of queues
    static Customer[] waitingqueues = new Customer[10];//Array of waiting list
    static int[] income; // Array to store income of each queue
    static int burgerPrice = 650; // Price of a burger

    private int burgerStock = 50; // Initial burger stock
    static List<Customer> queueList;

    public Queue() {
        queues[0] = new Customer[2];
        queues[1] = new Customer[3];
        queues[2] = new Customer[5];
        queueList = new ArrayList<>(); // Initialize queueList here
    }
    public void viewAllQueues() {
        System.out.println("****************");
        System.out.println("*   Cashiers   *");
        System.out.println("****************");



        for (int i = 0; i < 5; i++) {//check the customer
            for (int j = 0; j < queues.length; j++) { // check the cashier
                if (i < queues[j].length) {
                    if (queues[j][i] == null) {
                        System.out.print(" X    ");
                    } else {
                        System.out.print(" 0    ");
                    }
                } else {
                    System.out.print("      ");
                }
            }
            System.out.println();
        }
        System.out.println("0-Occupied X-NotOccupied");
    }

    public void viewEmptyQueues() {
        for (int i = 0; i < queues.length; i++) {
            boolean isEmpty = true;
            for (int j = 0; j < queues.length; j++) {
                if (queues[i][j] != null) {
                    isEmpty = false;
                    break;
                }
            }
            if (isEmpty) {
                System.out.println("Queue " + (i + 1) + " is empty.");
            }
        }
    }


    public static int CheckQueueLength(int WhatQueue){
        int Counter = 0; //variable for get the customer count

        if(WhatQueue == 1){
            for (int i = 0; i < 2; i++){
                if(queues[0][i] != null){
                    Counter += 1;
                }
            }
        }

        if(WhatQueue == 2){
            for (int i = 0; i < 3; i++){
                if(queues[1][i] != null){
                    Counter += 1;
                }
            }
        }

        if(WhatQueue == 3){
            for (int i = 0; i < 5; i++){
                if(queues[2][i] != null){
                    Counter += 1;
                }
            }
        }


        if(WhatQueue == 4){  //Checking customer count in WaitingQueue
            for (int i = 0; i < 5; i++){
                if(waitingqueues[i] != null){
                    Counter += 1;
                }
            }
        }

        return Counter;
    }

    public static int FindTheSmallestQueue() {
        int SmallestQueue =0;
        int Queue1Length = CheckQueueLength(1); //checking the queue length using CheckQueueLength method according to the queue
        int Queue2Length = CheckQueueLength(2);
        int Queue3Length = CheckQueueLength(3);

        if(Queue1Length !=2 || Queue2Length != 3 || Queue3Length != 5) { // check the queues are full or not
            if (Queue1Length <= Queue2Length && Queue1Length <= Queue3Length && Queue1Length != 2) {
                SmallestQueue = 0;
            } else if (Queue2Length <= Queue1Length && Queue2Length <= Queue3Length && Queue2Length != 3) {
                SmallestQueue = 1;
            } else {
                SmallestQueue = 2;
            }
        }else {
            System.out.println("Queues are Full please wait");
        }

        return SmallestQueue;
    }


    public void addCustomerToQueue() {
        Scanner scan  = new Scanner(System.in);
        System.out.println("Enter the first name:");
        String firstname = scan.nextLine();

        System.out.println("Enter the last name:");
        String lastname = scan.nextLine();

        System.out.println("Enter the burger count:");
        int burgercount = scan.nextInt();

        // Check if there are enough burgers in stock to serve the customer
        if (burgercount > burgerStock) {
            System.out.println("Insufficient burgers in stock. Cannot add customer to the queue.");
            return; // Exit the method without adding the customer to the queue
        }
        Customer customer = new Customer(firstname,lastname,burgercount);


        if (CheckQueueLength(1) == 2 && CheckQueueLength(2) == 3 && CheckQueueLength(3) == 5){ // check the queues are full
            if (CheckQueueLength(4) != 5) {

                for (int i = 0; i<10; i++){
                    waitingqueues[i] = customer;
                }

            }
        }


        int minLengthIndex = FindTheSmallestQueue(); // Find the queue with the minimum length
        System.out.println(minLengthIndex);
        for (int i = 0; i < queues[minLengthIndex].length; i++) {
            if (queues[minLengthIndex][i] == null) {
                queues[minLengthIndex][i] = customer;
                burgerStock -= burgercount; // Reduce the burger stock by the number of burgers required by the customer
                System.out.println("Customer " + firstname + " " + lastname + " added to Queue " + (minLengthIndex + 1));
                return; // Exit the method after adding the customer to the queue
            }

        }

    }

    public void removeCustomerFromQueue() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first name of the customer to remove:");
        String firstName = scanner.nextLine();

        System.out.println("Enter the last name of the customer to remove:");
        String lastName = scanner.nextLine();

        for (int j = 0; j < queues.length; j++) { // Loop through all queues
            for (int i = 0; i < queues[j].length; i++) { // Loop through the current queue
                Customer customer = queues[j][i];
                if (customer != null && customer.getFirstName().equals(firstName) && customer.getLastName().equals(lastName)) {
                    queues[j][i] = null; // Remove the customer
                    System.out.println("Customer " + firstName + " " + lastName + " removed from Queue " + (j + 1));
                    return; // Exit the method after removing the customer
                }
            }
        }
        // If the customer is not found in any queue, print a message.
        System.out.println("Customer " + firstName + " " + lastName + " not found in any queue.");
    }




    public void removeServedCustomer() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first name of the served customer to remove:");
        String firstName = scanner.nextLine();

        System.out.println("Enter the last name of the served customer to remove:");
        String lastName = scanner.nextLine();

        for (int j = 0; j < queues.length; j++) { // Loop through all queues
            for (int i = 0; i < queues[j].length; i++) { // Loop through the current queue
                Customer customer = queues[j][i];
                if (customer != null && customer.getFirstName().equals(firstName) && customer.getLastName().equals(lastName)) {
                    queues[j][i] = null; // Remove the customer
                    System.out.println("Served customer " + firstName + " " + lastName + " removed from Queue " + (j + 1));
                    if (CheckQueueLength(4) > 0) {
                        Customer nextWaitingCustomer = waitingqueues[0];
                        System.arraycopy(waitingqueues, 1, waitingqueues, 0, CheckQueueLength(4) - 1);
                        waitingqueues[CheckQueueLength(4) - 1] = null;

                        int minLengthIndex = FindTheSmallestQueue(); // Find the queue with the minimum length
                        System.out.println("Next customer " + nextWaitingCustomer.getFirstName() + " " + nextWaitingCustomer.getLastName() + " added to Queue " + (minLengthIndex + 1));
                        for (int k = 0; k < queues[minLengthIndex].length; k++) {
                            if (queues[minLengthIndex][k] == null) {
                                queues[minLengthIndex][k] = nextWaitingCustomer;
                                return; // Exit the method after adding the next customer to the queue
                            }
                        }
                    }
                    return;// Exit the method after removing the customer
                }
            }
        }
        // If the served customer is not found in any queue, print a message.
        System.out.println("Served customer " + firstName + " " + lastName + " not found in any queue.");
    }
    public void viewCustomersSorted() {
        List<Customer> allCustomers = new ArrayList<>();

        // Collect all customers from all queues into the allCustomers list
        for (Customer[] queue : queues) {
            for (Customer customer : queue) {
                if (customer != null) {
                    allCustomers.add(customer);
                }
            }
        }

        // Sort the allCustomers list based on the customers' names (first name)
        Collections.sort(allCustomers, Comparator.comparing(Customer::getFirstName));

        // Display the sorted list of customers
        System.out.println("****************");
        System.out.println("* Sorted List *");
        System.out.println("****************");
        for (Customer customer : allCustomers) {
            System.out.println(customer.getFirstName() + " " + customer.getLastName() );
        }
    }


    public void storeProgramData() {
        try {
            FileWriter writer = new FileWriter("C:\\Users\\User\\IdeaProjects\\20222197    W1985551\\Part 2&3\\Program data\\program_data.txt");
            for (Customer[] queue : queues) {
                for (Customer customer : queue) {
                    if (customer != null) {
                        writer.write("First name:"+customer.getFirstName() + ",Last name:" + customer.getLastName() + ",BurgersRequired:" + customer.getBurgersRequired() + "\n");
                    }
                }
            }
            writer.close();
            System.out.println("Program data stored successfully.");
        } catch (IOException e) {
            System.out.println("Error while storing program data: " + e.getMessage());
        }
    }
    public static void loadProgramData(){

        try {

            File customerDetails = new File("C:\\Users\\User\\IdeaProjects\\20222197    W1985551\\Part 2&3\\Program data\\program_data.txt");

            Scanner scanner = new Scanner(customerDetails);

            while (scanner.hasNextLine()) {
                String data = scanner.nextLine();
                System.out.println(data);
            }
            scanner.close();

        }catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }


    }


    public void viewRemainingBurgerStock() {
        System.out.println("Remaining Burger Stock: " + burgerStock);
    }

    public void addBurgersToStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of burgers to add to the stock:");
        int additionalBurgers = scanner.nextInt();
        if (additionalBurgers > 0) {
            burgerStock += additionalBurgers;
            System.out.println("Added " + additionalBurgers + " burgers to stock. Updated stock: " + burgerStock);
        } else {
            System.out.println("Invalid input. Number of burgers to add should be greater than zero.");
        }
    }

    public void CalculateTheIncome() {
        income = new int[queues.length];
        int totalIncome = 0;

        for (int i = 0; i < queues.length; i++) {
            for (int j = 0; j < queues[i].length; j++) {
                if (queues[i][j] != null) {
                    int burgersPurchased = queues[i][j].getBurgersRequired();
                    int customerIncome = burgersPurchased * burgerPrice;
                    income[i] += customerIncome;
                    totalIncome += customerIncome;
                }
            }
        }

        System.out.println("Income from each queue:");
        for (int i = 0; i < income.length; i++) {
            System.out.println("Queue " + (i + 1) + ": " + income[i]);
        }
        System.out.println("Total Income: " + totalIncome);
    }
}
