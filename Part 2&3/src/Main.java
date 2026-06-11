import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Queue myObj = new Queue();



        while (true) {
            System.out.println("******************||Foodies Fave Food center||******************");


            System.out.println("||============================================================||");
            System.out.println("                         MENU                                   ");
            System.out.println("||============================================================||");

            System.out.println("100 or VFQ: View all queues.                                    ");
            System.out.println("101 or VEQ: View all empty queues.                              ");
            System.out.println("102 or ACQ: Add customer to a queue.                            ");
            System.out.println("103 or RCQ: Remove a customer from a queue.                     ");
            System.out.println("104 or PCQ: Remove a served customer.                           ");
            System.out.println("105 or VCS: View customers sorted in alphabetical order.        ");
            System.out.println("106 or SPD: Store program data into a file.                     ");
            System.out.println("107 or LPD: Load program data from a file.                      ");
            System.out.println("108 or STK: View remaining burger stock.                        ");
            System.out.println("109 or AFS: Add burgers to stock.                               ");
            System.out.println("110 or IFQ: CalculateTheIncome                                  ");
            System.out.println("999 or EXT: Exit the program.                                   ");
            System.out.println("||============================================================||");
            System.out.println("");
            System.out.println("Please enter what you want to do:");

            String userInput = scanner.nextLine();


            switch (userInput.toUpperCase()) {
                case "100":
                case "VFQ":
                    myObj.viewAllQueues();
                    break;
                case "101":
                case "VEQ":
                    myObj.viewEmptyQueues();
                    break;
                case "102":
                case "ACQ":
                    myObj.addCustomerToQueue();
                    break;
                case "103":
                case "RCQ":
                   myObj.removeCustomerFromQueue();
                    break;
                case "104":
                case "PCQ":
                    myObj.removeServedCustomer();
                    break;
                case "105":
                case "VCS":
                    myObj.viewCustomersSorted();
                    break;
                case "106":
                case "SPD":
                    myObj.storeProgramData();
                    break;
                case "107":
                case "LPD":
                    myObj.loadProgramData();
                    break;
                case "108":
                case "STK":
                    myObj.viewRemainingBurgerStock();
                    break;
                case "109":
                case "AFS":
                    myObj.addBurgersToStock();
                    break;
                case "110":
                case "IFQ":
                    myObj.CalculateTheIncome();
                    break;
                case "999":
                case "EXT":
                    System.out.println("Exiting the program...");
                    return;
                default :
                    System.out.println("Invalid action.");
            }
        }
    }
}